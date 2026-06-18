package com.qianxiao1234.cooked_beef_axe.item;

import com.qianxiao1234.cooked_beef_axe.CookedBeefAxe;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(CookedBeefAxe.MOD_ID);

    // 战斧牛排：木斧属性，可食用，耐久64，饱食度=3个熟牛排
    public static final DeferredItem<Item> COOKED_BEEF_AXE = ITEMS.register("cooked_beef_axe",
            () -> new AxeItem(
                    Tiers.WOOD,
                    new Item.Properties()
                            .food(new FoodProperties.Builder()
                                    .nutrition(24)
                                    .saturationModifier(0.8F)
                                    .build())
                            .durability(64)
            ));
}