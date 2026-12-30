# Changelog

All notable changes to More RPG Classes - Skill Tree are documented in this file.
The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [1.4.0+1.21.1]

### Changed
- Icy Rebirth (Tundra Hunter) can now stack Frosted up to level X, so it still leads to Frozen Solid with the new frost rule of More RPG Library
- Jolly Time now spawns a spinning beer mug floating above its zone, with foamy particles
- Melodic Protection now shows orbiting shields around you, one per stack
- Twister and Tidal Wave nodes now use the main spells of Elemental Wizards, which needs version 3.2.5 or newer if it is installed
- Endless Tide is now Bigger Waves: it makes Tidal Wave and its hitbox 75% larger instead of reducing the cooldown on hit
- Persistent Venom is now Twin Casks: Venom Cask throws two casks at once, but deals 30% less damage. Needs Archers Expansion 2.2.4 or newer if it is installed
- Sticky Toxic Slime now slows enemies by 15% each time the cloud hits them, up to 60%, instead of scaling with ranged damage
- Adopt Skill Tree 1.7.0
- Nodes that relied on luck are now reliable, following the rebalance of Skill Tree 1.7.0:
  - All roll passives now always trigger and have a cooldown instead: Tailwind, Poison Bomb, Seismic Entry, Terrain Mastery, Calm Mind and Reposition 10 sec, Strongwind, Jolly Time and Smoke Bomb 12 sec, Difficult Terrain and Dancing Feet 8 sec, Winter's Cloak 15 sec, Soothing Mist 20 sec
  - Impetus always triggers and stacks up to 3 times (was 5% chance, no stacks)
  - Eye of the Storm, Earthen Blessing, Force Release, Protector of the Tower and Charismatic Performance always trigger
  - Instant Reload: every Dual Shot hit reduces its remaining cooldown by 1 sec (was 15% chance to reset it)
  - Radiant Encore: Encore always makes your next spell instant, within 5 sec, 20 sec cooldown (was 25% chance)
  - Refreshing Replay: Encore always heals (was 50% chance)
  - Slow Fall always triggers (was 30% chance)
  - Persistent Bubbles always triggers and slows every enemy in the beam (was 15% chance, one enemy per second)
  - Icy Rebirth always triggers on kill, 5 sec cooldown (was 35% chance)
  - Aftershock builds up with every hit you take and quakes at 3 stacks for 0.75 instead of 0.5 damage, 8 sec cooldown (was 25% chance)
- Higher chances: Withdraw 20% (was 5%), Cleave 25% (was 15%), Irresistible Dance 15% (was 8%)
- Shorter cooldowns: Wind Flurry and Heartseeker 10 sec (was 20), Rapid Fire 15 sec (was 20), Blood Fists 2 sec (was 5)
- Rapier Specialisation now gives 4% critical strike chance instead of 5% attack damage. Without Critical Strike installed it gives 4% attack damage
- Protector of the Tower now gives 0.1 knockback resistance per stack (was 0.2). Existing `effects_v1.json` configs keep the old value

### Fixed

- Radiant Encore now works, its effect was removed by the Encore cast itself
- Fixed a crash when Camouflaged or Shadow's Refuge was cleared together with all other effects, for example by drinking milk
- Fixed wrong or incomplete descriptions of Dancing Feet, Sury's Grace, Slow Fall, Refreshing Replay and Icy Rebirth
- Guillotine Ecstasy and Norse Warmonger now work, killing a target with Northerners Guillotine never triggered them
- Phantom Execution (Puncture), Glorious Victor (Decapitate) and Uppercut (Belial Smashing) now work, they never triggered either
- Slow Fall now works on enemies, before it never did anything to them
- Obstacle Dripstones and Sharp Dripstones now work, they never reached the stones of Terra Circle (with Elemental Wizards 3.2.5)
- Heartseeker now deals more damage to targets below 50% and 25% health (with More RPG Library 2.9.0)
- Fixed Reckless Rage leaving the player at exactly 0 health when its cost matched the remaining health
- Sound effects are now mono and 48 kHz, so they come from the right direction and get quieter with distance like vanilla sounds

## [1.3.1+1.21.1]

### Changed

- Reworked the Dual Shot nodes, so they actually work: Improved Dual Shot is now +8% arrow damage instead of crit chance, Instant Reload gives each arrow a 15% chance to reset Dual Shot's cooldown, and Heavy Arrow Tips pushes targets away on hit
- Renamed the Berserker spell and passive ids so spell_1 is the brute group and spell_2 is the fanatic group, like for the other classes (e.g. berserker_tier_2_spell_1_root is now Apprehend, Wild Rage is spell_2). 
- Datapacks that reference the old berserker spell ids need updating.

### Fixed

- Fixed the "lasts N sec longer" nodes not doing anything for Tornado, Healing Rain, Alter Ego and Terra Circle, they now extend how long those stay out
- Fixed Rapid Currents adding hidden launch speed and delay to Waterballs
- Fixed Modifiers & Passives that check for specific status effects (Thx LeDok)

## [1.3.0+1.21.1]

### Changed

- Adopt Spell Engine 1.10.9 & More RPG Library 2.8.0
- **BREAKING for modpack/datapack developers:** More RPG Library's namespace was renamed `more_rpg_classes` -> `mrpg_lib` (and its advancement root moved to `mrpg_lib:root`). If you have any data files, loot tables, tags or advancements that reference the old `more_rpg_classes:`/`more_rpg_content:` ids from this mod or MRPGL, update them to `mrpg_lib:`
- Updated internal advancement parents, mod dependency declarations (fabric.mod.json, neoforge.mods.toml)

### Fixed

- Fixed Skill Tree layout: some spell modifiers & passives were placed on the wrong side of their class branch (Deadeye Fast Shot / Bouncing Arrow, Earth Shattering Stone / Terra Circle, all Berserker passives, all Water Wizard spell modifiers & passives) and now match their spell book's spell group

## [1.2.0+1.21.1]

### Added

- Added a new layout for Weapon Skills & the Spell Skill Tree (Thanks LeDok!)
- Added Nodes for all the new Spell Expansion Spells
- Added Weapon Skill Modifiers for RPG Series Plus / More RPG Classes Weapons

### Changed

- ** New Content Update **
- The Bard and Witcher Class now also received their own Skill Tree Branches!
- **DISCLAIMER:** This is still a Beta Version for public testing and balancing feedback.
- Some new Passives & Modifiers might have missing Sound Effects, Particle Effects and Models.
- **Technical Changes and Reworks**
- Adopt Spell Engine 1.10.* & Skill Tree (RPG-Series) Version 1.6.*
- The Witcher Passive and Modifiers Files are located in the Witcher mod itself, if you want to tweak those
- "Second Wave" Water passive: casting a Water spell now launches a ground-hugging wave projectile that pierces every target, damaging and knocking them back
- Cleave (Berserker): now a 30% chance on melee hits to deal flat bonus damage, instead of a 20% chance to stack Grievous Wounds
- Bloodfrenzy (Berserker): melee hits against Bleeding targets now grant Bloodflow (attack damage buff), instead of a chance to inflict Bleeding and self-heal
- Whirling Storm / "Strongwind" (Air): rolling now guarantees a real twister entity that spawns immediately at your position and chases and damages enemies, instead of a one-shot wind burst
- Deadly Precision (Berserker): Bloody Strike now deals additional damage as a percentage of the target's max health, instead of a flat damage increase
- Savage Outrage (Berserker): reworked into a modifier that gives Outrage +30% critical strike damage, instead of a passive that dealt AoE damage on cast
- Norse Blood Ritual (Berserker): nearby Bleeding targets now receive Grievous Wounds, instead of flat AoE damage
- Frost Stalker (Tundra Hunter): hitting a Frosted target with Frozen Shot now grants you a movement speed buff (Hunting Fever), instead of extending Frosted's duration
- Scald / "Hydro Boost" (Water): Hydro Beam now sets enemies ablaze and applies Scald (a custom debuff reducing spell power, attack damage & ranged weapon damage by 10% per stack, up to 3 stacks), instead of granting allies movement speed
- Apocalyptic Tornado / "Negative Pressure" (Air): Tornado now grows in size and deals damage in a wider area, instead of a critical damage bonus
- Powerful Asalraalaikum (Forcemaster): now grants +15% critical strike chance, instead of a flat damage increase
- Sharp Dripstones (Earth): now grants Terra Circle +10% critical strike chance, instead of a flat damage increase
- Magnitude 10 (Earth): now increases Earthquake's duration, instead of its range
- Arcane Regeneration (Forcemaster): killing a target with Asalraalaikum now heals you, instead of reducing its cooldown
- Recurring Burst / "Powerful Burst" (Knuckle weapon skill): reworked into a passive that fires a second Burstcrack shortly after, instead of a flat critical chance modifier
- Wounding Shot (Deadeye): Disabling Shot now has a 35% chance to stun the target, instead of inflicting Grievous Wounds on debuffed targets
- Bleeding nodes (Barbed Arrows, Blood Fists, Bloodfrenzy, Slicing Maelstorm, ...) now apply Spell Engine's own Bleed effect instead of the More RPG Classes one
- Sharpened Point (Earth): Impale now also inflicts a weak, stacking Bleed (up to 3 stacks), instead of reducing its cooldown by 3 seconds
- Cleansing Storm (Water): Healing Rain impacts now have a 50% chance to remove a harmful effect from the target, instead of reducing its cooldown by 8 seconds
- Endless Tide (Water): each Tidal Wave impact now reduces its own cooldown by 1 second, instead of increasing its travel duration by 6 seconds

### Removed

- Remove Forgified Fabric API (FFAPI) as a dependency

## [1.1.2+1.21.1]

### Fixed

- Fixed a crash due to a wrong model_id path in the tundra_hunter_spec_a_passive_1 spell

## [1.1.1+1.21.1]

### Changed

-  Github Issue: #5 Console log Spam with Blind with Rage: Fixed the Log Spam of the Blind with Rage Effect, because of a wrong particle id

## [1.1.0+1.21.1]

### Changed

- Update for the new Spell Engine 1.9 API Changes

## [1.0.8+1.21.1]

### Added

- Add Logger with Instructions for NeoForge Servers where the Skill Tree Changes don't show up
- Add Tenacity Attribute to Ragnarok, Sury's Tenacity & Terrain Mastery

### Fixed

- Fix MRPGC Skill Node Descriptions not being shown
- Fix Force Release Translation

## [1.0.7+1.21.1]

### Changed

- Bump tweaks config version because of several issues
- Attempt to fix Skill Tree Change snot loading on Neoforge Server

## [1.0.6+1.21.1]

### Changed

- Update for new MRPG-Lib Version

## [1.0.5+1.21.1]

### Changed

- increase range of spinning slash and slightly increase its damaging duration
- Slightly Nerf Splish Splash Modifier for the Water Whip Spell
- Better scaling for Poison Skill Nodes from the Deadeye Class

### Fixed

- Fix War Archer Spec A Passive
- Fix Resourcepack not loading for Neoforge

## [1.0.4+1.21.1]

### Added

- add some missing status effects icons
- add some arrow indicators for buffs & debuffs for status effect icons that look like the spells icons

### Changed

- Move to Architectury Enviroment for Multiloader
- NeoForge Beta!
- improve some status effect icons

## [1.0.3+1.21.1]

### Changed

- Increase High Water pressure cooldown duration, nerf stun duration & trigger chance

### Fixed

- Fix Earthen Blessing not stacking
- Fix Norse Blood Ritual not working

## [1.0.2+1.21.1]

### Added

- Add Cooldown to soothing mist

### Changed

- Change confusing named Disable-Config
- Nerf Combustive Shot (War-Archer Spell Modifier 4)

### Fixed

- Fix wrong War Archer Node Connection

## [1.0.1+1.21.1]

### Changed

- The Skill Tree now still loads, if you do not have all the required classes installed

## [1.0.0+1.21.1]

### Changed

- Initial Release
