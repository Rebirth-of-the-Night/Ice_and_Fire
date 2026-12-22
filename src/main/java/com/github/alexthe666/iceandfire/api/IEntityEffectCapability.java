package com.github.alexthe666.iceandfire.api;

/**
 * Not used by this mod. Exists for BetterSurvival, whose Ice and Fire integration links against this
 * class name. See {@link InFCapabilities}.
 */
public interface IEntityEffectCapability {

    void setFrozen(int ticks);

    boolean isStoned();
}
