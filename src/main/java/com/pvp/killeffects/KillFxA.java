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

public class KillFxA {
    public static void meteor(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (double h = 14; h >= 0; h -= 0.5) {
            double px = x + h * 0.3, py = y + h, pz = z + h * 0.15;
            emit(lvl, x, y, z, ParticleTypes.LAVA, px, py, pz, 0, 0, 0);
            emit(lvl, x, y, z, ParticleTypes.FLAME, px, py, pz, 0, 0.02, 0);
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, py, pz, 0, 0.03, 0);
        }
        emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x, y + 0.5, z, 0, 0, 0);
        for (int i = 0; i < 40; i++) {
            double a = (Math.PI * 2 * i) / 40.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y + 0.3, z, Math.cos(a) * 0.5, 0.3, Math.sin(a) * 0.5);
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 0.5, z, Math.cos(a) * 0.8, 0.5, Math.sin(a) * 0.8);
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.4f, 0.5f);
            snd(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.8f);
        }
    }

    public static void nether(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var rack = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.NETHERRACK.defaultBlockState());
        for (int i = 0; i < 60; i++) {
            double a = (Math.PI * 2 * i) / 15.0;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.6, y + i * 0.04, z + Math.sin(a) * 0.6, 0, 0.4, 0);
            if (i % 3 == 0) emit(lvl, x, y, z, rack, x, y + 0.3, z, (Math.random() - 0.5) * 0.7, 0.3 + Math.random() * 0.6, (Math.random() - 0.5) * 0.7);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.5f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.6f, 0.4f);
        }
    }

    public static void cage(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double[][] corners = {{0.8, 0.8}, {-0.8, 0.8}, {0.8, -0.8}, {-0.8, -0.8}};
        for (double[] c : corners) {
            for (double h = 0; h <= 2.5; h += 0.25) {
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + c[0], y + h, z + c[1], 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + c[0], y + h, z + c[1], 0, 0, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 1.1, y + 2.5, z + Math.sin(a) * 1.1, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.4f, 1.2f);
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 1.0f);
        }
    }

    public static void tornado(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 70; i++) {
            double a = i * 0.5, h = i * 0.05, r = 0.3 + h * 0.25;
            double px = x + Math.cos(a) * r, py = y + h, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, px, py, pz, -Math.sin(a) * 0.15, 0.1, Math.cos(a) * 0.15);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, py, pz, 0, 0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.5f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.8f, 0.6f);
        }
    }

    public static void angelWings(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var feather = new ItemParticleOption(ParticleTypes.ITEM, Items.FEATHER);
        for (int side = -1; side <= 1; side += 2) {
            for (int i = 0; i <= 14; i++) {
                double t = i / 14.0;
                double wx = side * (0.3 + t * 1.4);
                double wy = y + 1.2 + Math.sin(t * Math.PI) * 0.9 - t * 0.3;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + wx, wy, z - 0.3, 0, 0.01, 0);
                if (i % 2 == 0) emit(lvl, x, y, z, feather, x + wx, wy, z - 0.3, side * 0.02, -0.03, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.5f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.2f);
        }
    }

    public static void blackhole(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 1.5;
        for (int i = 0; i < 60; i++) {
            double a = Math.random() * Math.PI * 2, r = 1.5 + Math.random();
            double px = x + Math.cos(a) * r, py = cy + (Math.random() - 0.5) * 1.5, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, px, py, pz, (x - px) * 0.12, (cy - py) * 0.12, (z - pz) * 0.12);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, py, pz, (x - px) * 0.1, (cy - py) * 0.1, (z - pz) * 0.1);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, cy, z, Math.cos(a) * 0.5, (Math.random() - 0.5) * 0.4, Math.sin(a) * 0.5);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.3f, 0.5f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.5f, 0.5f);
        }
    }

    public static void fireworks(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (double h = 0; h <= 6; h += 0.4) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + h, z, 0, 0.02, 0);
        double by = y + 6.5;
        for (net.minecraft.world.item.Item d : dyes) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, d);
            for (int i = 0; i < 10; i++) {
                double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
                emit(lvl, x, y, z, opt, x, by, z, sq * Math.cos(th) * 0.5, u * 0.5, sq * Math.sin(th) * 0.5);
            }
        }
        for (int i = 0; i < 14; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, by, z, (Math.random() - 0.5) * 0.9, (Math.random() - 0.5) * 0.9, (Math.random() - 0.5) * 0.9);
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.4f, 0.8f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.3f);
        }
    }

    public static void dna(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 80; i++) {
            double t = i * 0.15, h = i * 0.045, r = 0.7;
            double ax = x + Math.cos(t) * r, az = z + Math.sin(t) * r;
            double bx = x + Math.cos(t + Math.PI) * r, bz = z + Math.sin(t + Math.PI) * r;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, ax, y + h, az, 0, 0.01, 0);
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, bx, y + h, bz, 0, 0.01, 0);
            if (i % 4 == 0) {
                for (int k = 1; k <= 3; k++) {
                    double f = k / 4.0;
                    emit(lvl, x, y, z, ParticleTypes.PORTAL, ax + (bx - ax) * f, y + h, az + (bz - az) * f, 0, 0, 0);
                }
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.6f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.4f);
        }
    }

    public static void ascend(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (double h = 0; h <= 9; h += 0.3) {
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + (Math.random() - 0.5) * 0.3, y + h, z + (Math.random() - 0.5) * 0.3, 0, 0.15, 0);
            if (((int) (h * 10)) % 6 == 0) emit(lvl, x, y, z, ParticleTypes.HEART, x, y + h, z, 0, 0.12, 0);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.2, z, Math.cos(a) * 0.45, 0.1, Math.sin(a) * 0.45);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.6f, 1.0f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.4f);
        }
    }

    public static void saturn(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 1.4;
        for (int i = 0; i < 24; i++) {
            double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + sq * Math.cos(th) * 0.4, cy + u * 0.4, z + sq * Math.sin(th) * 0.4, 0, 0, 0);
        }
        for (int i = 0; i < 64; i++) {
            double a = (Math.PI * 2 * i) / 64.0;
            double rx = Math.cos(a), rz = Math.sin(a);
            emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.END_ROD : ParticleTypes.ELECTRIC_SPARK, x + rx * 1.5, cy + rx * 0.4, z + rz * 1.5, 0, 0, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.WITCH, x + rx * 1.95, cy + rx * 0.5, z + rz * 1.95, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 1.2f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 1.8f);
        }
    }

    public static void lovestruck(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        for (int i = 0; i < 64; i++) {
            double t = Math.PI * 2 * i / 64.0;
            double hx = 16 * Math.pow(Math.sin(t), 3);
            double hy = 13 * Math.cos(t) - 5 * Math.cos(2 * t) - 2 * Math.cos(3 * t) - Math.cos(4 * t);
            emit(lvl, x, y, z, red, x + hx * 0.07, y + 2.2 + hy * 0.07, z, 0, 0, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.HEART, x + hx * 0.07, y + 2.2 + hy * 0.07, z, 0, 0.02, 0);
        }
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 1.2, y + 1.0, z + (Math.random() - 0.5) * 1.2, 0, 0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.4f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 1.8f);
        }
    }
}
