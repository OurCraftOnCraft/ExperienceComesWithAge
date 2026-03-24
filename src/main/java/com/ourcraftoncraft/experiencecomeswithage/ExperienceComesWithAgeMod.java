package com.ourcraftoncraft.experiencecomeswithage;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(ExperienceComesWithAgeMod.MODID)
public class ExperienceComesWithAgeMod {
    public static final String MODID = "experiencecomeswithage";

    public ExperienceComesWithAgeMod() {
        // Register config
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ECAConfig.SPEC, "experiencecomeswithage-server.toml");
        
        // ServerTickHandler is registered via @EventBusSubscriber annotation
    }
}

