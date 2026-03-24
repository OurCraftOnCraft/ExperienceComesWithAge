# Experience Comes With Age

A Minecraft Forge 1.20.1 mod that automatically awards experience points to all online players at regular intervals.

## Features

- **Automatic XP Awards**: Every online player receives configurable XP points every configurable interval
- **Server-Side Authoritative**: All logic runs on the server to prevent cheating
- **Works Everywhere**: Compatible with dedicated servers and singleplayer (integrated server)
- **No Double Awards**: Properly handles integrated server + client to prevent duplicate XP
- **Fully Configurable**: Customize XP amount, interval, and game mode restrictions
- **Pause-Aware**: Automatically pauses when the server is paused (no ticks = no awards)

## Configuration

The mod creates a configuration file at `config/experiencecomeswithage-server.toml` with the following options:

- `enabled` (default: `true`): Enable or disable the mod
- `xpPerInterval` (default: `7`): Number of XP points to award per interval
- `intervalSeconds` (default: `60`): Interval in seconds between XP awards
- `onlySurvival` (default: `false`): Only award XP to players in Survival mode

### Example Configuration

```toml
[experiencecomeswithage]
    enabled = true
    xpPerInterval = 7
    intervalSeconds = 60
    onlySurvival = false
```

## How It Works

- Uses Forge's `TickEvent.ServerTickEvent` to track server ticks
- Awards XP every `intervalSeconds * 20` ticks (20 ticks per second)
- Only runs on the logical server side (Phase.END)
- Iterates through all online players and awards raw XP points using `giveExperiencePoints()`
- Respects game mode filters if `onlySurvival` is enabled

## Technical Details

### Implementation

- **Mod Class**: `ExperienceComesWithAgeMod` - Initializes the mod and registers configuration
- **Config Class**: `ECAConfig` - Forge config specification with all settings
- **Tick Handler**: `ServerTickHandler` - Handles server ticks and XP awarding logic

### Requirements

- Minecraft 1.20.1
- Forge 47.4.10 or higher
- Java 17+

### Building

1. Clone this repository
2. Run `./gradlew build` (or `gradlew.bat build` on Windows)
3. Find the mod JAR in `build/libs/`

### Installation

1. Install Forge 1.20.1-47.4.10
2. Place the mod JAR file in your `mods` folder
3. Launch the game
4. Configure settings in `config/experiencecomeswithage-server.toml` if needed

## License

This mod is part of the OurCraftOnCraft project.