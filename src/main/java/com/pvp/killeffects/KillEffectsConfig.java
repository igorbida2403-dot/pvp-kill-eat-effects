package com.pvp.killeffects;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class KillEffectsConfig {
    private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "pvpeffects.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public boolean killEnabled = true;
    public String killMode = "lightning";
    public boolean killSound = true;
    public boolean playersOnly = false;

    public boolean eatEnabled = true;
    public String eatMode = "golden";
    public boolean eatSound = true;

    public boolean popEnabled = true;
    public String popMode = "phoenix";
    public boolean popSound = true;

    public static KillEffectsConfig load() {
        if (FILE.exists()) {
            try (FileReader reader = new FileReader(FILE)) {
                KillEffectsConfig cfg = GSON.fromJson(reader, KillEffectsConfig.class);
                if (cfg != null) return cfg;
            } catch (IOException ignored) {}
        }
        KillEffectsConfig def = new KillEffectsConfig();
        def.save();
        return def;
    }

    public void save() {
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException ignored) {}
    }
}
