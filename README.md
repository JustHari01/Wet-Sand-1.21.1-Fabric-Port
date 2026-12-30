# Wet Sand (UNOFFICIAL) for Fabric 1.21.1

Sand, red sand and suspicious sand absorb nearby water over random ticks. Remove the water to let them dry. Apply a slimeball to hold a state and use a shovel to remove the coating.

## Installation

Use Fabric Loader 0.16.14+, Java 21 and Fabric API on both sides. Build with Gradle 8.14.3 and JDK 21 using gradle build.

Back up worlds before installing or removing this alpha. It changes vanilla sand registrations, Overworld surface rules, sand disks and archaeology behavior. Other mods or datapacks changing the same content can conflict.

## Port details

Adapted by JustHari01 from [Wet Sand 0.1.4 for 1.20.1 by HearthianDev](https://github.com/HearthianDev/wet-sand/tree/c6ec03ddc6d5452d2263e0d3ae9fdc6c3b70c155). Distributed under [GPL v3](LICENSE) as specified by the source branch and its Fabric metadata. The original CurseForge listing uses a different license label.

The port updates 60 recipes and extends the existing brushable block entity type. Suspicious sand can now change moisture while retaining its archaeology loot table and seed. Ocean ruins use the base game templates and a processor for soaked suspicious sand. The new icon uses the soaked sand texture.

A dedicated flat server with accelerated random ticks passed wetting and drying checks on three sand types, preserved a test loot table and seed, and passed slimeball and shovel interactions. A normal world also generated soaked sand, confirmed from saved chunk data. The test bot logged a packet decoding warning. Client rendering, ocean ruin placement, brushing and compatibility with existing saves remain unverified.

AI tools assisted with porting, testing, icon preparation and documentation.
