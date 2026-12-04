package com.cozytavernmaster.registry;

import com.cozytavernmaster.CozyTavernMaster;
import com.cozytavernmaster.brew.data.DrinkData;
import com.cozytavernmaster.tcg.data.CardData;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.UUID;

public final class ModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, CozyTavernMaster.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CardData>> CARD_DATA =
            DATA_COMPONENTS.registerComponentType("card_data", builder -> builder
                    .persistent(CardData.CODEC)
                    .networkSynchronized(CardData.STREAM_CODEC));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<DrinkData>> DRINK_DATA =
            DATA_COMPONENTS.registerComponentType("drink_data", builder -> builder
                    .persistent(DrinkData.CODEC)
                    .networkSynchronized(DrinkData.STREAM_CODEC));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<UUID>> BINDER_ID =
            DATA_COMPONENTS.registerComponentType("binder_id", builder -> builder
                    .persistent(UUIDUtil.CODEC)
                    .networkSynchronized(UUIDUtil.STREAM_CODEC));

    private ModDataComponents() {
    }

    public static void register(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
    }
}
