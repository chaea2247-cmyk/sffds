## SteelFront Expansion (Minecraft Java 1.21.4)

Paper 1.21.4 / Java 21 inspired private nation-war plugin.

Build with JDK 21 and Gradle 8+: gradle build. Jar: build/libs/SteelFrontExpansion-0.2.0.jar

Implemented: rifle/pistol/SMG/shotgun custom items, projectile shooting, ammo magazines/reload, persistent SF currency and player payments, faction create/join/leave/info, basic factory production of ammo/steel/fuel, persistent chunk territory claims, war declaration ledger, faction research unlock ledger, OP prototype supply and vehicle items.

Commands: /sf weapon rifle|pistol|smg|shotgun (OP); /sf reload; /sf faction create/join/leave/info; /sf balance; /sf pay player amount; /sf factory status/produce ammo|steel|fuel; /sf vehicle tank|truck (OP); /sf supply medkit|ammo|radio|engineer (OP); /sf claim, unclaim, territory; /sf war declare <faction>|status; /sf research list|unlock <tech>.

Prototype limitations: vehicle controls, supply effects, GUI factories, territory/diplomacy/war, research and real ammunition inventory are not implemented yet. This code has not been built or live-server tested in this update.
Feature detail: see [docs/FEATURES.md](docs/FEATURES.md) and defaults in `src/main/resources/config.yml`.
