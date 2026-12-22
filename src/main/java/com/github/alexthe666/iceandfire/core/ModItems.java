package com.github.alexthe666.iceandfire.core;

import com.github.alexthe666.iceandfire.item.IafItemRegistry;
import net.minecraft.item.Item.ToolMaterial;

/**
 * Not used by this mod. BetterSurvival's Ice and Fire integration links against this class name and
 * crashes at startup without it. The materials must be the same instances as in {@link IafItemRegistry}.
 */
public final class ModItems {

    public static final ToolMaterial silverTools = IafItemRegistry.silverTools;
    public static final ToolMaterial copperTools = IafItemRegistry.copperTools;
    public static final ToolMaterial boneTools = IafItemRegistry.boneTools;
    public static final ToolMaterial fireBoneTools = IafItemRegistry.fireBoneTools;
    public static final ToolMaterial iceBoneTools = IafItemRegistry.iceBoneTools;
    public static final ToolMaterial lightningBoneTools = IafItemRegistry.lightningBoneTools;
    public static final ToolMaterial myrmexChitin = IafItemRegistry.myrmexChitin;

    private ModItems() {
    }
}
