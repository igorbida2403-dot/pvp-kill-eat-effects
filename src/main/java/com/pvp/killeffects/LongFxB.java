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

public class LongFxB {

    public static void auroraveil(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        for (int step = 0; step < 40; step++) {
            double t = step / 40.0;
            for (int band = 0; band < 3; band++) {
                double px = x - 1.6 + t * 3.2, py = y + 1.4 + band * 0.35 + Math.sin(t * 7 + band) * 0.3;
                for (int d = 0; d < 2; d++) {
                    emit(lvl, x, y, z, band == 0 ? ParticleTypes.END_ROD : (band == 1 ? ParticleTypes.HAPPY_VILLAGER : ParticleTypes.WITCH), px, py + d * 0.1, z + (band - 1) * 0.5, 0, 0.01, 0);
                }
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 1.5f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.2f);
        }
    }

    public static void butterflyswarm(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        var dyes = new net.minecraft.world.item.Item[]{Items.PINK_DYE, Items.CYAN_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.PURPLE_DYE, Items.ORANGE_DYE};
        for (int step = 0; step < 50; step++) {
            for (int b = 0; b < 6; b++) {
                double ph = b * 1.05;
                double a = step * 0.18 + ph, r = 1.0 + Math.sin(step * 0.12 + ph) * 0.4;
                double bx = x + Math.cos(a) * r, bz = z + Math.sin(a) * r, by = y - 0.2 + b * 0.25 + Math.sin(step * 0.3 + ph) * 0.15;
                double flap = 0.05 + Math.abs(Math.sin(step * 0.8 + ph)) * 0.12;
                var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[b]);
                emit(lvl, x, y, z, opt, bx - Math.sin(a) * flap, by, bz + Math.cos(a) * flap, 0, 0, 0);
                emit(lvl, x, y, z, opt, bx + Math.sin(a) * flap, by, bz - Math.cos(a) * flap, 0, 0, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.8f, 1.8f);
        }
    }

    public static void lanternfestival(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        double[] lx = new double[12], lz = new double[12];
        for (int l = 0; l < 12; l++) {
            double a = Math.random() * Math.PI * 2, r = 0.4 + Math.random() * 1.6;
            lx[l] = x + Math.cos(a) * r;
            lz[l] = z + Math.sin(a) * r;
        }
        for (int step = 0; step < 44; step++) {
            for (int l = 0; l < 12; l++) {
                int s0 = l * 3, k = step - s0;
                if (k < 0 || k > 16) continue;
                double py = y - 0.6 + k * 0.1;
                emit(lvl, x, y, z, ParticleTypes.FLAME, lx[l], py, lz[l], 0, 0.01, 0);
                emit(lvl, x, y, z, ParticleTypes.END_ROD, lx[l], py + 0.12, lz[l], 0, 0.01, 0);
                emit(lvl, x, y, z, ParticleTypes.END_ROD, lx[l], py - 0.12, lz[l], 0, 0.01, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.1f, 1.3f);
            snd(mc, SoundEvents.FIRECHARGE_USE, 0.5f, 1.8f);
        }
    }

    public static void fireworkshow(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (int fw = 0; fw < 5; fw++) {
            double fx = x + (Math.random() - 0.5) * 3, fz = z + (Math.random() - 0.5) * 3, top = y + 3 + Math.random() * 2;
            for (double h = y + 0.5; h <= top; h += 0.3) emit(lvl, x, y, z, ParticleTypes.END_ROD, fx, h, fz, 0, 0.02, 0);
            for (var d : dyes) {
                var opt = new ItemParticleOption(ParticleTypes.ITEM, d);
                for (int i = 0; i < 6; i++) {
                    double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
                    emit(lvl, x, y, z, opt, fx, top, fz, sq * Math.cos(th) * 0.4, u * 0.4, sq * Math.sin(th) * 0.4);
                }
            }
            for (int i = 0; i < 8; i++) {
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, fx, top, fz, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.0f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.8f, 1.4f);
        }
    }

    public static void cometshower(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        for (int c = 0; c < 8; c++) {
            double sx = x + (Math.random() - 0.5) * 3 + 3, sz = z + (Math.random() - 0.5) * 3;
            double ex = sx - 4, topY = y + 4, endY = y - 0.6;
            for (int j = 0; j <= 14; j++) {
                double f = j / 14.0;
                double px = sx + (ex - sx) * f, py = topY + (endY - topY) * f;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, sz, 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px + 0.1, py + 0.1, sz, 0, 0, 0);
                if (j > 10) emit(lvl, x, y, z, ParticleTypes.FLAME, px, py, sz, 0, 0, 0);
            }
            for (int i = 0; i < 6; i++) {
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, ex, endY, sz, (Math.random() - 0.5) * 0.4, 0.2, (Math.random() - 0.5) * 0.4);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.5f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.6f, 1.5f);
        }
    }
}
