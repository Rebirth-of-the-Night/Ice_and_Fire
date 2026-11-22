package com.github.alexthe666.iceandfire.entity.tile;

import com.github.alexthe666.iceandfire.IceAndFire;
import com.github.alexthe666.iceandfire.entity.EntityGhost;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.world.EnumDifficulty;

import java.util.concurrent.ThreadLocalRandom;

public class TileEntityGhostChest extends TileEntityChest {

    private int ghostsReleased;

    @Override
    public void openInventory(EntityPlayer player) {
        super.openInventory(player);
        int maxGhosts = IceAndFire.CONFIG.ghostChestMaxGhosts;
        if (this.world.isRemote || player.isSpectator() || this.world.getDifficulty() == EnumDifficulty.PEACEFUL
                || (maxGhosts >= 0 && this.ghostsReleased >= maxGhosts)) {
            return;
        }
        if (maxGhosts >= 0) {
            this.ghostsReleased++;
            this.markDirty();
        }
        EntityGhost ghost = new EntityGhost(world);
        ghost.moveToBlockPosAndAngles(this.pos.add(0.5, 0.5, 0.5),
                ThreadLocalRandom.current().nextFloat() * 360F, 0);
        ghost.onInitialSpawn(world.getDifficultyForLocation(this.pos), null);
        if (!player.isCreative()) {
            ghost.setAttackTarget(player);
        }
        world.spawnEntity(ghost);
        ghost.setAnimation(EntityGhost.ANIMATION_SCARE);
        ghost.setHomePosAndDistance(this.pos, 4);
        ghost.setFromChest(true);
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        this.ghostsReleased = compound.getInteger("GhostsReleased");
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setInteger("GhostsReleased", this.ghostsReleased);
        return compound;
    }
}
