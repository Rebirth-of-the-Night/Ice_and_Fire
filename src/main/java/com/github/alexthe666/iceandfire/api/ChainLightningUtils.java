package com.github.alexthe666.iceandfire.api;

import com.github.alexthe666.iceandfire.entity.EntityDragonLightningBolt;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import javax.annotation.Nullable;

/**
 * Not used by this mod. Exists for BetterSurvival, whose Ice and Fire integration links against this
 * class name. This mod has no chain lightning, so it strikes with the lightning dragonbone sword's bolt.
 */
public final class ChainLightningUtils {

    private ChainLightningUtils() {
    }

    /** Without an attacker, as for thrown spears, the bolt damages nothing. */
    public static void createChainLightningFromTarget(World world, EntityLivingBase target, @Nullable EntityLivingBase attacker) {
        if (world.isRemote || target.isDead) {
            return;
        }
        world.spawnEntity(new EntityDragonLightningBolt(world, target.posX, target.posY, target.posZ, attacker, target));
    }
}
