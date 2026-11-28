package com.cheburek;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Persistent configuration for the Cheburek Visuals menu. */
public final class VisualsSettings {
    private static final Path FILE = Path.of("config", "cheburek-visuals.properties");
    private static final Properties DATA = new Properties();

    public static boolean playerEsp = true;
    public static boolean mobEsp;
    public static boolean nametags = true;
    public static boolean healthBar = true;
    public static boolean itemEsp;
    public static boolean chams;
    public static boolean tracers;
    public static boolean outline = true;
    public static boolean fill;
    public static boolean glowing;
    public static boolean armor;
    public static boolean durability;
    public static boolean skybox;
    public static boolean crosshair = true;
    public static boolean direction;
    public static boolean potionEffects = true;
    public static boolean cooldowns;

    /** Accent color in RGB. Default is Cheburek purple. */
    public static int accent = 0xB45CFF;

    private VisualsSettings() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        try (InputStream in = Files.newInputStream(FILE)) {
            DATA.load(in);
            playerEsp = get("playerEsp", playerEsp);
            mobEsp = get("mobEsp", mobEsp);
            nametags = get("nametags", nametags);
            healthBar = get("healthBar", healthBar);
            itemEsp = get("itemEsp", itemEsp);
            chams = get("chams", chams);
            tracers = get("tracers", tracers);
            outline = get("outline", outline);
            fill = get("fill", fill);
            glowing = get("glowing", glowing);
            armor = get("armor", armor);
            durability = get("durability", durability);
            skybox = get("skybox", skybox);
            crosshair = get("crosshair", crosshair);
            direction = get("direction", direction);
            potionEffects = get("potionEffects", potionEffects);
            cooldowns = get("cooldowns", cooldowns);
            accent = Integer.parseInt(DATA.getProperty("accent", Integer.toHexString(accent)), 16) & 0xFFFFFF;
        } catch (Exception ignored) {
            // Keep safe defaults if the config is damaged.
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Properties p = new Properties();
            p.setProperty("playerEsp", Boolean.toString(playerEsp));
            p.setProperty("mobEsp", Boolean.toString(mobEsp));
            p.setProperty("nametags", Boolean.toString(nametags));
            p.setProperty("healthBar", Boolean.toString(healthBar));
            p.setProperty("itemEsp", Boolean.toString(itemEsp));
            p.setProperty("chams", Boolean.toString(chams));
            p.setProperty("tracers", Boolean.toString(tracers));
            p.setProperty("outline", Boolean.toString(outline));
            p.setProperty("fill", Boolean.toString(fill));
            p.setProperty("glowing", Boolean.toString(glowing));
            p.setProperty("armor", Boolean.toString(armor));
            p.setProperty("durability", Boolean.toString(durability));
            p.setProperty("skybox", Boolean.toString(skybox));
            p.setProperty("crosshair", Boolean.toString(crosshair));
            p.setProperty("direction", Boolean.toString(direction));
            p.setProperty("potionEffects", Boolean.toString(potionEffects));
            p.setProperty("cooldowns", Boolean.toString(cooldowns));
            p.setProperty("accent", String.format("%06X", accent));
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "Cheburek Visuals settings");
            }
        } catch (IOException ignored) {
            // The menu remains usable even if saving is unavailable.
        }
    }

    private static boolean get(String key, boolean fallback) {
        return Boolean.parseBoolean(DATA.getProperty(key, Boolean.toString(fallback)));
    }
}
