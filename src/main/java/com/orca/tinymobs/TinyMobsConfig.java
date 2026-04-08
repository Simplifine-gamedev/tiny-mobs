package com.orca.tinymobs;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public class TinyMobsConfig {
    private static final Path CONFIG_PATH = Paths.get("config", "tiny-mobs.properties");

    public static float scaleFactor = 0.25f;
    public static float babyScaleMultiplier = 0.5f; // Babies are half of the already tiny size
    public static int spawnMultiplier = 4;
    public static float creeperExplosionScale = 0.25f;

    public static void load() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());

            if (Files.exists(CONFIG_PATH)) {
                Properties props = new Properties();
                try (InputStream is = Files.newInputStream(CONFIG_PATH)) {
                    props.load(is);
                }
                scaleFactor = Float.parseFloat(props.getProperty("scaleFactor", "0.25"));
                babyScaleMultiplier = Float.parseFloat(props.getProperty("babyScaleMultiplier", "0.5"));
                spawnMultiplier = Integer.parseInt(props.getProperty("spawnMultiplier", "4"));
                creeperExplosionScale = Float.parseFloat(props.getProperty("creeperExplosionScale", "0.25"));
            } else {
                save();
            }
        } catch (Exception e) {
            TinyMobs.LOGGER.error("Failed to load config", e);
        }
    }

    public static void save() {
        try {
            Properties props = new Properties();
            props.setProperty("scaleFactor", String.valueOf(scaleFactor));
            props.setProperty("babyScaleMultiplier", String.valueOf(babyScaleMultiplier));
            props.setProperty("spawnMultiplier", String.valueOf(spawnMultiplier));
            props.setProperty("creeperExplosionScale", String.valueOf(creeperExplosionScale));

            try (OutputStream os = Files.newOutputStream(CONFIG_PATH)) {
                props.store(os, "Tiny Mobs Configuration\n" +
                        "scaleFactor: Size multiplier for mobs (0.25 = quarter size)\n" +
                        "babyScaleMultiplier: Additional multiplier for baby mobs\n" +
                        "spawnMultiplier: How many extra mobs to spawn\n" +
                        "creeperExplosionScale: Explosion radius multiplier for tiny creepers");
            }
        } catch (Exception e) {
            TinyMobs.LOGGER.error("Failed to save config", e);
        }
    }
}
