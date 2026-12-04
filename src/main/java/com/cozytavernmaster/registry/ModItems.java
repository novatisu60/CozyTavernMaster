package com.cozytavernmaster.registry;

import com.cozytavernmaster.CozyTavernMaster;
import com.cozytavernmaster.brew.data.DrinkData;
import com.cozytavernmaster.tcg.data.CardData;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(CozyTavernMaster.MOD_ID);

    public static final DeferredItem<Item> TAVERN_COIN =
            ITEMS.registerSimpleItem("tavern_coin", new Item.Properties().stacksTo(64));

    public static final DeferredItem<Item> BOOSTER_PACK =
            ITEMS.registerSimpleItem("booster_pack", new Item.Properties().stacksTo(16));

    public static final DeferredItem<Item> TCG_CARD =
            ITEMS.register("tcg_card", () -> new Item(new Item.Properties()
                    .stacksTo(16)
                    .component(ModDataComponents.CARD_DATA.get(), CardData.DEFAULT)));

    public static final DeferredItem<Item> CARD_BINDER =
            ITEMS.registerSimpleItem("card_binder", new Item.Properties().stacksTo(1));

    public static final DeferredItem<Item> WOODEN_TANKARD =
            ITEMS.registerSimpleItem("wooden_tankard", new Item.Properties().stacksTo(16));

    public static final DeferredItem<Item> ALE_BOTTLE =
            ITEMS.register("ale_bottle", () -> new Item(new Item.Properties()
                    .stacksTo(16)
                    .component(ModDataComponents.DRINK_DATA.get(), DrinkData.DEFAULT_ALE)));

    private ModItems() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
