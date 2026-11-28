package com.cheburek;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Настройки: что показывать на экране. Сохраняются в config/cheburek.properties */
public final class Settings {
    public static boolean title = true;
    public static boolean fps = true;
    public static boolean coords = true;
    public static boolean direction = true;
    public static boolean time = true;
    public static boolean armor = true;
    public static Theme theme = Theme.TOXIC;
    public static boolean ping = true;
    public static boolean keys = true;
    public static boolean mouse = true;
    public static boolean effects = true;
    public static boolean cooldowns = true;
    public static boolean totems = true;
    public static boolean speed = true;
    public static boolean memory = true;
    public static boolean session = true;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("cheburek.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
        } catch (IOException e) {
            System.err.println("cheburek: не удалось прочитать настройки: " + e);
            return;
        }
        title = read(p, "title");
        fps = read(p, "fps");
        coords = read(p, "coords");
        direction = read(p, "direction");
        time = read(p, "time");
        armor = read(p, "armor");
        ping = read(p, "ping");
        keys = read(p, "keys");
        mouse = read(p, "mouse");
        effects = read(p, "effects");
        cooldowns = read(p, "cooldowns");
        totems = read(p, "totems");
        speed = read(p, "speed");
        memory = read(p, "memory");
        session = read(p, "session");
        for (Theme t : Theme.values()) {
            if (t.name().equals(p.getProperty("theme"))) theme = t;
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("title", String.valueOf(title));
        p.setProperty("fps", String.valueOf(fps));
        p.setProperty("coords", String.valueOf(coords));
        p.setProperty("direction", String.valueOf(direction));
        p.setProperty("time", String.valueOf(time));
        p.setProperty("armor", String.valueOf(armor));
        p.setProperty("theme", theme.name());
        p.setProperty("ping", String.valueOf(ping));
        p.setProperty("keys", String.valueOf(keys));
        p.setProperty("mouse", String.valueOf(mouse));
        p.setProperty("effects", String.valueOf(effects));
        p.setProperty("cooldowns", String.valueOf(cooldowns));
        p.setProperty("totems", String.valueOf(totems));
        p.setProperty("speed", String.valueOf(speed));
        p.setProperty("memory", String.valueOf(memory));
        p.setProperty("session", String.valueOf(session));
        try (OutputStream out = Files.newOutputStream(FILE)) {
            p.store(out, "cheburek");
        } catch (IOException e) {
            System.err.println("cheburek: не удалось сохранить настройки: " + e);
        }
    }

    private static boolean read(Properties p, String key) {
        return Boolean.parseBoolean(p.getProperty(key, "true"));
    }
}
