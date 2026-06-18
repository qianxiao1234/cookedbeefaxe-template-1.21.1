package com.qianxiao1234.cooked_beef_axe.event;

import com.qianxiao1234.cooked_beef_axe.item.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class ModCreativeTabEvents {

    public static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        // 添加到"工具与实用"物品栏
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.COOKED_BEEF_AXE.get());
        }
        // 添加到"食物与饮品"物品栏
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.COOKED_BEEF_AXE.get());
        }
    }
}