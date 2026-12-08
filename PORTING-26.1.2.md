# Actually Additions for NeoForge 26.1.2

This branch ports Ellpeck/ActuallyAdditions 1.3.26 (upstream commit `cd9d9c63254f471f966ee51b078afdf47af5f852`) to Minecraft 26.1.2, NeoForge 26.1.2.130 and Java 25. The upstream MIT license and credits are retained.

## Build and install

Run `./gradlew build` with Java 25. The runtime artifact is `build/libs/actuallyadditions-1.3.26-port.1+mc26.1.2.jar`. The build includes the checked-in recipes, models and other generated resources. The legacy data generators now live in a separate source set and still need migration before `./gradlew -PincludeDatagen runData` can regenerate those resources.

## Checks against the packaged mod

The dedicated server loaded the built JAR with Ex Deorum, Mekanism Version Locked, Curios and Patchouli. It resolved 110 named items and 515 recipes, loaded the bat and dungeon loot additions, and ran placed machines. A redstone pulse converted an iron ingot to an Enori Crystal. Four powered Display Stands then supplied ingredients to the Empowerer. A second check processed 80 mB of canola into refined oil and crushed cobblestone into sand for 4,000 FE.

An isolated copy of ATM11 To the Sky 0.16.0-beta opened an existing world in the 26.1.2 client. The Crusher screen opened and displayed two Black Quartz after the machine processed one ore for 4,000 FE. The integrated server and the mod's recipe lookup both had 68 Crusher recipes, including the pack's clay recipe. The Ex Deorum drop tables contained Black Quartz in sand for iron, gold, diamond and netherite meshes in both sieve types. The four Farming for Blockheads market entries loaded with the pack's recipe corrections.

## Verified in an isolated dedicated server

The test server loaded the recipe classes, recipe reload listener and battery classes from this branch alongside Ex Deorum 4.0 and Mekanism Version Locked 2.11. The fixture supplied stand-ins for other unfinished item, block and fluid registrations. It used the pack's eight Black Quartz recipes in a separate data pack.

- The server loaded 515 recipe IDs from the mod's resources with tiny coal enabled and Mekanism present. Each recipe was encoded and decoded with NeoForge's network codec.
- All four battery upgrades and 16 drill recoloring recipes matched and assembled after a network round trip. Outputs kept the donor's custom name and 54,321 FE and used the resulting item's model. The shapeless checks put the dye first.
- A single battery accepted 1,000 FE per insertion. An uncommitted insertion rolled back. The enabled battery moved 1,000 FE to a second battery in a test player's inventory. The selected main-hand battery and the disabled battery retained their charge.
- The Crusher recipe yielded two Black Quartz from one ore and the gravel recipe kept its 50% second output. The Atomic Reconstructor recipe for an Enori Crystal matched an iron ingot at 80 FE. The Empowerer recipe accepted its four ingredients in a different order. The canola press output matched the fermenting recipe, and the refined oil matched the generator fuel recipe.
- A data pack reload changed the Enori conversion threshold from 80 to 91 FE in the mod's live recipe list and retained exactly 49 Crusher entries.
- Ex Deorum's own drop lookup found Black Quartz once per mesh for iron, golden, diamond and netherite meshes with both sand and compressed sand.

## Placed machines and save compatibility

The dedicated server fixtures used the actual ported machine, inventory, energy and recipe classes with minimal registry bootstraps. Other unfinished content was represented by stand-ins where required. The tests used Minecraft 26.1.2 and NeoForge 26.1.2.130.

- The Crusher and Crusher Double ran as placed blocks. A server shutdown at tick 23 and restart preserved both progress values, their input stacks and item components, 14,080 and 13,160 FE respectively, and auto-split mode. Both machines resumed. The single crusher produced two Black Quartz from its ore at 100 ticks. The double produced sand on both sides at 150 ticks. Both consumed 40 FE per active side per tick. An idle third crusher retained 15,000 FE supplied by automation before its first tick.
- The Crusher's automation capability accepted input, blocked insertion into output and extraction from input, and rolled back an uncommitted insertion. The server menu accepted the auto-split button only on the double crusher. Breaking the single crusher dropped its contents once and copied the remaining 11,000 FE to the block item. Placing that item restored the charge.
- The Atomic Reconstructor converted a placed iron block using a test recipe and two dropped diamonds using the bundled Diamatine Crystal recipe. The charge fell from 3,000 to 1,750 FE, including the 1,000 FE shot cost. The fixture invoked pulse activation directly and did not verify a redstone circuit, custom lenses or rendering.
- The Energizer finished charging a battery to 200,000 FE and the Enervator emptied a battery with 1,500 FE. Both moved their results into the output slot and accounted for the exact energy transferred. A four-item stack passed charge and discharge tests with the count conserved. Both server menus opened in the fixture. The client screens still need an in-game check.
- Common block entity save and sync methods now use Value IO. A legacy NBT test loaded an inventory containing 17 diamonds with a repair-cost component and 12,345 FE, then produced the same tag on save. The migration preserves the existing field names. Each machine's old-world behavior still needs testing with the complete mod.
