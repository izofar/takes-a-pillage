<p align="center"><img src="https://i.imgur.com/29VEnDg.png" alt="It Takes a Pillage" width="672"></p>

> Advancing the pillager civilization.

Herein lies my changelog and motivation for developing a mod for Minecraft aiming to advance the capabilities of the pillager civilization, as well as provide additional challenges and compelling gameplay in the survival game mode.

<hr/>

## 🧠 Motivation

Modifications and additions to pillager structure spawning offer wide potential to introduce new lore implications.

Pillager camps spawn in the overworld. These are medium-sized pillager bases scattered throughout flat terrain, with additional loot and enemies. Bastilles are firmer pillager establishments, where prisoners and pillaged loot are brought. Higher still, the evokers keep their temples in the mountains, and wandering villagers set up camps and totems of their own.

These new structures need new enemies. Vanilla-themed variations on the pillager patrol these structures, including the archer, skirmisher, and legioner.

Pillagers won't only sit idly waiting for a player with bad omen to attack a village. Sieges on villages can occur any night, and warbands ride out across the land.

<hr/>

## 📖 Current Features

### Blocks
* Added **Stale Wart**, a worn-out nether wart that grows on gravel in pillager temples. It never grows further and cannot be replanted

### Items
* Added the **Ravager Horn**, one of which is always dropped by slain ravagers. Each toot raises the player's bad omen, up to level V, and the horn breaks after one use
* Added the **Bastille Blues Music Disc**, by izofar, which can be found in bastilles
* Added **Stale Wart**, which brews like nether wart and crafts into nether wart blocks and red nether bricks
* Added spawn eggs for new mobs
* Drinking milk no longer removes bad omen (configurable)

### Mobs
* Added the **Archer**, a quick, hooded pillager that wields a bow
* Added the **Skirmisher**, a very fast, axe-wielding pillager with limited visibility
* Added the **Legioner**, an armored pillager equipped with sword and shield, who leads warbands on an iron-armored war horse
* Added the **Clay Golem**, a weaker but faster golem that is cheaper to summon
* Archers, skirmishers, and legioners join raids

### World
* Added **Pillager Camps** which generate over flat terrain in the overworld
* Added **Bastilles** which generate over flat terrain in the overworld
* Added **Pillager Campsites** and **Villager Campsites**, with abandoned variants of each
* Added **Pillager Temples**, which generate high in the mountains and are guarded by a clan of evokers and vex spawners
* Added **Villager Totems**, in inland, shore, ocean, and mountain styles
* **Pillage Sieges** may happen in villages during nighttime (configurable)
* **Warband Patrols** of illagers, led by a mounted legioner, roam the overworld (configurable)
* Natural iron golem spawning has been replaced by clay golems, at a rate set per difficulty (configurable)

### GUI
* Added Advancements to be achieved by exploring It Takes a Pillage's features
* Added a config screen, opened from the mod list (Forge) or Mod Menu (Fabric)

<hr/>

## 📦 CHANGELOG

### v1.1.0
#### Feature
* Forge, Fabric, and NeoForge now build from a single codebase
* Added Warband Patrols, led by a legioner on an iron-armored war horse (configurable)
* Added Villager Campsites and Pillager Campsites, with abandoned variants of each
* Added Pillager Temples, guarded by a clan of evokers and vex spawners
* Added Villager Totems in inland, shore, ocean, and mountain styles
* Added Stale Wart, found in pillager temples
* Added 6 new advancements
* Moved settings to their own file, `config/takesapillage-common.toml`; existing Forge settings are carried over
* Gave every mob its own model layer, so resource packs such as Fresh Animations no longer change them by accident
* Added Russian and Ukrainian Localization
#### Bug
* Fixed villages re-rolling their golems on every chunk load, which caused invisible golems, a crash with DimThread, and other mods' golems turning into clay golems
* Fixed pillage sieges running twice per night and happening on Peaceful
* Fixed blocking an archer's arrow not granting "Not Today, Thank You", and Projectile Protection not working against archers
* Fixed ravagers no longer dropping their saddle
* Fixed the ravager horn not breaking when held to the end, raising bad omen when it didn't sound, and clearing bad omen while raids are disabled
* Fixed `/locate` hanging on some structures and with terrain mods such as Tectonic
* Removed infested blocks from bastille walls
* [Fabric] Fixed jukeboxes treating the Bastille Blues disc as 66 minutes long instead of 3 minutes 18 seconds
* Fixed a pillager camp path piece pointing at a missing jigsaw pool, which logged a warning when camps generated
<hr/>

### v1.0.3
#### Feature
* Ported to 1.20.1
* Added a config screen, with localization
* Changed the clay golem toggle to a rate of replacement per difficulty (still toggleable)
* The ravager horn now uses the goat horn's animation
* Added issue templates for bug reports and suggestions
#### Bug
* Fixed a crash with mods that set mob targets, such as Reliquary
* Fixed the ravager horn item model orientation
* Fixed dedicated servers crashing on the config screen registration
<hr/>

### v1.0.2
#### Feature
* Added a config option to disable pillage sieges
* Added unique colors to spawn eggs
* Added witches to camp mob pools
* Reduced frequency of structures
* Slightly rebalanced structure loot
* Removed structures from Biomes O' Plenty's lavender fields
* Added Chinese Localization
* Ported to 1.19 Fabric
#### Bug
* Fixed archers fighting each other
* Fixed villagers not running from the new pillagers
* Fixed the summon command for iron golems
* Fixed clay golems exploding in numbers in villages
* Fixed incompatibility with the Extra Golems mod
* Fixed structure pieces
* [Fabric] Fixed milk not clearing status effects
<hr/>

### v1.0.1
#### Feature
* Ported to 1.16.5
* Added biome integration with Biomes O' Plenty, Oh the Biomes You'll Go, and Terralith
* Made the pillager camp's empty corner less likely
* Adjusted structure generation conditions
#### Bug
* Fixed structures generating over water
* Fixed the invisible root advancement and advancement localization
* Fixed a crash when drinking milk
* Fixed structure data in bastilles and pillager camps
* Fixed the skirmisher model texture size
<hr/>

### v1.0.0
#### Feature
* Ported to 1.18.2 and 1.19
* Added Bastilles
* Added the "Bastille Blues" music disc, by izofar, found in bastille gallows chests
* Ravagers now drop the ravager horn
* Added Advancements for locating the mod's structures
* Added localization
#### Bug
* Fixed the skirmisher being treated as a vindicator
* Fixed a broken biome tag that prevented structures from spawning
* Fixed archers not targeting non-player entities
* Fixed crashing during raids due to archers changing goals
* Fixed pillage sieges happening every night
<hr/>

### v0.0.1
#### Feature
* Added the Clay Golem, Archer, Skirmisher, and Legioner, with spawn eggs
* Pillager Camps now spawn in several overworld biomes
* Pillage Sieges happen on random nights, similar to zombie sieges
* Added the Ravager Horn, which gives the player bad omen when blown
* Clay golems spawn in villages instead of iron golems
