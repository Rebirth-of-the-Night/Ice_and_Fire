package com.github.alexthe666.iceandfire.world.gen;

import com.github.alexthe666.iceandfire.block.BlockCopperPile;
import com.github.alexthe666.iceandfire.block.BlockGoldPile;
import com.github.alexthe666.iceandfire.block.BlockSilverPile;
import net.minecraft.block.BlockChest;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.NoiseGeneratorPerlin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A raised, rimmed hoard bowl ringed by scorched pillars, arches, boulders and dead trees.
 */
final class DragonRoostMound {
    private DragonRoostMound() { }

    static void generate(World world, Random rand, DragonRoostTerrain.Site site, DragonRoostRuins.Palette palette,
                         boolean male) {
        BlockPos center = site.position;
        int radius = DragonRoostTerrain.floorRadius(site.radius);
        int outerRadius = DragonRoostRuins.outerRadius(site.radius);
        int floorY = center.getY() + 2;
        int skirt = 4;
        DragonRoostTerrain.clearRoom(world, center, radius + skirt);

        NoiseGeneratorPerlin noise = new NoiseGeneratorPerlin(rand, 1);
        List<BlockPos> bowl = new ArrayList<>();
        for (int x = -outerRadius; x <= outerRadius; x++) {
            for (int z = -outerRadius; z <= outerRadius; z++) {
                double distance = Math.sqrt(x * x + z * z);
                if (distance > outerRadius) continue;
                BlockPos column = center.add(x, 0, z);
                double patch = noise.getValue(x * 0.16, z * 0.16);
                double edge = radius + noise.getValue(x * 0.3 + 40, z * 0.3) * 0.7;
                if (distance <= edge) {
                    int top = floorY;
                    boolean rim = distance > edge - 2.2;
                    if (rim) {
                        double chunk = noise.getValue(x * 0.45 + 90, z * 0.45);
                        top += chunk > 0.6 ? 2 : chunk > -0.5 ? 1 : 0;
                    }
                    IBlockState surface = rim ? palette.cobblestone : patch > 0.6 ? palette.dirt : palette.cobblestone;
                    fillColumn(world, rand, column, top, surface, palette);
                    if (!rim && distance > 1.5) bowl.add(new BlockPos(column.getX(), floorY + 1, column.getZ()));
                } else if (distance <= edge + skirt) {
                    // Slope the mound into the landscape rather than leaving a cliff.
                    int top = floorY - (int) Math.ceil((distance - edge) * 1.1);
                    BlockPos ground = DragonRoostTerrain.surface(world, column).down();
                    if (ground.getY() < top) {
                        IBlockState surface = patch > 0.2 ? palette.dirt : rand.nextInt(3) == 0 ? palette.grass : palette.cobblestone;
                        fillColumn(world, rand, column, top, surface, palette);
                    } else {
                        DragonRoostRuins.weatherGround(world, rand, column, palette, 0.25, patch, true);
                    }
                } else {
                    double progress = (distance - edge - skirt) / Math.max(1, outerRadius - edge - skirt);
                    DragonRoostRuins.weatherGround(world, rand, column, palette, Math.min(1, 0.2 + progress), patch, true);
                }
            }
        }

        addHoard(world, rand, bowl, noise, radius, palette, male);
        addRing(world, rand, center, radius + skirt + 2, outerRadius - 2, palette);
    }

    /** Builds a column up to {@code top}, filling down to the ground so nothing floats. */
    private static void fillColumn(World world, Random rand, BlockPos column, int top, IBlockState surface,
                                   DragonRoostRuins.Palette palette) {
        BlockPos ground = DragonRoostTerrain.surface(world, column).down();
        for (int y = top + 1; y <= ground.getY(); y++) {
            BlockPos pos = new BlockPos(column.getX(), y, column.getZ());
            if (world.getTileEntity(pos) == null) world.setBlockToAir(pos);
        }
        for (int y = Math.min(ground.getY(), top); y <= top; y++) {
            BlockPos pos = new BlockPos(column.getX(), y, column.getZ());
            if (world.getTileEntity(pos) != null || world.getBlockState(pos).getBlockHardness(world, pos) < 0) continue;
            IBlockState state = y == top ? surface : rand.nextInt(4) == 0 ? palette.dirt : rand.nextBoolean() ? palette.stone : palette.cobblestone;
            world.setBlockState(pos, state, 2);
        }
    }

    private static void addHoard(World world, Random rand, List<BlockPos> bowl, NoiseGeneratorPerlin noise,
                                 int radius, DragonRoostRuins.Palette palette, boolean male) {
        List<BlockPos> spots = new ArrayList<>(bowl);
        Collections.shuffle(spots, rand);
        int chests = Math.max(3, radius * radius / (male ? 30 : 40));
        List<BlockPos> chestSpots = new ArrayList<>();
        for (BlockPos pos : spots) {
            if (chestSpots.size() >= chests) break;
            boolean crowded = false;
            for (BlockPos other : chestSpots) {
                if (other.distanceSq(pos) < 9) crowded = true;
            }
            if (crowded || !Blocks.CHEST.canPlaceBlockAt(world, pos)) continue;
            EnumFacing facing = EnumFacing.HORIZONTALS[rand.nextInt(EnumFacing.HORIZONTALS.length)];
            world.setBlockState(pos, Blocks.CHEST.getDefaultState().withProperty(BlockChest.FACING, facing), 2);
            TileEntity tile = world.getTileEntity(pos);
            if (tile instanceof TileEntityChest) {
                ((TileEntityChest) tile).setLootTable(palette.lootTable, rand.nextLong());
                chestSpots.add(pos);
            }
        }
        // Most of the bowl floor is buried in hoard; the gaps show scorched earth.
        double coverage = male ? -0.35 : -0.2;
        for (BlockPos pos : bowl) {
            if (!world.isAirBlock(pos)) continue;
            double value = noise.getValue(pos.getX() * 0.2 + 300, pos.getZ() * 0.2);
            if (value < coverage) continue;
            int layers = Math.min(8, 1 + (int) ((value - coverage) * 3) + rand.nextInt(3));
            setPile(world, pos, palette, layers);
            if (layers == 8 && value > 1.1 && world.isAirBlock(pos.up())) {
                setPile(world, pos.up(), palette, 1 + rand.nextInt(4));
            }
        }
    }

    private static void setPile(World world, BlockPos pos, DragonRoostRuins.Palette palette, int layers) {
        IBlockState state = palette.hoard.getDefaultState();
        if (palette.hoard instanceof BlockGoldPile) state = state.withProperty(BlockGoldPile.LAYERS, layers);
        else if (palette.hoard instanceof BlockSilverPile) state = state.withProperty(BlockSilverPile.LAYERS, layers);
        else if (palette.hoard instanceof BlockCopperPile) state = state.withProperty(BlockCopperPile.LAYERS, layers);
        world.setBlockState(pos, state, 2);
    }

    private static void addRing(World world, Random rand, BlockPos center, int inner, int outer,
                                DragonRoostRuins.Palette palette) {
        if (outer <= inner) outer = inner + 2;
        int count = 10 + rand.nextInt(5);
        double start = rand.nextDouble() * 2 * Math.PI;
        for (int i = 0; i < count; i++) {
            double angle = start + (i + rand.nextDouble() * 0.6) * 2 * Math.PI / count;
            double distance = inner + rand.nextDouble() * (outer - inner);
            BlockPos anchor = center.add(Math.round(Math.cos(angle) * distance), 0, Math.round(Math.sin(angle) * distance));
            // The tangent axis keeps arches facing the hoard.
            EnumFacing along = Math.abs(Math.cos(angle)) > Math.abs(Math.sin(angle)) ? EnumFacing.SOUTH : EnumFacing.EAST;
            int type = rand.nextInt(20);
            if (type < 5) arch(world, rand, anchor, along, palette);
            else if (type < 10) pillar(world, rand, anchor, along, palette);
            else if (type < 13) deadTree(world, rand, anchor, palette);
            else if (type < 17) boulder(world, rand, anchor, palette);
            else brokenPair(world, rand, anchor, along, palette);
        }
    }

    /** Ground level for a feature, or null over water or unsuitable ground. */
    private static BlockPos base(World world, BlockPos column) {
        BlockPos surface = DragonRoostTerrain.surface(world, column);
        IBlockState ground = world.getBlockState(surface.down());
        if (ground.getMaterial().isLiquid() || !ground.isFullCube() || surface.getY() + 12 >= world.getHeight()) return null;
        return surface;
    }

    private static boolean canReplace(World world, BlockPos pos) {
        if (pos.getY() <= 0 || pos.getY() >= world.getHeight() || world.getTileEntity(pos) != null) return false;
        IBlockState state = world.getBlockState(pos);
        Material material = state.getMaterial();
        return world.isAirBlock(pos) || material == Material.LEAVES || material == Material.PLANTS
            || material == Material.VINE || material == Material.SNOW || state.getBlock().isReplaceable(world, pos);
    }

    private static void place(World world, BlockPos pos, IBlockState state) {
        if (canReplace(world, pos)) world.setBlockState(pos, state, 2);
    }

    private static void column(World world, Random rand, BlockPos base, int height, DragonRoostRuins.Palette palette,
                               boolean dirtFoot) {
        int foot = dirtFoot ? 1 + rand.nextInt(2) : 0;
        for (int y = 0; y < height; y++) {
            place(world, base.up(y), y < foot ? palette.dirt : palette.cobblestone);
        }
    }

    private static void pillar(World world, Random rand, BlockPos anchor, EnumFacing along,
                               DragonRoostRuins.Palette palette) {
        BlockPos base = base(world, anchor);
        if (base == null) return;
        int height = 4 + rand.nextInt(6);
        boolean dirtFoot = rand.nextInt(3) == 0;
        column(world, rand, base, height, palette, dirtFoot);
        if (rand.nextBoolean()) {
            BlockPos side = base(world, anchor.offset(along));
            if (side != null && Math.abs(side.getY() - base.getY()) <= 1) {
                column(world, rand, side, height - 1 - rand.nextInt(3), palette, dirtFoot);
            }
        }
        if (rand.nextInt(3) == 0) {
            // A crooked cap like a snapped-off spire.
            EnumFacing lean = EnumFacing.HORIZONTALS[rand.nextInt(4)];
            place(world, base.up(height).offset(lean), palette.cobblestone);
            if (rand.nextBoolean()) place(world, base.up(height + 1).offset(lean), palette.cobblestone);
        }
    }

    private static void arch(World world, Random rand, BlockPos anchor, EnumFacing along,
                             DragonRoostRuins.Palette palette) {
        int gap = 2 + rand.nextInt(2);
        BlockPos left = base(world, anchor);
        BlockPos right = base(world, anchor.offset(along, gap + 1));
        if (left == null || right == null || Math.abs(left.getY() - right.getY()) > 3) return;
        int top = Math.max(left.getY(), right.getY()) + 6 + rand.nextInt(4);
        boolean broken = rand.nextInt(4) == 0;
        boolean thick = rand.nextBoolean();
        EnumFacing depth = along.rotateY();
        int brokenLeg = rand.nextInt(2);
        BlockPos[] legs = {left, right};
        for (int leg = 0; leg < 2; leg++) {
            int legTop = broken && leg == brokenLeg ? top - 3 - rand.nextInt(3) : top;
            for (int d = 0; d < (thick ? 2 : 1); d++) {
                BlockPos foot = legs[leg].offset(depth, d);
                for (int y = foot.getY(); y <= legTop; y++) {
                    place(world, new BlockPos(foot.getX(), y, foot.getZ()), palette.cobblestone);
                }
            }
        }
        for (int i = 0; i <= gap + 1; i++) {
            if (broken && (brokenLeg == 0 ? i < gap / 2 + 1 : i > gap / 2 + 1)) continue;
            for (int d = 0; d < (thick ? 2 : 1); d++) {
                BlockPos lintel = new BlockPos(left.getX(), top, left.getZ()).offset(along, i).offset(depth, d);
                place(world, lintel, palette.cobblestone);
                if (i > 0 && i <= gap && rand.nextInt(3) == 0) place(world, lintel.up(), palette.cobblestone);
            }
        }
    }

    private static void deadTree(World world, Random rand, BlockPos anchor, DragonRoostRuins.Palette palette) {
        BlockPos base = base(world, anchor);
        if (base == null) return;
        int height = 5 + rand.nextInt(4);
        for (int y = 0; y < height; y++) {
            place(world, base.up(y), palette.stone);
        }
        int branches = 2 + rand.nextInt(3);
        List<EnumFacing> directions = new ArrayList<>();
        Collections.addAll(directions, EnumFacing.HORIZONTALS);
        Collections.shuffle(directions, rand);
        for (int b = 0; b < branches; b++) {
            EnumFacing direction = directions.get(b % directions.size());
            BlockPos pos = base.up(height / 2 + rand.nextInt(Math.max(1, height - height / 2 - 1)));
            int length = 1 + rand.nextInt(3);
            for (int i = 0; i < length; i++) {
                pos = pos.offset(direction);
                if (i > 0 || rand.nextBoolean()) pos = pos.up();
                place(world, pos, palette.stone);
            }
        }
        // A forked crown.
        EnumFacing fork = EnumFacing.HORIZONTALS[rand.nextInt(4)];
        place(world, base.up(height).offset(fork), palette.stone);
        place(world, base.up(height + 1).offset(fork.getOpposite()), palette.stone);
    }

    private static void boulder(World world, Random rand, BlockPos anchor, DragonRoostRuins.Palette palette) {
        BlockPos base = base(world, anchor);
        if (base == null) return;
        int r = 1 + rand.nextInt(2);
        BlockPos middle = base.up(r - 1);
        double limit = (r + 0.5) * (r + 0.5);
        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                for (int z = -r; z <= r; z++) {
                    if (x * x + y * y + z * z > limit || rand.nextInt(6) == 0) continue;
                    place(world, middle.add(x, y, z), rand.nextInt(4) == 0 ? palette.stone : palette.cobblestone);
                }
            }
        }
    }

    private static void brokenPair(World world, Random rand, BlockPos anchor, EnumFacing along,
                                   DragonRoostRuins.Palette palette) {
        for (int i = 0; i < 2; i++) {
            BlockPos base = base(world, anchor.offset(along, i * (2 + rand.nextInt(2))));
            if (base == null) continue;
            int height = 2 + rand.nextInt(4);
            column(world, rand, base, height, palette, rand.nextInt(4) == 0);
            if (rand.nextBoolean()) {
                place(world, base.up(height).offset(along.getOpposite()), palette.cobblestone);
            }
        }
    }
}
