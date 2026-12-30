# Biome Tinted Flowers for Fabric 1.21.1

Unofficial port of [Biome Tinted Flowers](https://modrinth.com/mod/biome-tinted-flowers) by Hecco. [Original source](https://github.com/Hecco56/Biome-Tinted-Flowers/tree/01443313ac21cce89af33724882be6210ddf59d3). MIT license.

Install Fabric API and this mod on the client with Fabric Loader 0.16.0 or newer and Java 21. No server installation is needed.

Stems and leaves use local foliage colors. This version adds separate torchflower layers and extends tinting to 13 potted flowers by combining the vanilla pot with a scaled flower model. Packs that replace the same blockstates, models or textures may override the effect.

## Build and test

Use Java 21 and Gradle 8.14.3. Run gradle -b check.gradle clean runClient to test all 30 block color providers before the game window opens. Run gradle clean build separately to make the release. Run python verify_assets.py with the local 1.21.1 client jar path as its argument to check the release resources. Tests cover simulated biome colors and static assets. In-game rendering and shader compatibility are unverified.

This unofficial port was developed with AI assistance.
