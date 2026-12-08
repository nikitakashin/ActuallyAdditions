# Actually Additions for NeoForge 26.1.2

This branch ports Ellpeck/ActuallyAdditions 1.3.26 (upstream commit `cd9d9c63254f471f966ee51b078afdf47af5f852`) to Minecraft 26.1.2, NeoForge 26.1.2.130 and Java 25. The upstream MIT license and credits are retained.

## Verified in an isolated dedicated server

The test server loaded the recipe classes, recipe reload listener and battery classes from this branch alongside Ex Deorum 4.0 and Mekanism Version Locked 2.11. The fixture supplied stand-ins for other unfinished item, block and fluid registrations. It used the pack's eight Black Quartz recipes in a separate data pack.

- The server loaded 515 recipe IDs from the mod's resources with tiny coal enabled and Mekanism present. Each recipe was encoded and decoded with NeoForge's network codec.
- All four battery upgrades and 16 drill recoloring recipes matched and assembled after a network round trip. Outputs kept the donor's custom name and 54,321 FE and used the resulting item's model. The shapeless checks put the dye first.
- A single battery accepted 1,000 FE per insertion. An uncommitted insertion rolled back. The enabled battery moved 1,000 FE to a second battery in a test player's inventory. The selected main-hand battery and the disabled battery retained their charge.
- The Crusher recipe yielded two Black Quartz from one ore and the gravel recipe kept its 50% second output. The Atomic Reconstructor recipe for an Enori Crystal matched an iron ingot at 80 FE. The Empowerer recipe accepted its four ingredients in a different order. The canola press output matched the fermenting recipe, and the refined oil matched the generator fuel recipe.
- A data pack reload changed the Enori conversion threshold from 80 to 91 FE in the mod's live recipe list and retained exactly 49 Crusher entries.
- Ex Deorum's own drop lookup found Black Quartz once per mesh for iron, golden, diamond and netherite meshes with both sand and compressed sand.

## Remaining work

The full mod still fails `./gradlew compileJava`. Block and item registration, machine persistence, block energy and inventory capabilities, screens, rendering, data generation and optional integrations still need migration. The server checks exercised recipe logic and battery items. Placed machines, the full client and existing worlds still need testing with the complete jar.

Before installing in ATM11, start the full mod in an isolated client and dedicated server. Power a placed Crusher, Atomic Reconstructor and Empowerer, craft a battery upgrade, sieve both forms of sand and reopen the world to verify machine contents, energy and progress survive.
