# DG Craft

Paper plugin starter for a single-world OpenWorld Minecraft server.

## Build
- Java 21
- Paper API 1.21.4
- Run: `mvn clean package`
- Output: `target/DG-Craft-1.0.0.jar`

## Included
- Creates/loads the `openworld` world.
- Main admin username: `NatStore123`.
- Console-only command: `admin <minecraft_username>`; grants persistent DG Craft admin access.
- `/dg` information menu and `/coins` balance.
- Action-bar HUD with XYZ, in-game day and coins.
- Coins for mining selected ores and defeating hostile mobs.

## Not included yet
This repository builds a plugin JAR, not a complete Pterodactyl server ZIP. Java/Bedrock crossplay requires separately installing Geyser and Floodgate. Playit.gg tunneling must be configured separately. Trader and medal-shop systems are not implemented in this starter.

## Install
1. Build with Java 21 and Maven.
2. Copy the JAR from `target/` into the Paper server's `plugins/` folder.
3. Start the server once. The plugin creates/loads `openworld`.
4. Configure Geyser/Floodgate and Playit.gg separately if needed.
