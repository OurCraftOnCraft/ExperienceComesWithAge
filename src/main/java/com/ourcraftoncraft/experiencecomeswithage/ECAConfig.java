package com.ourcraftoncraft.experiencecomeswithage;

import net.minecraftforge.common.ForgeConfigSpec;

public class ECAConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.IntValue XP_PER_INTERVAL;
    public static final ForgeConfigSpec.IntValue INTERVAL_SECONDS;
    public static final ForgeConfigSpec.BooleanValue ONLY_SURVIVAL;

    static {
        BUILDER.push("Experience Comes With Age Configuration");

        ENABLED = BUILDER
                .comment("Enable or disable the mod")
                .define("enabled", true);

        XP_PER_INTERVAL = BUILDER
                .comment("Number of XP points to award per interval")
                .defineInRange("xpPerInterval", 7, 0, Integer.MAX_VALUE);

        INTERVAL_SECONDS = BUILDER
                .comment("Interval in seconds between XP awards")
                .defineInRange("intervalSeconds", 60, 1, Integer.MAX_VALUE);

        ONLY_SURVIVAL = BUILDER
                .comment("Only award XP to players in Survival mode")
                .define("onlySurvival", false);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}



