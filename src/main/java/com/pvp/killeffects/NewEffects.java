package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvent;

public class NewEffects {
    public static double SCALE = 1.0;
    public static float VOLUME = 1.0f;
    public static boolean KILL_SOUND = true;
    public static boolean EAT_SOUND = true;
    public static boolean POP_SOUND = true;
    public static boolean HIT_SOUND = true;
    public static boolean BLOCK_SOUND = true;
    public static double YAW = 0;

    public static void emit(ClientLevel lvl, double ox, double oy, double oz, ParticleOptions type, double px, double py, double pz, double vx, double vy, double vz) {
        lvl.addAlwaysVisibleParticle(type, ox + (px - ox) * SCALE, oy + (py - oy) * SCALE, oz + (pz - oz) * SCALE, vx * SCALE, vy * SCALE, vz * SCALE);
    }

    public static void play(Minecraft mc, SoundEvent s, float a, float b) {
        if (VOLUME <= 0f) return;
        mc.getSoundManager().play(SimpleSoundInstance.forUI(s, a, b * VOLUME));
    }

    public static void snd(Minecraft mc, SoundEvent s, float v, float p) {
        play(mc, s, v, p);
    }
}
