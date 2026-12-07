# SteelFront Expansion feature catalog

## Player and nation systems
- Persistent balance, starter SF currency, player-to-player payment.
- Faction creation, joining, leaving and member count.
- Persistent chunk claims by world and chunk coordinates.
- Territory ownership lookup and unclaiming owned territory.
- Basic war declaration and war status tracking.
- Faction technology unlock ledger.

## Infantry combat
- SF-01 rifle, M1911 pistol, MP-18 SMG, SF-12 shotgun.
- Click-to-fire projectiles, per-weapon damage/cooldown.
- Magazine sizes and manual reload.
- Weapon PDC identity prevents ordinary items from being treated as plugin weapons.

## Industry and supplies
- Prototype factory production ledger for ammo, steel and fuel, currency deducted.
- Admin-issued medkit, ammunition, radio and engineer supply themed items.
- Admin vehicle prototype items for tank/truck.

## Current command set
- /sf weapon rifle|pistol|smg|shotgun (OP)
- /sf reload
- /sf faction create <name>|join <name>|leave|info
- /sf balance
- /sf pay <player> <amount>
- /sf factory status|produce ammo|steel|fuel
- /sf claim, /sf unclaim, /sf territory
- /sf war declare <faction>, /sf war status
- /sf research list|unlock <tech>
- /sf vehicle tank|truck (OP), /sf supply medkit|ammo|radio|engineer (OP)

## Next full-feature milestones
1. GUI inventory menus and persistent SQL storage
2. Claims protection, permissions, borders and map visualization
3. War schedule, scoring, capture objectives, ceasefire and alliance treaties
4. Actual vehicle entities with steering, seats, fuel, armor and weapons
5. Item ammo, reload animation, recoil, spread, hit markers and attachments
6. Production buildings, recipes, workers, logistics and sell/buy market
7. Research prerequisites, faction-wide shared points and unlock effects
8. Kit effects, radio channels, deployable structures and engineer repair
9. Audit logs, anti-exploit checks, config migrations and automated integration tests

This is a substantial feature prototype, not yet a production-ready large-server release. Claims and wars are tracked but do not yet enforce land protection or combat objectives. Research unlocks are stored but do not yet modify stats.
