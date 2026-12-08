# NeoForge 26.1.2 port in progress

The gameplay reference is Ellpeck/ActuallyAdditions 1.3.26, upstream commit cd9d9c63254f471f966ee51b078afdf47af5f852. The upstream MIT license and credits are retained. The target is Minecraft 26.1.2 with NeoForge 26.1.2.130 and Java 25.

The development branch updates the Gradle toolchain, common renamed game types, and the machine recipe serialization API. The bundled laser, crushing and empowering recipe ingredients have been migrated to the target data format. The branch does not build yet. Run `./gradlew compileJava` to reproduce. Compatibility dependencies inherited from 1.21.1 still need updating.

Remaining areas include block and item registration, block entity save and load, energy and inventory capabilities, networking, rendering, data generation, and optional integrations. Before installing in ATM11, validate a dedicated server and a client with an isolated world, then exercise a powered Crusher, Atomic Reconstructor and Empowerer. Check the pack's Ex Deorum sand recipes for Black Quartz and reopen the world to verify machine contents and energy persist.
