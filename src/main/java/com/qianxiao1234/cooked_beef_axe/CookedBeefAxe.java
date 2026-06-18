package com.qianxiao1234.cooked_beef_axe;

import com.mojang.logging.LogUtils;
import com.qianxiao1234.cooked_beef_axe.event.ModCreativeTabEvents;
import com.qianxiao1234.cooked_beef_axe.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CookedBeefAxe.MOD_ID)
public class CookedBeefAxe {
    public static final String MOD_ID = "cooked_beef_axe";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CookedBeefAxe(IEventBus modEventBus) {
        LOGGER.info("战斧牛排模组加载中...");
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(ModCreativeTabEvents::addToCreativeTab);
    }
}