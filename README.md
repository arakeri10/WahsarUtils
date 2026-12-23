# WahsarUtils

A Minecraft Forge mod that adds the custom content of the WahsarCraft server: ores, ingots, weapons, armor, flowers, mushrooms and healing potions.

The weapons and armor add no damage or protection of their own. Those stats can be set on the server with [WahsarStats](https://github.com/arakeri10/WahsarStats).

## Versions

| Branch | Minecraft |
|---|---|
| `master` | 1.16.5 (Forge 36) |
| `1.18.2` | 1.18.2, a rewrite of the mod |

## Build

The 1.16.5 version uses Java 8.

```bash
git clone https://github.com/arakeri10/WahsarUtils.git
cd WahsarUtils
sh gradlew build
```

The mod ends up in `build/libs/`. It has to be installed on both the server and the players' game.

## License

The code is under the [MIT license](LICENSE). The license does not cover the textures and models, which may belong to their own authors.
