# SteelFront Expansion (Minecraft 1.21.4)

Paper 1.21.4 starter plugin and custom resource-pack model definitions for a private STEEL FRONT-inspired nation-war server.

## Build

Requires Java 21 and Gradle 8+.

```bash
gradle build
```

Plugin jar: `build/libs/SteelFrontExpansion-0.1.0.jar`

## Install
1. Copy the jar to the Paper server `plugins/` folder.
2. Restart the server.
3. Give yourself a weapon with `/sfweapon rifle`, `/sfweapon pistol`, or `/sfweapon smg` (OP only).
4. Prepare and install the resource pack in `resource-pack/` for the custom visuals.

## Current prototype
- Admin weapon give command
- Rifle, pistol, SMG item identities
- Click-to-fire projectile behavior and different fire rates/damage
- CustomModelData model override starter resource pack

This is an initial working foundation, not a complete recreation of STEEL FRONT. Ammo/reload, custom PNG art, vehicles, research, factories, Towny integration, and war objectives are planned follow-up modules.
