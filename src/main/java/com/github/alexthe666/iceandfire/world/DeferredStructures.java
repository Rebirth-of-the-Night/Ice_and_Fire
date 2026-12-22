package com.github.alexthe666.iceandfire.world;

import com.github.alexthe666.iceandfire.IceAndFire;
import net.minecraft.block.BlockFalling;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants.NBT;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Structures that are larger than the area Forge keeps loaded while a chunk populates.
 * Population only queues them here. They generate once every chunk they can touch exists and is
 * populated, so they never force new chunks to generate (cascading worldgen).
 */
@Mod.EventBusSubscriber(modid = IceAndFire.MODID)
public final class DeferredStructures extends WorldSavedData {
    private static final String ID = "iceandfire_deferred_structures";
    private static Runner runner;
    private static Entry running;
    private static boolean flushing;

    private final List<Entry> entries = new ArrayList<>();

    public DeferredStructures(String name) {
        super(name);
    }

    public interface Runner {
        void generate(World world, Entry entry, Random random);
    }

    public static final class Entry {
        public final LocatableStructure structure;
        public final BlockPos origin;
        /** The chunk whose population queued this structure. */
        public final ChunkPos start;
        /** Furthest horizontal distance from the origin the generator may read or write. */
        public final int reach;
        public final long seed;
        /** Extra candidate sites while the structure teleporter searches for this structure. */
        public final List<BlockPos> sites;

        Entry(LocatableStructure structure, BlockPos origin, ChunkPos start, int reach, long seed, List<BlockPos> sites) {
            this.structure = structure;
            this.origin = origin;
            this.start = start;
            this.reach = reach;
            this.seed = seed;
            this.sites = sites;
        }

        private int minChunkX() {
            return Math.min(start.x, (origin.getX() - reach - 1) >> 4);
        }

        private int minChunkZ() {
            return Math.min(start.z, (origin.getZ() - reach - 1) >> 4);
        }

        private int maxChunkX() {
            return Math.max(start.x, (origin.getX() + reach + 1) >> 4);
        }

        private int maxChunkZ() {
            return Math.max(start.z, (origin.getZ() + reach + 1) >> 4);
        }

        @Override
        public String toString() {
            return structure.getId() + " at " + origin.getX() + "," + origin.getY() + "," + origin.getZ();
        }
    }

    public static void setRunner(Runner generator) {
        runner = generator;
    }

    /**
     * Queues a structure from chunk population. {@code start} is the chunk being populated; the seed should come
     * from the population random so the result stays tied to the world seed.
     */
    public static void schedule(World world, LocatableStructure structure, BlockPos origin, ChunkPos start, int reach,
                                long seed, List<BlockPos> sites) {
        DeferredStructures data = get(world);
        data.entries.add(new Entry(structure, origin.toImmutable(), start, reach, seed,
                sites.isEmpty() ? Collections.emptyList() : new ArrayList<>(sites)));
        data.markDirty();
    }

    /**
     * Generates the structures queued by {@code start} right away, loading and populating the chunks they need.
     * Used by the structure teleporter, which needs the result immediately. Must not run during population.
     */
    public static void flush(WorldServer world, ChunkPos start) {
        DeferredStructures data = get(world);
        List<Entry> due = new ArrayList<>();
        for (Iterator<Entry> it = data.entries.iterator(); it.hasNext(); ) {
            Entry entry = it.next();
            if (entry.start.equals(start)) {
                due.add(entry);
                it.remove();
            }
        }
        if (due.isEmpty()) {
            return;
        }
        data.markDirty();
        ChunkProviderServer provider = world.getChunkProvider();
        flushing = true;
        try {
            for (Entry entry : due) {
                // A chunk populates once its east, south and south-east neighbours exist.
                for (int x = entry.minChunkX(); x <= entry.maxChunkX() + 1; x++) {
                    for (int z = entry.minChunkZ(); z <= entry.maxChunkZ() + 1; z++) {
                        provider.provideChunk(x, z);
                    }
                }
                generate(world, entry);
            }
        } finally {
            flushing = false;
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote || runner == null) {
            return;
        }
        WorldServer world = (WorldServer) event.world;
        DeferredStructures data = (DeferredStructures) world.getPerWorldStorage().getOrLoadData(DeferredStructures.class, ID);
        if (data == null || data.entries.isEmpty()) {
            return;
        }
        // One structure per tick at most: they are expensive.
        for (Iterator<Entry> it = data.entries.iterator(); it.hasNext(); ) {
            Entry entry = it.next();
            if (isReady(world.getChunkProvider(), entry)) {
                it.remove();
                data.markDirty();
                generate(world, entry);
                return;
            }
        }
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        Entry entry = running;
        if (entry != null && !flushing && !event.getWorld().isRemote) {
            Chunk chunk = event.getChunk();
            IceAndFire.logger.warn("Deferred {} loaded chunk {},{} outside its reach of {} blocks",
                    entry, chunk.x, chunk.z, entry.reach);
        }
    }

    private static boolean isReady(ChunkProviderServer provider, Entry entry) {
        Chunk origin = provider.getLoadedChunk(entry.origin.getX() >> 4, entry.origin.getZ() >> 4);
        if (origin == null || !origin.isTerrainPopulated()) {
            return false;
        }
        for (int x = entry.minChunkX(); x <= entry.maxChunkX(); x++) {
            for (int z = entry.minChunkZ(); z <= entry.maxChunkZ(); z++) {
                Chunk chunk = provider.getLoadedChunk(x, z);
                if (chunk == null || !chunk.isTerrainPopulated()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static void generate(World world, Entry entry) {
        // Match population: falling blocks settle at once instead of turning into entities.
        boolean fallInstantly = BlockFalling.fallInstantly;
        running = entry;
        BlockFalling.fallInstantly = true;
        try {
            runner.generate(world, entry, new Random(entry.seed));
            IceAndFire.logger.debug("Generated deferred {}", entry);
        } catch (RuntimeException e) {
            IceAndFire.logger.error("Failed to generate deferred {}", entry, e);
        } finally {
            BlockFalling.fallInstantly = fallInstantly;
            running = null;
        }
    }

    private static DeferredStructures get(World world) {
        MapStorage storage = world.getPerWorldStorage();
        DeferredStructures data = (DeferredStructures) storage.getOrLoadData(DeferredStructures.class, ID);
        if (data == null) {
            data = new DeferredStructures(ID);
            storage.setData(ID, data);
        }
        return data;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        entries.clear();
        NBTTagList list = nbt.getTagList("Entries", NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound tag = list.getCompoundTagAt(i);
            LocatableStructure structure;
            try {
                structure = LocatableStructure.valueOf(tag.getString("Structure"));
            } catch (IllegalArgumentException e) {
                continue;
            }
            List<BlockPos> sites = new ArrayList<>();
            NBTTagList siteList = tag.getTagList("Sites", NBT.TAG_LONG);
            for (int j = 0; j < siteList.tagCount(); j++) {
                sites.add(BlockPos.fromLong(((NBTTagLong) siteList.get(j)).getLong()));
            }
            entries.add(new Entry(structure, BlockPos.fromLong(tag.getLong("Origin")),
                    new ChunkPos(tag.getInteger("StartX"), tag.getInteger("StartZ")), tag.getInteger("Reach"),
                    tag.getLong("Seed"), sites));
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        NBTTagList list = new NBTTagList();
        for (Entry entry : entries) {
            NBTTagCompound tag = new NBTTagCompound();
            tag.setString("Structure", entry.structure.name());
            tag.setLong("Origin", entry.origin.toLong());
            tag.setInteger("StartX", entry.start.x);
            tag.setInteger("StartZ", entry.start.z);
            tag.setInteger("Reach", entry.reach);
            tag.setLong("Seed", entry.seed);
            if (!entry.sites.isEmpty()) {
                NBTTagList sites = new NBTTagList();
                for (BlockPos site : entry.sites) {
                    sites.appendTag(new NBTTagLong(site.toLong()));
                }
                tag.setTag("Sites", sites);
            }
            list.appendTag(tag);
        }
        nbt.setTag("Entries", list);
        return nbt;
    }
}
