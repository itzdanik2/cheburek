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
    public static Theme theme = Theme.ORANGE;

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
