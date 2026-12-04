package com.cozytavernmaster.registry;

import com.cozytavernmaster.CozyTavernMaster;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CozyTavernMaster.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB =
            CREATIVE_MODE_TABS.register("main", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cozytavernmaster.main"))
                    .icon(() -> ModItems.WOODEN_TANKARD.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.TAVERN_COIN.get());
                        output.accept(ModItems.BOOSTER_PACK.get());
                        output.accept(ModItems.TCG_CARD.get());
                        output.accept(ModItems.CARD_BINDER.get());
                        output.accept(ModItems.WOODEN_TANKARD.get());
                        output.accept(ModItems.ALE_BOTTLE.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
