package com.pvp.killeffects;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtraSettings {
    public double killScale = 1.0;
    public double eatScale = 1.0;
    public double popScale = 1.0;
    public double hitScale = 1.0;
    public double killVolume = 1.0;
    public double eatVolume = 1.0;
    public double popVolume = 1.0;
    public double hitVolume = 1.0;
    public boolean hitEnabled = true;
    public boolean hitSound = true;
    public String hitMode = "random";

    public boolean blockEnabled = true;
    public boolean blockSound = true;
    public boolean blockOwnOnly = false;
    public String blockMode = "random";
    public double blockScale = 1.0;
    public double blockVolume = 1.0;
    public double killDur = 1.5;
    public double eatDur = 1.0;
    public double popDur = 1.5;
    public double hitDur = 0.0;
    public double blockDur = 0.3;
    public boolean weaponEnabled = false;
    public java.util.Map<String, String> weaponModes = new java.util.HashMap<>();
    public boolean nickEnabled = true;
    public boolean mobEnabled = true;
    public boolean foodEnabled = true;
    public java.util.Map<String, String> nickModes = new java.util.HashMap<>();
    public java.util.Map<String, String> mobModes = new java.util.HashMap<>();
    public java.util.Map<String, String> foodModes = new java.util.HashMap<>();
    public String ownPopMode = "";
    public String enemyPopMode = "";
    public java.util.Map<String, EventCfg> events = new java.util.HashMap<>();

    public static class EventCfg {
        public boolean enabled = true;
        public boolean sound = true;
        public String mode = "random";
        public double scale = 1.0;
        public double volume = 1.0;
        public double dur = 0.6;
    }
    public boolean nickEnabled = true;
    public boolean mobEnabled = true;
    public boolean foodEnabled = true;
    public java.util.Map<String, String> nickModes = new java.util.HashMap<>();
    public java.util.Map<String, String> mobModes = new java.util.HashMap<>();
    public java.util.Map<String, String> foodModes = new java.util.HashMap<>();
    public String ownPopMode = "";
    public String enemyPopMode = "";
    public java.util.Map<String, EventCfg> events = new java.util.HashMap<>();

    public static class EventCfg {
        public boolean enabled = true;
        public boolean sound = true;
        public String mode = "random";
        public double scale = 1.0;
        public double volume = 1.0;
        public double dur = 0.6;
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("pvpeffects_extra.json");
    }

    public static ExtraSettings load() {
        try {
            Path f = file();
            if (Files.exists(f)) {
                ExtraSettings s = GSON.fromJson(Files.readString(f), ExtraSettings.class);
                if (s != null) return s;
            }
        } catch (Exception ignored) {
        }
        ExtraSettings s = new ExtraSettings();
        s.save();
        return s;
    }

    public void save() {
        try {
            Files.writeString(file(), GSON.toJson(this));
        } catch (Exception ignored) {
        }
    }
}
