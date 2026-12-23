package com.kenzie.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Path;
import java.util.Properties;

public class KenzieConfig {
    public static boolean coords = true;
    public static boolean deathInfo = true;
    public static boolean fpsCounter = true;
    public static boolean dayCounter = true;
    public static boolean biomeCounter = true;
    public static boolean timeCounter = true;
    public static boolean potatoMode = true;
    public static boolean fullbright = true;
    public static boolean autoSprint = true;
    public static boolean durabilityWarning = true;

    private static Path file;

    public static void load() {
        file = FabricLoader.getInstance().getConfigDir().resolve("kenzieclient.properties");
        if (!file.toFile().exists()) {
            save();
            return;
        }
        Properties p = new Properties();
        try (InputStream in = new FileInputStream(file.toFile())) {
            p.load(in);
        } catch (Exception e) {
            System.err.println("[KenzieClient] Gagal load config: " + e.getMessage());
        }

        coords = Boolean.parseBoolean(p.getProperty("coords", "true"));
        deathInfo = Boolean.parseBoolean(p.getProperty("deathInfo", "true"));
        fpsCounter = Boolean.parseBoolean(p.getProperty("fpsCounter", "true"));
        dayCounter = Boolean.parseBoolean(p.getProperty("dayCounter", "true"));
        biomeCounter = Boolean.parseBoolean(p.getProperty("biomeCounter", "true"));
        timeCounter = Boolean.parseBoolean(p.getProperty("timeCounter", "true"));
        potatoMode = Boolean.parseBoolean(p.getProperty("potatoMode", "true"));
        fullbright = Boolean.parseBoolean(p.getProperty("fullbright", "true"));
        autoSprint = Boolean.parseBoolean(p.getProperty("autoSprint", "true"));
        durabilityWarning = Boolean.parseBoolean(p.getProperty("durabilityWarning", "true"));
    }

    public static void save() {
        if (file == null) {
            file = FabricLoader.getInstance().getConfigDir().resolve("kenzieclient.properties");
        }
        Properties p = new Properties();
        p.setProperty("coords", String.valueOf(coords));
        p.setProperty("deathInfo", String.valueOf(deathInfo));
        p.setProperty("fpsCounter", String.valueOf(fpsCounter));
        p.setProperty("dayCounter", String.valueOf(dayCounter));
        p.setProperty("biomeCounter", String.valueOf(biomeCounter));
        p.setProperty("timeCounter", String.valueOf(timeCounter));
        p.setProperty("potatoMode", String.valueOf(potatoMode));
        p.setProperty("fullbright", String.valueOf(fullbright));
        p.setProperty("autoSprint", String.valueOf(autoSprint));
        p.setProperty("durabilityWarning", String.valueOf(durabilityWarning));

        try (OutputStream out = new FileOutputStream(file.toFile())) {
            p.store(out, "KenzieClient Config");
        } catch (Exception e) {
            System.err.println("[KenzieClient] Gagal save config: " + e.getMessage());
        }
    }
}
