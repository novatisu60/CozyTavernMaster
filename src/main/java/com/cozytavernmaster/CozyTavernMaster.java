package com.cozytavernmaster;

import com.cozytavernmaster.config.ClientConfig;
import com.cozytavernmaster.config.CommonConfig;
import com.cozytavernmaster.registry.ModAttachments;
import com.cozytavernmaster.registry.ModBlockEntities;
import com.cozytavernmaster.registry.ModBlocks;
import com.cozytavernmaster.registry.ModCreativeTabs;
import com.cozytavernmaster.registry.ModDataComponents;
import com.cozytavernmaster.registry.ModItems;
import com.cozytavernmaster.registry.ModMenus;
import com.cozytavernmaster.registry.ModRecipes;
import com.cozytavernmaster.registry.ModSounds;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(CozyTavernMaster.MOD_ID)
public final class CozyTavernMaster {
    public static final String MOD_ID = "cozytavernmaster";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CozyTavernMaster(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);

        ModDataComponents.register(modEventBus);
        ModAttachments.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenus.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModSounds.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        LOGGER.info("Cozy Tavern Master initialized for NeoForge 1.21.1.");
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
