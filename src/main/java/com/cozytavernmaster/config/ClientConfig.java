package com.cozytavernmaster.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ClientConfig {
    public static final ModConfigSpec SPEC;

    // Cozy HUD
    public static final ModConfigSpec.BooleanValue ENABLE_COZY_HUD;
    public static final ModConfigSpec.IntValue HUD_OFFSET_X;
    public static final ModConfigSpec.IntValue HUD_OFFSET_Y;

    // Visual Comfort
    public static final ModConfigSpec.DoubleValue TIPSY_CAMERA_SWAY_INTENSITY;
    public static final ModConfigSpec.DoubleValue TIPSY_WARM_VIGNETTE_INTENSITY;

    // UI Animations
    public static final ModConfigSpec.BooleanValue ENABLE_CARD_ANIMATIONS;
    public static final ModConfigSpec.BooleanValue ENABLE_FOIL_SHIMMER;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Minimal Cozy HUD overlay preferences").push("hud");
        ENABLE_COZY_HUD = builder
                .comment("Display the minimal Cozy HUD when seated at a tavern table or under a drink buff.")
                .define("enableCozyHud", true);
        HUD_OFFSET_X = builder
                .comment("Horizontal pixel offset for the Cozy HUD overlay.")
                .defineInRange("hudOffsetX", 12, -500, 500);
        HUD_OFFSET_Y = builder
                .comment("Vertical pixel offset for the Cozy HUD overlay.")
                .defineInRange("hudOffsetY", 12, -500, 500);
        builder.pop();

        builder.comment("Accessibility and visual comfort settings for Tipsy effects").push("visuals");
        TIPSY_CAMERA_SWAY_INTENSITY = builder
                .comment("Camera sway intensity when tipsy (set to 0.0 to disable motion completely).")
                .defineInRange("tipsyCameraSwayIntensity", 0.5, 0.0, 1.0);
        TIPSY_WARM_VIGNETTE_INTENSITY = builder
                .comment("Warm amber screen-edge vignette intensity when tipsy (0.0 disables).")
                .defineInRange("tipsyWarmVignetteIntensity", 0.6, 0.0, 1.0);
        builder.pop();

        builder.comment("TCG dynamic GUI and rendering options").push("ui");
        ENABLE_CARD_ANIMATIONS = builder
                .comment("Enable smooth cubic-bezier hover and pack-opening card animations.")
                .define("enableCardAnimations", true);
        ENABLE_FOIL_SHIMMER = builder
                .comment("Enable dynamic foil/holo shimmer effect on special cards.")
                .define("enableFoilShimmer", true);
        builder.pop();

        SPEC = builder.build();
    }

    private ClientConfig() {
    }
}
