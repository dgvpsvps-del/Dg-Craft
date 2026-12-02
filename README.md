# DG Craft

Single-world Minecraft survival server plugin for Paper.

## Features
- One world: `openworld` (no SMP/PvP/OneBlock mode selector).
- Java server foundation with Bedrock crossplay support when Geyser and Floodgate are installed separately.
- Console-only `admin <minecraft_username>` command. Grants are stored in the plugin config and survive restarts.
- Main admin account: `NatStore123`.
- Basic coin rewards for mining selected ores and defeating hostile mobs.
- Action-bar HUD showing coordinates, Minecraft day and coins.
- Basic `/dg` information menu and `/coins` balance command.

## Build
Requires Java 21 and Maven.

```bash
mvn clean package
```

The plugin JAR is created in `target/DG-Craft-1.0.0.jar`.

## Pterodactyl setup
1. Use a Paper Minecraft Java server egg with Java 21.
2. Put the built plugin JAR in the server's `plugins` folder.
3. Restart the server.
4. Set up Geyser and Floodgate separately for Bedrock access.
5. Configure Playit.gg separately for public connectivity. Never put Playit tokens in this public repository.

## Console admin command
Run from the Pterodactyl console (without a slash):

```
admin Steve123
```

Players cannot use this command. The target username is saved in `plugins/DG-Craft/config.yml`.

## Scope
This repository contains the Paper plugin source, not a complete Minecraft server distribution or a preconfigured Pterodactyl server ZIP. Trader/medal-shop systems and Playit tunnel automation are not included yet.
