# ItemLocks Prime Extension

A lightweight client-side Fabric addon for [ItemLocks](https://modrinth.com/mod/itemlocks) (Minecraft **26.3**), made specifically for **Primeblocks.net** (and its **Purse** / **Handtasche** Shulker Boxes).

## Features

* Allows right-clicking locked Shulker Boxes with the **Purse** / **Handtasche** enchantment (detected via data-driven enchantments or lore) to open them directly from your inventory.
* Keeps all other ItemLocks protections active (left-click, shift-click, dropping with `Q`, hotbar swaps `1–9`, offhand swap `F`, and normal Shulker Boxes).
* Tracks whether the currently open container was opened via a Purse Shulker right-click:
  * **Player Inventory (`E`):** Right-clicking a locked Purse Shulker opens it.
  * **Opened Purse Shulker:** Right-clicking another locked Purse Shulker switches directly to it.
  * **Chests, barrels, placed Shulkers & custom server GUIs:** Right-clicking remains blocked by ItemLocks.

## Requirements

* Minecraft `26.3`
* Fabric Loader `>=0.19.5`
* Fabric API
* [ItemLocks](https://modrinth.com/mod/itemlocks) (`ktnilcks`)

## Building

```bash
./gradlew build
```

The compiled mod JAR will be placed in `build/libs/`.

## Installation

Place the built `itemlocks-prime-extension-<version>.jar` into your Minecraft `mods` folder alongside ItemLocks.

## License

MIT — see [LICENSE](LICENSE).
