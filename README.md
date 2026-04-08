# Tiny Mobs

A Minecraft Fabric mod that shrinks all mobs to quarter size (0.25 scale) but spawns them at 4x the quantity. Creates swarms of mini mobs with all the chaos you'd expect!

## Features

- All mobs spawn at 25% of their normal size
- 4x spawn quantity for swarms of tiny creatures
- Tiny creepers have proportionally smaller explosion radius
- Baby animals are even tinier (12.5% scale by default)
- Ender Dragon and Wither remain normal sized for terrifying contrast
- Drops remain the same per mob - loot bonanza from swarms!
- Fully configurable via config file

## Configuration

After first run, a config file is created at `config/tiny-mobs.properties`:

```properties
scaleFactor=0.25           # Size multiplier for mobs (0.25 = quarter size)
babyScaleMultiplier=0.5    # Additional multiplier for baby mobs
spawnMultiplier=4          # How many mobs spawn per natural spawn
creeperExplosionScale=0.25 # Explosion radius multiplier for tiny creepers
```

## Requirements

- Minecraft 1.21.1
- Fabric Loader 0.16+
- Fabric API

## Installation

1. Install Fabric for Minecraft 1.21.1
2. Download the JAR from `build/libs/`
3. Place it in your `.minecraft/mods/` folder
4. Make sure you have Fabric API installed

## Building

```bash
gradle build
```

The built JAR will be in `build/libs/`.
