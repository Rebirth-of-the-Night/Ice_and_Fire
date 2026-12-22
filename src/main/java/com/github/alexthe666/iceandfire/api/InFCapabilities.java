package com.github.alexthe666.iceandfire.api;

import com.github.alexthe666.iceandfire.entity.FrozenEntityProperties;
import com.github.alexthe666.iceandfire.entity.StoneEntityProperties;
import com.github.alexthe666.iceandfire.util.IsImmune;
import net.ilexiconn.llibrary.server.entity.EntityPropertiesHandler;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;

/**
 * Not used by this mod. Exists for BetterSurvival, whose Ice and Fire integration links against this
 * class name. Forwards to this mod's own freeze and petrification properties.
 */
public final class InFCapabilities {

    /** Freeze time of this mod's own ice dragonbone sword. BetterSurvival asks for 200 ticks. */
    private static final int MAX_FROZEN_TICKS = 50;

    private InFCapabilities() {
    }

    /** Never null: BetterSurvival calls setFrozen on the result without checking it. */
    public static IEntityEffectCapability getEntityEffectCapability(EntityLivingBase entity) {
        return new EntityEffects(entity);
    }

    private static final class EntityEffects implements IEntityEffectCapability {
        private final EntityLivingBase entity;

        private EntityEffects(EntityLivingBase entity) {
            this.entity = entity;
        }

        @Override
        public void setFrozen(int ticks) {
            if (IsImmune.toDragonIce(entity)) {
                return;
            }
            FrozenEntityProperties properties = EntityPropertiesHandler.INSTANCE.getProperties(entity, FrozenEntityProperties.class);
            if (properties != null) {
                properties.setFrozenFor(Math.min(ticks, MAX_FROZEN_TICKS));
            }
        }

        @Override
        public boolean isStoned() {
            if (!(entity instanceof EntityLiving)) {
                return false;
            }
            StoneEntityProperties properties = EntityPropertiesHandler.INSTANCE.getProperties(entity, StoneEntityProperties.class);
            return properties != null && properties.isStone;
        }
    }
}
