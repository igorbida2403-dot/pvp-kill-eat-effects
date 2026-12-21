package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.NewEffects.snd;

public class LongFxC {

    public static void timerewind(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        for (int i = 0; i < 48; i++) {
            double a = (Math.PI * 2 * i) / 48.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 1.4, y + Math.sin(a) * 1.4, z, 0, 0, 0);
        }
        for (int step = 0; step < 40; step++) {
            double am = Math.PI / 2 + step * 0.3, ah = Math.PI / 2 + step * 0.05;
            for (double r = 0.1; r <= 1.1; r += 0.25) {
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(am) * r, y + Math.sin(am) * r, z, 0, 0, 0);
            }
            for (double r = 0.1; r <= 0.7; r += 0.3) {
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(ah) * r, y + Math.sin(ah) * r, z, 0, 0, 0);
            }
            double sa = step * 0.45, sr = 1.8 * (1 - step / 40.0) + 0.2;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(sa) * sr, y + Math.sin(sa) * sr * 0.3, z + Math.sin(sa) * sr, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BELL_BLOCK, 1.3f, 0.8f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.2f);
        }
    }

    public static void dragonpass(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(70);
        for (int j = 0; j <= 40; j++) {
            double t = j / 40.0;
            double px = x - 6 + 12 * t, py = y + 3.5 + Math.sin(t * 6) * 0.4, pz = z - 1;
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, px, py, pz, 0, 0, 0);
            emit(lvl, x, y, z, ParticleTypes.PORTAL, px, py - 0.1, pz, 0, 0, 0);
            double flap = Math.sin(j * 0.6);
            for (int w = 1; w <= 4; w++) {
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, py + w * 0.25 * flap, pz + w * 0.35, 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.PORTAL, px, py + w * 0.25 * flap, pz - w * 0.35, 0, 0, 0);
            }
        }
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + 6, y + 3.5, z - 1, (Math.random() - 0.5) * 0.2, (Math.random() - 0.5) * 0.2, (Math.random() - 0.5) * 0.2);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.7f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.6f, 0.4f);
        }
    }

    public static void lightningcage(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(70);
        for (int wave = 0; wave < 4; wave++) {
            for (double h = 0; h <= 2.6; h += 0.2) {
                for (int bar = 0; bar < 8; bar++) {
                    double a = (Math.PI * 2 * bar) / 8.0;
                    emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 1.3, y - 1.0 + h, z + Math.sin(a) * 1.3, 0, 0, 0);
                }
            }
            for (int i = 0; i < 24; i++) {
                double a = (Math.PI * 2 * i) / 24.0;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 1.3, y - 1.0, z + Math.sin(a) * 1.3, 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 1.3, y + 1.6, z + Math.sin(a) * 1.3, 0, 0, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, (Math.random() - 0.5) * 1.0, (Math.random() - 0.5) * 1.0, (Math.random() - 0.5) * 1.0);
        }
        if (sound) {
            snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.8f, 1.0f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 1.2f);
        }
    }

    public static void soulstorm(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        for (int step = 0; step < 60; step++) {
            double t = step / 60.0, r = 0.5 + Math.sin(t * Math.PI) * 2.5;
            for (int s = 0; s < 6; s++) {
                double a = step * 0.35 + s * Math.PI * 2 / 6.0, h = -0.5 + t * 2.0 + Math.sin(a) * 0.2;
                emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * r, y + h, z + Math.sin(a) * r, 0, 0.02, 0);
                if (s % 2 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + Math.cos(a) * r, y + h, z + Math.sin(a) * r, 0, 0.02, 0);
            }
            if (step % 5 == 0) {
                for (int i = 0; i < 10; i++) {
                    double a = (Math.PI * 2 * i) / 10.0;
                    emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y - 0.5, z + Math.sin(a) * r, 0, 0.03, 0);
                }
            }
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.3f, 0.6f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.7f, 0.5f);
        }
    }

    public static void rebirthpillar(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        for (int step = 0; step < 45; step++) {
            double h = step * 0.12;
            for (int k = 0; k < 3; k++) {
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + (Math.random() - 0.5) * 0.4, y - 1.0 + h, z + (Math.random() - 0.5) * 0.4, 0, 0.1, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + (Math.random() - 0.5) * 0.3, y - 1.0 + h, z + (Math.random() - 0.5) * 0.3, 0, 0.05, 0);
            if (step % 6 == 0) {
                for (int i = 0; i < 20; i++) {
                    double a = (Math.PI * 2 * i) / 20.0;
                    emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.9, y - 1.0 + h, z + Math.sin(a) * 0.9, Math.cos(a) * 0.05, 0.03, Math.sin(a) * 0.05);
                }
            }
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.8, y + 4.4, z + (Math.random() - 0.5) * 0.8, 0, 0.05, 0);
        }
        for (int i = 0; i < 20; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 4.4, z, (Math.random() - 0.5) * 0.8, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.8);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.5f, 1.1f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 0.9f);
        }
    }

    public static void galaxyspin(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        for (int step = 0; step < 60; step++) {
            double r = 0.2 + step * 0.045;
            for (int arm = 0; arm < 3; arm++) {
                double a = arm * Math.PI * 2 / 3.0 + r * 1.6 + step * 0.05;
                double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r, py = y - 0.3 + (Math.random() - 0.5) * 0.15;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, 0, 0, 0);
                if (step % 2 == 0) emit(lvl, x, y, z, arm == 1 ? ParticleTypes.PORTAL : ParticleTypes.WITCH, px, py, pz, 0, 0, 0);
            }
        }
        for (int i = 0; i < 16; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y - 0.3, z, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 0.9f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.0f);
        }
    }
}
