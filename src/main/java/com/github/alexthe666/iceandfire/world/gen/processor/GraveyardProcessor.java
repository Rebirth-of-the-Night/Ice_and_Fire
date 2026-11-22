package com.github.alexthe666.iceandfire.world.gen.processor;

import com.github.alexthe666.iceandfire.block.keletu.BlockGhostChest;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.storage.loot.LootTableList;

import javax.annotation.Nullable;
import java.util.Random;

public class GraveyardProcessor implements ITemplateProcessor {

    private float integrity = 1.0F;
    public static final ResourceLocation GHOST_CHEST_LOOT = LootTableList.register(new ResourceLocation("iceandfire", "graveyard_chest"));

    @Nullable
    @Override
    public Template.BlockInfo processBlock(World worldIn, BlockPos pos, Template.BlockInfo blockInfoIn) {
        if (worldIn.rand.nextFloat() <= integrity) {
            if (blockInfoIn.blockState.getBlock() instanceof BlockGhostChest) {
                Random rand = new Random(worldIn.getSeed() + pos.toLong());
                NBTTagCompound tag = blockInfoIn.tileentityData == null ? new NBTTagCompound() : blockInfoIn.tileentityData;
                tag.setString("LootTable", GHOST_CHEST_LOOT.toString());
                tag.setLong("LootTableSeed", rand.nextLong());
                return new Template.BlockInfo(pos, blockInfoIn.blockState, tag);
            }
        }
        IBlockState soil = adaptToBiome(worldIn.getBiome(pos), blockInfoIn.blockState);
        return soil == blockInfoIn.blockState ? blockInfoIn : new Template.BlockInfo(pos, soil, blockInfoIn.tileentityData);
    }

    /** Swaps the template's grass, dirt and plants for the biome's own surface so the graveyard does not sit as a green patch in deserts or mesas. */
    public static IBlockState adaptToBiome(Biome biome, IBlockState state) {
        if (biome.topBlock.getBlock() == Blocks.GRASS) {
            return state;
        }
        Block block = state.getBlock();
        if (block == Blocks.GRASS) {
            return biome.topBlock;
        }
        if (block == Blocks.DIRT && state.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.DIRT) {
            return biome.fillerBlock;
        }
        if (block == Blocks.TALLGRASS || block == Blocks.RED_FLOWER || block == Blocks.YELLOW_FLOWER
                || (block == Blocks.DOUBLE_PLANT && state.getValue(BlockDoublePlant.HALF) == BlockDoublePlant.EnumBlockHalf.LOWER)) {
            return supportsDeadBush(biome.topBlock.getBlock()) ? Blocks.DEADBUSH.getDefaultState() : Blocks.AIR.getDefaultState();
        }
        if (block == Blocks.DOUBLE_PLANT) {
            return Blocks.AIR.getDefaultState();
        }
        return state;
    }

    private static boolean supportsDeadBush(Block ground) {
        return ground == Blocks.SAND || ground == Blocks.HARDENED_CLAY || ground == Blocks.STAINED_HARDENED_CLAY || ground == Blocks.DIRT;
    }
}
