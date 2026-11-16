package com.github.alexthe666.iceandfire.client.gui;

import com.github.alexthe666.iceandfire.IceAndFire;
import com.github.alexthe666.iceandfire.IceAndFireConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraftforge.fml.client.config.IConfigElement;

import java.util.ArrayList;
import java.util.List;

public class GuiIceAndFireConfig extends GuiConfig {
    public GuiIceAndFireConfig(GuiScreen parent) {
        super(parent, getCategories(), IceAndFire.MODID, false, false, "Ice And Fire Config");
        titleLine2 = IceAndFire.config.getConfigFile().getAbsolutePath();
    }

    private static List<IConfigElement> getCategories() {
        List<IConfigElement> elements = new ArrayList<>();
        for (String category : IceAndFireConfig.TOP_LEVEL_CATEGORIES) {
            elements.add(new ConfigElement(IceAndFire.config.getCategory(category)));
        }
        return elements;
    }
}
