package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.NewEffects.snd;

public class PopFxB {
    public static void soulfire(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 50; i++) {
            double h = i * 0.045, r = 0.6;
            for (int strand = 0; strand < 2; strand++) {
                double a = i * 0.5 + strand * Math.PI;
                emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + Math.cos(a) * r, y - 0.8 + h, z + Math.sin(a) * r, 0, 0.03, 0);
            }
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL, x, y - 0.8 + h, z, 0, 0.05, 0);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y - 0.7, z, Math.cos(a) * 0.35, 0.05, Math.sin(a) * 0.35);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.3f, 0.7f);
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.6f);
        }
    }

    // ---------- HIT effects (small, fast) ----------

    public static void dragonWings(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int side = -1; side <= 1; side += 2) {
            for (int i = 0; i <= 16; i++) {
                double t = i / 16.0;
                double wx = x + side * (0.3 + t * 2.0);
                double wy = y + 0.8 + Math.sin(t * Math.PI * 0.9) * 1.1 - t * 0.6;
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, wx, wy, z - 0.35, 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.PORTAL, wx, wy, z - 0.35, 0, 0.05, 0);
                for (int j = 1; j <= 3; j++) {
                    emit(lvl, x, y, z, ParticleTypes.WITCH, wx, wy - j * 0.25, z - 0.35, 0, 0, 0);
                }
            }
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.9f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.5f, 0.5f);
        }
    }

    public static void clockwork(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 48; i++) {
            double a = (Math.PI * 2 * i) / 48.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 1.4, y + Math.sin(a) * 1.4, z, 0, 0, 0);
        }
        for (int i = 0; i < 12; i++) {
            double a = (Math.PI * 2 * i) / 12.0;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 1.2, y + Math.sin(a) * 1.2, z, 0, 0, 0);
        }
        double h1 = Math.random() * Math.PI * 2, h2 = Math.random() * Math.PI * 2;
        for (double r = 0.1; r <= 0.7; r += 0.1) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(h1) * r, y + Math.sin(h1) * r, z, 0, 0, 0);
        }
        for (double r = 0.1; r <= 1.1; r += 0.1) {
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(h2) * r, y + Math.sin(h2) * r, z, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BELL_BLOCK, 1.3f, 1.0f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.2f);
        }
    }

    public static void crossflare(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (double[] d : dirs) {
            for (double r = 0; r <= 3; r += 0.15) {
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + d[0] * r, y - 0.5, z + d[1] * r, d[0] * 0.05, 0, d[1] * 0.05);
            }
        }
        for (double h = 0; h <= 3; h += 0.15) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y - 0.5 + h, z, 0, 0.05, 0);
        }
        for (int i = 0; i < 20; i++) {
            double a = (Math.PI * 2 * i) / 20.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y - 0.5, z, Math.cos(a) * 0.5, 0.05, Math.sin(a) * 0.5);
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.3f, 0.8f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.4f);
        }
    }

    // ---------- more HIT effects ----------
}
