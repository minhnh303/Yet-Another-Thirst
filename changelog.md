# Changelog

## [1.6.1] - 2026-12-15

### Fixed
- **Chest Loot Modifier Recursion**: Rolled injected chest loot subtables (`simple_dungeon`, `shipwreck_supply`, `abandoned_mineshaft`, `bastion_other`, `nether_bridge`) via `LootTable.getRandomItemsRaw` with `LootTable.createStackSplitter` on Forge and NeoForge, preventing `StackOverflowError` crashes and double loot modification when opening chests alongside other Global Loot Modifiers.

---

## [1.6.0] - 2026-11-19

### Added
- **In-game Config Screen**: Edit every setting without touching TOML/JSON, from Forge/NeoForge's mod list (Config button) or Mod Menu on Fabric.
  - Sidebar pages with item icons, search across all pages, per-setting tooltips (description, default, range) and reset buttons.
  - Toggle switches, sliders with units (ticks/seconds, hearts, %, ×, mB, purity names), validated number fields and steppers.
  - List editor for drinks, foods, blacklist, effect rules and EnvironmentZ tiers: item/effect icons, Tab-completion from registries, live validation.
  - Live thirst-bar preview for HUD offsets; unsaved-change badges, Apply/Cancel, and a prompt before leaving with unsaved edits.
  - Server-side settings are read-only while connected to a remote server; singleplayer changes apply immediately.
- **Default Item Hydration Support**: Added built-in default thirst and quenched values across Forge, NeoForge, and Fabric for 7 mods:
  - **Vanilla Delight** (`vanilladelight`): juices, teas, milkshakes, fruit slices, salads, stews, custards, puddings, and pie/cake slices.
  - **Fruits Delight** (`fruitsdelight`): juices, teas, wines, fruits, popsicles, shaved ice, salads, stews, jellos, jellies, and baked goods.
  - **Delightful** (`delightful`): teas, lavender/azalea drinks, prickly pear juice, milkshakes, jam jars/jelly bottles, popsicles, ice creams, soups, stews, gummies, and pie slices.
  - **[Let's Do] Beachparty** (`beachparty`): open coconut, cocktails, milkshakes, popsicles, ice creams, sundaes, and mussel meats (supporting both v1.1.x and v2.0.x).
  - **[Let's Do] HerbalBrews** (`herbalbrews`): green/black/hibiscus/lavender/yerba mate/rooibos/oolong teas, coffee, milk coffee, and flasks.
  - **Hearth & Harvest** (`hearthandharvest`): goat/chocolate milk, syrup, fruit juices, beer, root beer, hard cider, mead, moonshine, fruit wines, berries, grapes, jams, pickled vegetables, stews/soups, and pastries.
  - **Crock Pot** (`crockpot`): milk bottle, syrup, avaj, hot cocoa, veg stinger, teas, gazpacho, soups, stews, popsicles, ice cream, fruit medley, and cooked dishes (including `crockpot:stew` for Fabric's *A Cute Little Crock Pot*).
- **Fabric Purification Recipes**: Added NBT-aware smelting and campfire recipes for water buckets, bottles, and terracotta water bowls at each supported purity level.

### Fixed
- **FoodData Mixin Priority**: Set priority to 1100 on `MixinFoodData` to prevent mixin injection conflicts with other mods targeting `FoodData`.
- **Create Hose Pulley Purity**: Corrected incoming water purity when Create transfers fluid through a Hose Pulley.
- **Fabric Loot Modifiers**: Prevented Porting Lib-based mods from crashing during Fabric world creation by limiting global loot modifiers to Forge and NeoForge.
- **Bucket Water Pickup**: Empty buckets now remove source water through vanilla pickup handling, preserve its purity, and correctly trigger bucket criteria and usage statistics on every loader.
- **Early Item Access**: Initialized shared bowl item references with `AIR` defaults to prevent null access before loader registration completes.

---

## [1.5.2] - 2026-08-03

### Fixed
- **Player Death Thirst Persistence**: Fixed an issue where disabling thirst mechanics using `/thirst enable false` would reset and re-enable thirst upon player death. Preserved player disabled status across respawns.

---

## [1.5.1] - 2026-07-27

### Added
- **EnvironmentZ Compatibility**: Dynamic integration with EnvironmentZ for temperature-based dehydration modifiers and HUD integration:
  - Dehydration rate modifiers based on player body temperature (`playerTemperature`) with configurable temperature tiers (`environmentzTemperatureTiers`).
  - Configuration option `environmentzReplacesEnvironmentModifiers` allowing EnvironmentZ body temperature to override standard environmental dehydration factors (biomes, altitude, heat sources).
  - Customizable temperature text overlay rendered next to the thirst bar and aligned with EnvironmentZ's thermometer HUD icon, with options for display type (`PLAYER` body temperature or `THERMOMETER` ambient temperature), temperature unit (e.g. `°C`), position offsets, and text color (`environmentzShowTemperatureText`, `environmentzTemperatureTextType`, `environmentzTemperatureTextUnit`, `environmentzTemperatureTextXOffset`, `environmentzTemperatureTextYOffset`, `environmentzTemperatureTextColor`).
  - Expanded `/thirst query` command output to display EnvironmentZ body temperature, thermometer reading, and active dehydration modifier.

### Fixed
- **Damage Type Knockback**: Added custom damage type tag `minecraft:tags/damage_type/no_knockback.json` to prevent unwanted knockback when taking dehydration damage.
- **Config Auto-Healing (Fabric)**: Added `addMissingKeys` utility for Fabric JSON configurations to automatically inject newly introduced config options into existing user config files without overwriting saved settings.

---

## [1.5.0] - 2026-07-09

### Forge

#### Added
- **Water Boiler**: A new water purification machine that heats and processes dirty water into safe, purified water.
  - Features dynamic in-world fluid level rendering.
  - Custom GUI screen with energy, temperature, and fluid level indicators, styled with Immersive Engineering-inspired orange titles.
  - Integrates with Immersive Engineering's external heaters (automatically active if Immersive Engineering is installed).
- Advancement system with 11 advancements guiding players through the full thirst progression:
  - **Stay Hydrated** — craft a Clay Bowl to begin managing your thirst (root).
  - **Desperate Measures** — drink water directly from a source block using your bare hands.
  - **Singin' in the Rain** — drink rain by looking straight up during a storm.
  - **Risk Taker** — drink dirty water and suffer the consequences.
  - **Pure Mechanics** — craft a Filter Frame to start purifying your water supply (requires Create).
  - **Wear and Tear** — have a filter core wear out completely and become clogged.
  - **Reduce, Reuse, Recycle** — wash a clogged Fabric Filter Core in a cauldron.
  - **Boiling Point** — craft a Water Boiler to heat and purify water.
  - **Liquid Gold** — consume a drink with Purified quality.
  - **Brink of Death** — survive dehydration damage while at 0 thirst.
  - **Crimson Thirst** — suspend thirst mechanics by becoming a Vampire (Vampirism / Supernatural).
- Expanded built-in default hydration values for popular mods, registered out of the box without any configuration required:
  - **Farmer's Respite**: teas (green, yellow, black, rose hip, dandelion, gambler's), coffee, melon juice, apple cider.
  - **Create**: Builder's Tea.
  - **Farmer's Delight**: apple cider, melon juice, milk bottle, fruit salad, soups, stews, and baked goods.
  - **Brewin' & Chewin'**: beers, spirits, cocktails, and specialty brews.
  - **Collector's Reap**: limeades, popsicles, and teas.
  - **Farm & Charm**: herbal teas, soups, and fruit dishes.
  - **Tough As Nails**: all canteens (dirty, normal, purified across all tiers), juices, and ice cream.
  - **Supernatural**: Blood Bottle.
  - **Cold Sweat**: Filled Waterskin.
  - **Brewery**: beers and whiskeys.
  - **Bakery**: cakes, pies, cupcakes, and pastries.
- New configuration options for fine-tuning water purification machines:
  - Filter Frame (requires Create): base throughput speed, per-tier durability and maximum purity caps, and contamination-based decay multipliers.
  - Water Boiler: internal tank capacity.
- Localization Updates: Standardized and updated "Front of the machine" and other block state messages across all supported languages (English, French, Russian, Japanese, Simplified Chinese, Traditional Chinese, Korean, Polish, and Vietnamese).

#### Changed
- Cauldron water purity mixing now uses the worst-case (minimum) purity of the two sources instead of a weighted average blend. Adding lower-quality water to a cauldron that already contains cleaner water will now always pull the result down to the dirtier level.

#### Fixed
- Hand drinking now correctly cancels the vanilla item use action on the client side, preventing unwanted double-interactions when drinking from water source blocks.

---

### NeoForge

#### Added
- **Water Boiler**: A new water purification machine that heats and processes dirty water into safe, purified water.
  - Features dynamic in-world fluid level rendering.
  - Custom GUI screen with energy, temperature, and fluid level indicators, styled with Immersive Engineering-inspired orange titles.
  - Integrates with Immersive Engineering's external heaters (automatically active if Immersive Engineering is installed).
- Advancement system with 11 advancements guiding players through the full thirst progression:
  - **Stay Hydrated** — craft a Clay Bowl to begin managing your thirst (root).
  - **Desperate Measures** — drink water directly from a source block using your bare hands.
  - **Singin' in the Rain** — drink rain by looking straight up during a storm.
  - **Risk Taker** — drink dirty water and suffer the consequences.
  - **Pure Mechanics** — craft a Filter Frame to start purifying your water supply (requires Create).
  - **Wear and Tear** — have a filter core wear out completely and become clogged.
  - **Reduce, Reuse, Recycle** — wash a clogged Fabric Filter Core in a cauldron.
  - **Boiling Point** — craft a Water Boiler to heat and purify water.
  - **Liquid Gold** — consume a drink with Purified quality.
  - **Brink of Death** — survive dehydration damage while at 0 thirst.
  - **Crimson Thirst** — suspend thirst mechanics by becoming a Vampire (Vampirism / Supernatural).
- Expanded built-in default hydration values for popular mods, registered out of the box without any configuration required:
  - **Farmer's Respite**: teas (green, yellow, black, rose hip, dandelion, gambler's), coffee, melon juice, apple cider.
  - **Create**: Builder's Tea.
  - **Farmer's Delight**: apple cider, melon juice, milk bottle, fruit salad, soups, stews, and baked goods.
  - **Brewin' & Chewin'**: beers, spirits, cocktails, and specialty brews.
  - **Collector's Reap**: limeades, popsicles, and teas.
  - **Farm & Charm**: herbal teas, soups, and fruit dishes.
  - **Tough As Nails**: all canteens (dirty, normal, purified across all tiers), juices, and ice cream.
  - **Supernatural**: Blood Bottle.
  - **Cold Sweat**: Filled Waterskin.
  - **Brewery**: beers and whiskeys.
  - **Bakery**: cakes, pies, cupcakes, and pastries.
- New configuration options for fine-tuning water purification machines:
  - Filter Frame (requires Create): base throughput speed, per-tier durability and maximum purity caps, and contamination-based decay multipliers.
  - Water Boiler: internal tank capacity.
- Localization Updates: Standardized and updated "Front of the machine" and other block state messages across all supported languages (English, French, Russian, Japanese, Simplified Chinese, Traditional Chinese, Korean, Polish, and Vietnamese).

#### Changed
- Cauldron water purity mixing now uses the worst-case (minimum) purity of the two sources instead of a weighted average blend. Adding lower-quality water to a cauldron that already contains cleaner water will now always pull the result down to the dirtier level.

#### Fixed
- Hand drinking now correctly cancels the vanilla item use action on the client side, preventing unwanted double-interactions when drinking from water source blocks.

---

### Fabric

#### Added
- **Fabric Loader Support**: Fabric loader is now supported. Note that integration features with 3rd-party mods may not function because those mods do not have a version for Fabric.

---

## [1.4.4] - 2026-06-11

### Added
- Modular Filter Frame block and block entity supporting customizable water filtration (requires Create).
- Three tiers of filter cores: Fabric (Tier 1), Sand (Tier 2), and Carbon (Tier 3), each with distinct durability, maximum purity capability, and wear mechanics.
- Filter core lifespan tracking via NBT tags, complete with dynamic item damage-bar rendering.
- Cauldron interaction to wash clogged Fabric filter cores back into clean cores.
- Create compatibility features:
  - Wrench support (`IWrenchable`) to toggle input/output flow directions on the Filter Frame.
  - Engineer's Goggles support (`IHaveGoggleInformation`) displaying Filter Frame tank capacities, fluid purity levels, and filter core durability.
  - Engineer's Goggles overlay showing stored water purity inside Create's Fluid Tanks.
  - Purity preservation when draining water from the world using Open-Ended Pipes and mechanical pumps.
  - Purity preservation when filling or emptying containers via Spouts or generic filling/emptying systems.
  - Splashing recipes to wash clogged Fabric and Sand filter cores back into clean cores.
- Immersive Engineering compatibility:
  - Drained water blocks harvested by IE fluid pumps preserve the position-based water purity level.
- Jade compatibility:
  - Prepend water purity level (e.g. "Purified", "Acceptable", "Slightly Dirty", "Dirty") to the fluid name tooltip for any water stored in fluid handlers.
- Custom crafting and recycling recipes:
  - Shaped recipes to craft Fabric, Sand, and Carbon filter cores.
  - Shaped recipe using copper casings and fluid tanks to craft the Filter Frame (if Create is loaded).
  - Shapeless water bucket recipe to wash clogged Fabric filters.
  - Smelting and campfire cooking recipes to recycle clogged Carbon filters back into clean cores.
- Detailed localization and translation keys for all supported languages, including a standardized "Clogged - Needs Cleaning" tooltip.
- Common configuration spec options to customize filter throughput speed, durability limits, max purity thresholds, and durability decay multipliers based on the input water's contamination.

### Changed
- Replaced the static Sand Filter block with the new dynamic, modular Filter Frame block.
- Registered Fabric, Sand, and Carbon filter core items, as well as their clogged variants.
- Registered the compatibility mixin configuration (`yet_another_thirst.compat.mixins.json`) in the jar manifest for both Forge and NeoForge.
- Added compile-only dependency on Create and Immersive Engineering to support optional integrations in loader configurations.
- Optimized the `filter_frame.png` block texture to clean up assets and reduce file size.

---

## [1.4.3] - 2026-06-09

### Added
- Unified developer API class (`YetAnotherThirstAPI`) with helpers for thirst state, exhaustion, enabled state, drink/food values, water purity, and purity effects.
- Default helper methods in `IPlatformHelper` for loader-neutral thirst state and sync integration.
- Hydration (`yet_another_thirst:hydration`) and Thirsty (`yet_another_thirst:thirsty`) mob effects.
  - Hydration restores thirst and quenched values over time.
  - Thirsty increases thirst exhaustion over time and is applied by dirty water nausea effects.
- Configurable effect rates for Hydration and Thirsty in Forge and NeoForge common configs.
- Loader-neutral `ModEffects` bindings for Forge and NeoForge effect registrations.
- Custom status effect icon textures for Hydration and Thirsty.
- Jade icon rendering for thirst values and Jade support for water containers displayed in item frames.
- Updated localization translations for all supported languages to support the new effects.

### Changed
- Replaced the old Quenchness effect model with Hydration and Thirsty.
- Updated thirst HUD, AppleSkin preview, and visual tooltip rendering for the new `thirst_icons.png` atlas layout.
- Restored text thirst tooltips when AppleSkin thirst tooltips are disabled.
- Reload drink and food config values after server start and tag updates.
- Kept built-in Terracotta Water Bowl and Wooden Water Bowl thirst values registered after config reloads.
- Updated default compatibility item IDs for Brewery, Bakery, and Cold Sweat.
- Kept 1.21 resource pack metadata at pack format `34` with supported formats `34` through `48`.
- Bumped mod version to `1.21-1.4.3`.
- Kept NeoForge metadata at `META-INF/neoforge.mods.toml` and expanded both loader metadata templates.
- Added loader-specific archive names to Gradle build output.

### Fixed
- Fixed Hunger effect thirst exhaustion so Hunger increases thirst depletion instead of reducing it.
- Fixed cauldron default purity initialization to update block state only on the server.
- Synced cloned player thirst data after clone events.

### Removed
- Removed legacy `QuenchnessEffect` registration and localization keys.
- Removed the stack-aware potion max-stack mixin override path, leaving the base water bottle stack-size hook.

---

## [1.4.2] - 2026-06-08

### Optimized
- **File Size Reduction:** Reduced compiled JAR file sizes down to ~150 KB (an ~80% reduction from the previous version's 742.89 KB) through dependency refactoring and asset optimization.

### Added
- **Multi-Loader Support:** Rebuilt from the ground up to support both **Forge** and **NeoForge** loaders using a shared architecture.
- **Wooden Water Bowl:** Added a new wooden bowl item for storing and drinking water.
- **Purification Recipes:** Implemented NBT-aware custom furnace smelting and campfire cooking recipes to boil and purify water.
- **Developer API:** Unified integration via `YetAnotherThirstAPI` and helper methods in `IPlatformHelper`.

### Compatibility & Integrations
*(Note: Except for Corail Tombstone, other compatible mods might not support Minecraft 1.21 on the Forge loader yet; integrations are fully functional on NeoForge).*

- **AppleSkin:** Display thirst values on tooltips and preview replenishment on the HUD.
- **Jade:** Show water source status and cauldron purity.
- **Tough As Nails:** Added option to automatically disable thirst when TAN is present.
- **Cold Sweat:** Thirst depletion scales dynamically with body temperature.
- **Supernatural / Vampirism:** Automatically suspends thirst depletion for vampire players.
- **Mob Effects:** Pauses depletion or regenerates thirst via active mob effects (supporting Corail Tombstone, Farmer's Delight, and Let's Do series).

---

## [1.4.1] - 2026-06-04

- **Compatibility:** Ported and updated the mod to fully support **Minecraft 1.21** and **1.21.1** (Forge).
- **Codebase:** Refactored internal systems to ensure stability on the new game versions.

### Fixed
- Refactored loot table modifier context to resolve recursive calls and added build artifacts to gitignore.

### Added
- Implemented mod-specific loot table conditions.
- Upgraded Gradle to `8.10.2`.
- Added Vietnamese localization support.
- Refactored dispenser behaviors and water purity handling.
