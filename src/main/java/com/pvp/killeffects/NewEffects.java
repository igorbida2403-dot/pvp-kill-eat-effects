package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

public class NewEffects {
    public static double SCALE = 1.0;
    public static float VOLUME = 1.0f;

    public static void emit(ClientLevel lvl, double ox, double oy, double oz, ParticleOptions type, double px, double py, double pz, double vx, double vy, double vz) {
        lvl.addAlwaysVisibleParticle(type, ox + (px - ox) * SCALE, oy + (py - oy) * SCALE, oz + (pz - oz) * SCALE, vx * SCALE, vy * SCALE, vz * SCALE);
    }

    public static void play(Minecraft mc, SoundEvent s, float a, float b) {
        if (VOLUME <= 0f) return;
        mc.getSoundManager().play(SimpleSoundInstance.forUI(s, a, b * VOLUME));
    }

    private static void snd(Minecraft mc, SoundEvent s, float v, float p) {
        play(mc, s, v, p);
    }

    public static void meteor(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (double h = 0; h <= 14; h += 0.5) {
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

    public static void crystal(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x, y - 0.5, z, 0, 0, 0);
        for (int i = 0; i < 48; i++) {
            double a = (Math.PI * 2 * i) / 48.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y - 0.5, z, Math.cos(a) * 0.9, 0.05, Math.sin(a) * 0.9);
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y, z, Math.cos(a) * 1.1, 0.15, Math.sin(a) * 1.1);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.6, 0.4, Math.sin(a) * 0.6);
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.4f, 0.6f);
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.3f, 0.7f);
        }
    }

    public static void shield(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int lat = 0; lat <= 8; lat++) {
            double phi = Math.PI * lat / 8.0;
            double ry = Math.cos(phi) * 1.4, rr = Math.sin(phi) * 1.4;
            for (int lon = 0; lon < 16; lon++) {
                double th = (Math.PI * 2 * lon) / 16.0;
                double px = x + Math.cos(th) * rr, pz = z + Math.sin(th) * rr;
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, y + ry, pz, 0, 0, 0);
                if ((lat + lon) % 3 == 0) emit(lvl, x, y, z, ParticleTypes.ENCHANT, px, y + ry, pz, 0, 0.1, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.5f, 1.3f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 0.8f);
        }
    }

    public static void goldRush(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var nugget = new ItemParticleOption(ParticleTypes.ITEM, Items.GOLD_NUGGET);
        for (int i = 0; i < 14; i++) {
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + (Math.random() - 0.5) * 0.8, y + 1.2, z + (Math.random() - 0.5) * 0.8, 0, 0, 0);
        }
        for (int i = 0; i < 35; i++) {
            double ox = (Math.random() - 0.5) * 0.9, oz = (Math.random() - 0.5) * 0.9;
            emit(lvl, x, y, z, nugget, x + ox, y + 1.1, z + oz, 0, -0.1, 0);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + ox, y + 1.1, z + oz, 0, -0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.4f, 1.6f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.8f, 1.8f);
        }
    }

    public static void music(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 20; i++) {
            double a = (Math.PI * 2 * i) / 20.0;
            emit(lvl, x, y, z, ParticleTypes.NOTE, x + Math.cos(a) * 0.8, y + 0.2 + (i % 4) * 0.25, z + Math.sin(a) * 0.8, Math.random(), 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f);
            snd(mc, SoundEvents.BELL_BLOCK, 1.0f, 1.5f);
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

    public static void rainbow(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var bands = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.BLUE_DYE, Items.PURPLE_DYE};
        for (int k = 0; k < bands.length; k++) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, bands[k]);
            double r = 0.9 + k * 0.1;
            for (int j = 0; j <= 16; j++) {
                double a = Math.PI * j / 16.0;
                emit(lvl, x, y, z, opt, x + Math.cos(a) * r, y + 0.4 + Math.sin(a) * r, z, 0, 0, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.5f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.4f);
        }
    }

    public static void candy(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var sugar = new ItemParticleOption(ParticleTypes.ITEM, Items.SUGAR);
        var honey = new ItemParticleOption(ParticleTypes.ITEM, Items.HONEYCOMB);
        for (int i = 0; i < 36; i++) {
            emit(lvl, x, y, z, i % 2 == 0 ? sugar : honey, x, y + 0.6, z, (Math.random() - 0.5) * 0.7, 0.15 + Math.random() * 0.3, (Math.random() - 0.5) * 0.7);
            if (i % 6 == 0) emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.8, y + 0.8, z + (Math.random() - 0.5) * 0.8, 0, 0.06, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.8f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.8f, 1.9f);
        }
    }

    public static void aura(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 32; i++) {
            double a = (Math.PI * 2 * i) / 32.0;
            double px = x + Math.cos(a) * 0.7, pz = z + Math.sin(a) * 0.7;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, y + 0.2 + (i % 4) * 0.3, pz, -Math.sin(a) * 0.1, 0.03, Math.cos(a) * 0.1);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, px, y, pz, 0, 0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.0f, 1.4f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.6f);
        }
    }

    public static void thunder(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int k = 0; k < 4; k++) {
            double a = (Math.PI * 2 * k) / 4.0 + Math.random() * 0.5;
            LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl);
            b.setPos(x + Math.cos(a) * 2.5, y - 1.0, z + Math.sin(a) * 2.5);
            b.setVisualOnly(true);
            lvl.addEntity(b);
        }
        for (int i = 0; i < 36; i++) {
            double a = (Math.PI * 2 * i) / 36.0;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.7, 0.3, Math.sin(a) * 0.7);
        }
        if (sound) snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.8f, 1.2f);
    }

    public static void ghost(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 50; i++) {
            double a = i * 0.5, h = i * 0.04, r = 0.5 + h * 0.15;
            double px = x + Math.cos(a) * r, py = y - 0.8 + h, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.SOUL, px, py, pz, 0, 0.05, 0);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, px, py, pz, 0, 0.04, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.8f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 0.6f);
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

    public static void sakura(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var petal = new ItemParticleOption(ParticleTypes.ITEM, Items.PINK_DYE);
        for (int i = 0; i < 40; i++) {
            emit(lvl, x, y, z, petal, x + (Math.random() - 0.5) * 1.6, y + 0.8 + Math.random() * 1.2, z + (Math.random() - 0.5) * 1.6, (Math.random() - 0.5) * 0.05, -0.04, (Math.random() - 0.5) * 0.05);
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.9, y + 0.9, z + (Math.random() - 0.5) * 0.9, 0, 0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.7f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.8f, 1.8f);
        }
    }

    public static void fireflies(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 30; i++) {
            double a = Math.random() * Math.PI * 2, r = Math.random() * 1.2;
            double px = x + Math.cos(a) * r, py = y - 0.6 + Math.random() * 1.8, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, (Math.random() - 0.5) * 0.03, (Math.random() - 0.5) * 0.03, (Math.random() - 0.5) * 0.03);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, px, py, pz, 0, 0.02, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.0f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.6f, 1.8f);
        }
    }

    public static void ocean(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var lapis = new ItemParticleOption(ParticleTypes.ITEM, Items.LAPIS_LAZULI);
        var prism = new ItemParticleOption(ParticleTypes.ITEM, Items.PRISMARINE_SHARD);
        for (int i = 0; i < 30; i++) {
            double a = (Math.PI * 2 * i) / 30.0;
            emit(lvl, x, y, z, lapis, x + Math.cos(a) * 0.5, y - 0.4, z + Math.sin(a) * 0.5, Math.cos(a) * 0.25, 0.2, Math.sin(a) * 0.25);
            if (i % 2 == 0) emit(lvl, x, y, z, prism, x, y + 0.2, z, Math.cos(a) * 0.15, 0.3, Math.sin(a) * 0.15);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * 0.7, y - 0.3, z + Math.sin(a) * 0.7, Math.cos(a) * 0.1, 0.05, Math.sin(a) * 0.1);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 0.7f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.8f, 1.8f);
        }
    }

    public static void wizard(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 48; i++) {
            double a = i * 0.45, h = (i % 24) * 0.08;
            double cx = Math.cos(a), cz = Math.sin(a);
            emit(lvl, x, y, z, ParticleTypes.ENCHANT, x + cx * 1.0, y - 0.2 + h, z + cz * 1.0, -cx * 0.5, 0.2, -cz * 0.5);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.WITCH, x + cx * 0.6, y - 0.8, z + cz * 0.6, 0, 0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BELL_BLOCK, 1.0f, 1.4f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 0.8f, 1.6f);
        }
    }

    public static void supernova(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x, y, z, 0, 0, 0);
        double[] speeds = {0.4, 0.8, 1.2};
        for (int ring = 0; ring < 3; ring++) {
            for (int i = 0; i < 24; i++) {
                double a = (Math.PI * 2 * i) / 24.0 + ring * 0.2;
                double vx = Math.cos(a) * speeds[ring], vz = Math.sin(a) * speeds[ring];
                var pt = ring == 0 ? ParticleTypes.END_ROD : (ring == 1 ? ParticleTypes.FLAME : ParticleTypes.TOTEM_OF_UNDYING);
                emit(lvl, x, y, z, pt, x, y, z, vx, 0.03 * ring, vz);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.4f, 0.6f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.2f);
        }
    }

    public static void aurora(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int k = 0; k < 3; k++) {
            for (int i = 0; i < 30; i++) {
                double t = i / 30.0;
                double px = x - 2 + t * 4, pz = z - 1 + k * 1.0;
                double py = y + 0.5 + Math.sin(t * 6 + k) * 0.5 + k * 0.4;
                var pt = k == 0 ? ParticleTypes.END_ROD : (k == 1 ? ParticleTypes.HAPPY_VILLAGER : ParticleTypes.WITCH);
                emit(lvl, x, y, z, pt, px, py, pz, 0, 0.04, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.3f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f);
        }
    }

    public static void blizzard(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        for (int i = 0; i < 40; i++) {
            double a = (Math.PI * 2 * i) / 40.0;
            emit(lvl, x, y, z, ice, x, y, z, Math.cos(a) * 0.7, 0.2 + Math.random() * 0.4, Math.sin(a) * 0.7);
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * 0.5, y - 0.5 + (i % 5) * 0.3, z + Math.sin(a) * 0.5, -Math.sin(a) * 0.3, 0.02, Math.cos(a) * 0.3);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 1.2f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.8f, 1.5f);
        }
    }

    public static void inferno(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 60; i++) {
            double a = i * 0.45, h = i * 0.04, r = 0.4 + h * 0.3;
            double px = x + Math.cos(a) * r, py = y - 0.8 + h, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.FLAME, px, py, pz, 0, 0.05, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.LAVA, px, py, pz, 0, 0, 0);
            if (i % 5 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, py, pz, 0, 0.04, 0);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y - 0.6, z, Math.cos(a) * 0.6, 0.05, Math.sin(a) * 0.6);
        }
        if (sound) {
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.3f, 0.7f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 0.7f);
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

    public static void star(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 2.3, r = 1.3;
        for (int k = 0; k < 5; k++) {
            double a1 = -Math.PI / 2 + k * 4 * Math.PI / 5;
            double a2 = -Math.PI / 2 + (k + 1) * 4 * Math.PI / 5;
            double x1 = x + Math.cos(a1) * r, y1 = cy + Math.sin(a1) * r;
            double x2 = x + Math.cos(a2) * r, y2 = cy + Math.sin(a2) * r;
            for (int j = 0; j <= 10; j++) {
                double f = j / 10.0;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x1 + (x2 - x1) * f, y1 + (y2 - y1) * f, z, 0, 0, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x1, y1, z, 0, 0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.5f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.2f);
        }
    }

    public static void volcano(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var magma = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MAGMA_BLOCK.defaultBlockState());
        for (int i = 0; i < 50; i++) {
            emit(lvl, x, y, z, ParticleTypes.LAVA, x, y + 0.3, z, (Math.random() - 0.5) * 0.4, 0.4 + Math.random() * 0.5, (Math.random() - 0.5) * 0.4);
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y + 0.3, z, (Math.random() - 0.5) * 0.2, 0.3 + Math.random() * 0.4, (Math.random() - 0.5) * 0.2);
            if (i % 2 == 0) emit(lvl, x, y, z, magma, x, y + 0.5, z, (Math.random() - 0.5) * 0.7, 0.3 + Math.random() * 0.6, (Math.random() - 0.5) * 0.7);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 1.0, z, (Math.random() - 0.5) * 0.2, 0.2, (Math.random() - 0.5) * 0.2);
        }
        if (sound) {
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.4f, 0.5f);
            snd(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.7f);
        }
    }

    public static void confetti(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE, Items.PINK_DYE};
        for (int i = 0; i < 56; i++) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[i % dyes.length]);
            emit(lvl, x, y, z, opt, x, y + 0.6, z, (Math.random() - 0.5) * 0.6, 0.3 + Math.random() * 0.3, (Math.random() - 0.5) * 0.6);
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.9f, 1.5f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f);
        }
    }

    public static void diamond(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var gem = new ItemParticleOption(ParticleTypes.ITEM, Items.DIAMOND);
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, gem, x, y + 0.5, z, Math.cos(a) * 0.2, 0.25 + Math.random() * 0.2, Math.sin(a) * 0.2);
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 0.9, z, Math.cos(a) * 0.35, 0.02, Math.sin(a) * 0.35);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 0.5, y + 0.9, z + Math.sin(a) * 0.5, 0, 0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 1.5f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.5f);
        }
    }

    public static void storm(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var drop = new ItemParticleOption(ParticleTypes.ITEM, Items.LAPIS_LAZULI);
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + (Math.random() - 0.5) * 1.2, y + 1.8, z + (Math.random() - 0.5) * 1.2, 0, 0, 0);
        }
        for (int i = 0; i < 18; i++) {
            emit(lvl, x, y, z, drop, x + (Math.random() - 0.5) * 1.0, y + 1.6, z + (Math.random() - 0.5) * 1.0, 0, -0.3, 0);
        }
        for (int i = 0; i < 5; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + (Math.random() - 0.5) * 1.0, y + 1.7, z + (Math.random() - 0.5) * 1.0, 0, -0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.4f, 1.6f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 0.8f);
        }
    }

    public static void starfall(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int s = 0; s < 6; s++) {
            double sx = x + (Math.random() - 0.5) * 6, sz = z + (Math.random() - 0.5) * 6;
            for (double h = 0; h <= 6; h += 0.3) {
                emit(lvl, x, y, z, ParticleTypes.END_ROD, sx + h * 0.2, y - 1.0 + h, sz, 0, -0.05, 0);
                if (((int) (h * 10)) % 6 == 0) emit(lvl, x, y, z, ParticleTypes.FLAME, sx + h * 0.2, y - 1.0 + h, sz, 0, -0.05, 0);
            }
            for (int i = 0; i < 8; i++) {
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, sx, y - 0.8, sz, (Math.random() - 0.5) * 0.4, 0.2 + Math.random() * 0.2, (Math.random() - 0.5) * 0.4);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.2f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.5f);
        }
    }

    public static void lotus(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var petal = new ItemParticleOption(ParticleTypes.ITEM, Items.PINK_DYE);
        for (int k = 0; k < 3; k++) {
            for (int p = 0; p < 8; p++) {
                double a = (Math.PI * 2 * p) / 8.0 + k * 0.4;
                for (int j = 0; j < 3; j++) {
                    double r = 0.4 + k * 0.45 + j * 0.15;
                    emit(lvl, x, y, z, petal, x + Math.cos(a) * r, y - 0.7 + k * 0.25, z + Math.sin(a) * r, 0, 0.02, 0);
                }
            }
        }
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + (Math.random() - 0.5) * 0.3, y - 0.5, z + (Math.random() - 0.5) * 0.3, 0, 0.1 + Math.random() * 0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.3f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.0f, 1.6f);
        }
    }

    public static void runes(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double gy = y - 0.95;
        for (int i = 0; i < 64; i++) {
            double a = (Math.PI * 2 * i) / 64.0;
            emit(lvl, x, y, z, ParticleTypes.ENCHANT, x + Math.cos(a) * 1.8, gy + 0.3, z + Math.sin(a) * 1.8, 0, 0.1, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 1.0, gy, z + Math.sin(a) * 1.0, 0, 0.02, 0);
        }
        for (int k = 0; k < 5; k++) {
            double a1 = -Math.PI / 2 + k * 4 * Math.PI / 5;
            double a2 = -Math.PI / 2 + (k + 1) * 4 * Math.PI / 5;
            double x1 = x + Math.cos(a1) * 1.8, z1 = z + Math.sin(a1) * 1.8;
            double x2 = x + Math.cos(a2) * 1.8, z2 = z + Math.sin(a2) * 1.8;
            for (int j = 0; j <= 8; j++) {
                double f = j / 8.0;
                emit(lvl, x, y, z, ParticleTypes.WITCH, x1 + (x2 - x1) * f, gy, z1 + (z2 - z1) * f, 0, 0.02, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.1f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.3f);
        }
    }

    public static void shatter(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        var glass = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.GLASS.defaultBlockState());
        for (int i = 0; i < 56; i++) {
            double a = Math.random() * Math.PI * 2, sp = 0.3 + Math.random() * 0.6;
            emit(lvl, x, y, z, i % 2 == 0 ? ice : glass, x, y + 1.0, z, Math.cos(a) * sp, 0.2 + Math.random() * 0.6, Math.sin(a) * sp);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x, y + 1.0, z, Math.cos(a) * sp * 0.5, 0.1, Math.sin(a) * sp * 0.5);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 1.0, z, Math.cos(a) * 0.9, 0.05, Math.sin(a) * 0.9);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 1.0f);
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 0.9f, 0.8f);
        }
    }

    public static void thunderstorm(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 36; i++) {
            double a = Math.random() * Math.PI * 2, r = Math.random() * 2.2;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * r, y + 5.0, z + Math.sin(a) * r, 0, 0, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y + 4.8, z + Math.sin(a) * r, 0, 0, 0);
        }
        for (int k = 0; k < 3; k++) {
            double a = (Math.PI * 2 * k) / 3.0 + Math.random() * 0.5;
            LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl);
            b.setPos(x + Math.cos(a) * 1.5, y, z + Math.sin(a) * 1.5);
            b.setVisualOnly(true);
            lvl.addEntity(b);
        }
        for (int i = 0; i < 30; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y + 0.3, z, (Math.random() - 0.5) * 0.9, Math.random() * 0.5, (Math.random() - 0.5) * 0.9);
        }
        if (sound) {
            snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.8f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.6f, 0.4f);
        }
    }

    public static void snowfall(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + (Math.random() - 0.5) * 1.0, y + 1.9, z + (Math.random() - 0.5) * 1.0, 0, 0, 0);
        }
        for (int i = 0; i < 44; i++) {
            double px = x + (Math.random() - 0.5) * 1.6, py = y + 1.0 + Math.random() * 1.0, pz = z + (Math.random() - 0.5) * 1.6;
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, px, py, pz, 0, -0.04, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, 0, -0.02, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.8f, 1.8f);
        }
    }

    public static void powerup(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int r = 0; r < 3; r++) {
            for (int i = 0; i < 20; i++) {
                double a = (Math.PI * 2 * i) / 20.0;
                double px = x + Math.cos(a) * 0.8, pz = z + Math.sin(a) * 0.8, py = y - 0.8 + r * 0.7;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, 0, 0.12, 0);
                if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, py, pz, Math.cos(a) * 0.1, 0.05, Math.sin(a) * 0.1);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.4f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.3f);
        }
    }

    public static void rebirth(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (double h = 0; h <= 4; h += 0.25) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + (Math.random() - 0.5) * 0.4, y - 1.0 + h, z + (Math.random() - 0.5) * 0.4, 0, 0.1, 0);
        }
        for (int i = 0; i < 28; i++) {
            double a = (Math.PI * 2 * i) / 28.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y - 0.9, z, Math.cos(a) * 0.6, 0.03, Math.sin(a) * 0.6);
        }
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 1.0, y, z + (Math.random() - 0.5) * 1.0, 0, 0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.5f, 1.1f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 0.9f);
        }
    }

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

    public static void slash(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int l = -1; l <= 1; l++) {
            for (int j = 0; j <= 8; j++) {
                double t = j / 8.0 * 2 - 1;
                emit(lvl, x, y, z, ParticleTypes.CRIT, x + t * 0.7 + l * 0.18, y + t * 0.7 - l * 0.1, z, 0, 0, 0);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ENCHANTED_HIT, x + t * 0.7 + l * 0.18, y + t * 0.7 - l * 0.1, z, 0, 0, 0);
            }
        }
        emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y, z, 0, 0, 0);
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.0f, 0.7f);
    }

    public static void sparks(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 20; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5);
        }
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.4f, 0.5f);
    }
