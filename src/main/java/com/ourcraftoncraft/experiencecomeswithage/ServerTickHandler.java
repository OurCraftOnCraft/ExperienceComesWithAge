package com.ourcraftoncraft.experiencecomeswithage;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod.EventBusSubscriber(modid = ExperienceComesWithAgeMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ServerTickHandler {
    private static int tickCounter = 0;
    private static int cachedIntervalTicks = -1;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        // Only run on END phase and on logical server
        if (event.phase != TickEvent.Phase.END || event.side.isClient()) {
            return;
        }

        // Check if mod is enabled
        if (!ECAConfig.ENABLED.get()) {
            return;
        }

        // Calculate interval ticks if not cached or if config changed
        int intervalTicks = calculateIntervalTicks();
        if (cachedIntervalTicks != intervalTicks) {
            cachedIntervalTicks = intervalTicks;
            // Reset counter when interval changes to avoid timing issues
            tickCounter = 0;
        }

        // Increment tick counter
        tickCounter++;

        // Check if it's time to award XP
        if (tickCounter >= intervalTicks) {
            awardXPToPlayers();
            tickCounter = 0;
        }
    }

    private static int calculateIntervalTicks() {
        int intervalSeconds = ECAConfig.INTERVAL_SECONDS.get();
        return intervalSeconds * 20; // 20 ticks per second
    }

    private static void awardXPToPlayers() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return;
        }

        int xpPerInterval = ECAConfig.XP_PER_INTERVAL.get();
        boolean onlySurvival = ECAConfig.ONLY_SURVIVAL.get();

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            // Check game mode filter if enabled
            if (onlySurvival && player.gameMode.getGameModeForPlayer() != GameType.SURVIVAL) {
                continue;
            }

            // Award XP as raw points
            player.giveExperiencePoints(xpPerInterval);
        }
    }
}

