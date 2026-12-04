package com.cozytavernmaster.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class CommonConfig {
    public static final ModConfigSpec SPEC;

    // WorldGen & Loot
    public static final ModConfigSpec.BooleanValue ENABLE_TAVERN_STRUCTURES;
    public static final ModConfigSpec.DoubleValue TAVERN_LOOT_WEIGHT_MULTIPLIER;

    // Brewing & Fermentation
    public static final ModConfigSpec.DoubleValue FERMENTATION_SPEED_MULTIPLIER;
    public static final ModConfigSpec.DoubleValue AGING_SPEED_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue ENABLE_TIPSY_EFFECTS;
    public static final ModConfigSpec.IntValue TIPSY_THRESHOLD;

    // TCG Rules & Drop Rates
    public static final ModConfigSpec.IntValue BOOSTER_PACK_CARD_COUNT;
    public static final ModConfigSpec.DoubleValue LEGENDARY_DROP_CHANCE;
    public static final ModConfigSpec.IntValue DUEL_STARTING_HEALTH;
    public static final ModConfigSpec.IntValue DUEL_TURN_TIME_LIMIT_SECONDS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("World generation and GlobalLootModifier settings").push("worldgen");
        ENABLE_TAVERN_STRUCTURES = builder
                .comment("Enable natural generation of Roadside Inns and Cozy Taverns.")
                .define("enableTavernStructures", true);
        TAVERN_LOOT_WEIGHT_MULTIPLIER = builder
                .comment("Multiplier applied to Cozy Tavern Master GlobalLootModifier drop chances.")
                .defineInRange("tavernLootWeightMultiplier", 1.0, 0.0, 5.0);
        builder.pop();

        builder.comment("Brewing, fermentation barrel, and tipsy gameplay settings").push("brewing");
        FERMENTATION_SPEED_MULTIPLIER = builder
                .comment("Multiplier for fermentation speed (higher = faster fermentation).")
                .defineInRange("fermentationSpeedMultiplier", 1.0, 0.1, 10.0);
        AGING_SPEED_MULTIPLIER = builder
                .comment("Multiplier for barrel aging speed toward 5-star Masterwork quality.")
                .defineInRange("agingSpeedMultiplier", 1.0, 0.1, 10.0);
        ENABLE_TIPSY_EFFECTS = builder
                .comment("Enable non-lethal Tipsy state after rapid drink consumption.")
                .define("enableTipsyEffects", true);
        TIPSY_THRESHOLD = builder
                .comment("Cumulative alcohol points before the player becomes lightly tipsy.")
                .defineInRange("tipsyThreshold", 35, 10, 200);
        builder.pop();

        builder.comment("Tavern TCG booster packs and duel table rules").push("tcg");
        BOOSTER_PACK_CARD_COUNT = builder
                .comment("Number of cards granted when opening a Tavern Booster Pack.")
                .defineInRange("boosterPackCardCount", 5, 1, 10);
        LEGENDARY_DROP_CHANCE = builder
                .comment("Base probability (0.0 - 1.0) of pulling a Tavern Legend card in the rare slot.")
                .defineInRange("legendaryDropChance", 0.04, 0.0, 1.0);
        DUEL_STARTING_HEALTH = builder
                .comment("Starting Hearth Health for each player in a Tavern Duel Table match.")
                .defineInRange("duelStartingHealth", 20, 10, 50);
        DUEL_TURN_TIME_LIMIT_SECONDS = builder
                .comment("Turn timer in seconds for multiplayer duels (0 disables timer).")
                .defineInRange("duelTurnTimeLimitSeconds", 45, 0, 300);
        builder.pop();

        SPEC = builder.build();
    }

    private CommonConfig() {
    }
}
