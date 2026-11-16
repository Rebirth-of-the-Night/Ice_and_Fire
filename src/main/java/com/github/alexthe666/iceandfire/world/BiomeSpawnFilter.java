package com.github.alexthe666.iceandfire.world;

import com.github.alexthe666.iceandfire.IceAndFire;
import com.github.alexthe666.iceandfire.IceAndFireConfig;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.config.Configuration;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public enum BiomeSpawnFilter {
    GORGON_TEMPLE(true, "Gorgon Temples"),
    GRAVEYARD(true, "Graveyards"),
    SIREN_ISLAND(true, "Siren Islands"),
    CYCLOPS_CAVE(true, "Cyclops Caves"),
    PIXIE_VILLAGE(true, "Pixie Villages"),
    FIRE_DRAGON_ROOST(true, "Fire Dragon Roosts"),
    ICE_DRAGON_ROOST(true, "Ice Dragon Roosts"),
    LIGHTNING_DRAGON_ROOST(true, "Lightning Dragon Roosts"),
    FIRE_DRAGON_DEN(true, "Fire Dragon Dens"),
    ICE_DRAGON_DEN(true, "Ice Dragon Dens"),
    LIGHTNING_DRAGON_DEN(true, "Lightning Dragon Dens"),
    SNOW_VILLAGE(true, "Snow Villages"),
    JUNGLE_MYRMEX_HIVE(true, "Jungle Myrmex Hives"),
    DESERT_MYRMEX_HIVE(true, "Desert Myrmex Hives"),
    MAUSOLEUM(true, "Mausoleums"),
    HYDRA_CAVE(true, "Hydra Caves"),
    ANIMAL_FARM(true, "Village Animal Farms"),
    SCRIBER_HOUSE(true, "Scriber Houses"),
    DREAD_CASTLE(true, "Dread Castle"),
    DREAD_RUIN(true, "Dread Ruins"),
    WANDERING_CYCLOPS(false, "Wandering Cyclopes"),
    FIRE_DRAGON_SKELETON(false, "Fire Dragon Skeletons"),
    ICE_DRAGON_SKELETON(false, "Ice Dragon Skeletons"),
    LIGHTNING_DRAGON_SKELETON(false, "Lightning Dragon Skeletons"),
    HIPPOCAMPUS(false, "Hippocampi"),
    SEA_SERPENT(false, "Sea Serpents"),
    STYMPHALIAN_BIRD(false, "Stymphalian Birds"),
    HIPPOGRYPH(false, "Hippogryphs"),
    DEATH_WORM(false, "Death Worms"),
    TROLL(false, "Trolls"),
    DREAD_LICH(false, "Dread Liches"),
    COCKATRICE(false, "Cockatrices"),
    AMPHITHERE(false, "Amphitheres"),
    DREAD_THRALL(false, "Dread Thralls"),
    DREAD_GHOUL(false, "Dread Ghouls"),
    DREAD_BEAST(false, "Dread Beasts"),
    DREAD_SCUTTLER(false, "Dread Scuttlers"),
    DREAD_KNIGHT(false, "Dread Knights");

    private final boolean structure;
    private final String configKey;
    // A null whitelist uses the original biome rules.
    private volatile Set<ResourceLocation> whitelist;
    private volatile Set<ResourceLocation> blacklist = Collections.emptySet();

    BiomeSpawnFilter(boolean structure, String configKey) {
        this.structure = structure;
        this.configKey = configKey;
    }

    public static void load(Configuration config) {
        for (BiomeSpawnFilter filter : values()) {
            String category = filter.structure ? IceAndFireConfig.STRUCTURE_BIOME_FILTERS : IceAndFireConfig.MOB_BIOME_FILTERS;
            String legacyPrefix = (filter.structure ? "Structures - " : "Mobs - ") + filter.configKey;
            String whitelistKey = filter.configKey + " Whitelist";
            String blacklistKey = filter.configKey + " Blacklist";
            IceAndFireConfig.migrate(config, legacyPrefix + " Biome Whitelist", category, whitelistKey);
            IceAndFireConfig.migrate(config, legacyPrefix + " Biome Blacklist", category, blacklistKey);
            String[] allowed = config.get(category, whitelistKey, new String[0],
                    "A non-empty list replaces the default biome rules. Use biome IDs such as minecraft:plains.")
                    .setRequiresMcRestart(true).getStringList();
            String[] denied = config.get(category, blacklistKey, new String[0],
                    "Biome IDs to exclude, even if they appear in the whitelist.")
                    .setRequiresMcRestart(true).getStringList();
            filter.whitelist = allowed.length == 0 ? null : readBiomes(allowed, whitelistKey);
            filter.blacklist = readBiomes(denied, blacklistKey);
        }
    }

    private static Set<ResourceLocation> readBiomes(String[] entries, String key) {
        Set<ResourceLocation> biomes = new HashSet<>();
        for (String entry : entries) {
            String id = entry.trim();
            if (!id.matches("(?i)(?:[a-z0-9_.-]+:)?[a-z0-9_./-]+")) {
                IceAndFire.logger.warn("Invalid biome ID '{}' in '{}'", entry, key);
                continue;
            }
            biomes.add(new ResourceLocation(id));
        }
        return biomes;
    }

    public boolean allows(Biome biome, boolean allowedByDefault) {
        ResourceLocation id = biome.getRegistryName();
        Set<ResourceLocation> allowed = whitelist;
        return !blacklist.contains(id) && (allowed == null ? allowedByDefault : allowed.contains(id));
    }

    public boolean allowsConfigured(World world, BlockPos pos) {
        return (whitelist == null && blacklist.isEmpty()) || allows(world.getBiome(pos), true);
    }
}
