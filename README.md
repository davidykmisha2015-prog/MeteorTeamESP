# TeamESP

A [Meteor Client](https://meteorclient.com/) addon for Minecraft 26.3 by **JustADux**.

Adds the `TeamESP` (`team-esp`) module in the **Render** category to highlight teammates through walls and prevent accidental hits (Anti-Friendly Fire).

## Features

- **3D Box ESP**: Renders an interpolated 3D bounding box around teammates with a customizable color (`box-color`, default green `RGBA(0, 255, 0, 100)`).
- **Teammate List**: Configure teammate usernames via the `teammates` setting using case-insensitive matching.
- **Anti-Friendly Fire**: Blocks outgoing attacks against teammates by cancelling `AttackEntityEvent`.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/) for Minecraft **26.3**.
2. Download [Meteor Client](https://meteorclient.com/) for Minecraft **26.3**.
3. Download [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin).
4. Place the Meteor Client `.jar`, Fabric Language Kotlin `.jar`, and `TeamESP` `.jar` into your `.minecraft/mods` folder.
5. Launch Minecraft with the Fabric 26.3 profile and enable **Team ESP** under the **Render** category.

## Preview

![Preview](Preview.png)
