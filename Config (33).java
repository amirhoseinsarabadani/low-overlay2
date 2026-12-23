package com.lowoverlay;

import net.minecraftforge.common.ForgeConfigSpec;

/** config/lowoverlay-client.toml */
public final class Config {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.DoubleValue FIRE;
    public static final ForgeConfigSpec.DoubleValue SHIELD;
    public static final ForgeConfigSpec.DoubleValue TOTEM;
    public static final ForgeConfigSpec.BooleanValue HIDE_WATER;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        FIRE = b.comment("How far the fire overlay is moved down. 0 = vanilla").defineInRange("fireOffset", 0.30D, 0.0D, 1.0D);
        SHIELD = b.comment("How far a held shield is moved down. 0 = vanilla").defineInRange("shieldOffset", 0.20D, 0.0D, 1.0D);
        TOTEM = b.comment("How far a held totem is moved down. 0 = vanilla").defineInRange("totemOffset", 0.20D, 0.0D, 1.0D);
        HIDE_WATER = b.comment("Hide the underwater texture on the screen").define("hideWaterOverlay", true);
        SPEC = b.build();
    }

    private Config() {}
}
