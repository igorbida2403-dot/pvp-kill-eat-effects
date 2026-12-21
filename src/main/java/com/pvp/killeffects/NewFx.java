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

public class NewFx {

    public static void eclipse(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 2.0;
        for (int i = 0; i < 48; i++) {
            double a = (Math.PI * 2 * i) / 48.0;
            double px = x + Math.cos(a) * 0.9, py = cy + Math.sin(a) * 0.9;
            emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.LARGE_SMOKE, px, py, z, 0, 0, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, z, Math.cos(a) * 0.1, Math.sin(a) * 0.1, 0);
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + (Math.random() - 0.5) * 0.8, cy + (Math.random() - 0.5) * 0.8, z, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.WITHER_SPAWN, 0.7f, 0.5f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 0.7f);
        }
    }

    public static void iceberg(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        for (int k = 0; k < 5; k++) {
            double a = (Math.PI * 2 * k) / 5.0, off = k == 0 ? 0 : 0.9;
            double sx = x + Math.cos(a) * off, sz = z + Math.sin(a) * off, hgt = 1.2 + Math.random();
            for (double h = 0; h <= hgt; h += 0.2) emit(lvl, x, y, z, ice, sx, y + h, sz, 0, 0.02, 0);
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, sx, y + hgt, sz, 0, 0.05, 0);
        }
        for (int i = 0; i < 20; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, ice, x, y + 0.4, z, Math.cos(a) * 0.6, 0.2 + Math.random() * 0.3, Math.sin(a) * 0.6);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 1.0f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.6f, 1.6f);
        }
    }

    public static void heartbreak(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        for (int i = 0; i < 64; i++) {
            double t = Math.PI * 2 * i / 64.0;
            double hx = 16 * Math.pow(Math.sin(t), 3);
            double hy = 13 * Math.cos(t) - 5 * Math.cos(2 * t) - 2 * Math.cos(3 * t) - Math.cos(4 * t);
            double side = hx < 0 ? -1 : 1;
            emit(lvl, x, y, z, red, x + hx * 0.07, y + 2.0 + hy * 0.07, z, side * 0.12, 0.02, 0);
            if (i % 6 == 0) emit(lvl, x, y, z, ParticleTypes.HEART, x + hx * 0.07, y + 2.0 + hy * 0.07, z, side * 0.1, 0.03, 0);
        }
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 2.0, z, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.3);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 0.8f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.8f, 0.5f);
        }
    }

    public static void gateway(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 1.2;
        for (int i = 0; i < 40; i++) {
            double a = (Math.PI * 2 * i) / 40.0;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.9, cy + Math.sin(a) * 1.5, z, 0, 0, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 0.9, cy + Math.sin(a) * 1.5, z, 0, 0, 0);
        }
        for (int i = 0; i < 40; i++) {
            double a = Math.random() * Math.PI * 2, r = Math.sqrt(Math.random());
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.9 * r, cy + Math.sin(a) * 1.5 * r, z, 0, 0.02, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.0f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 0.8f, 1.4f);
        }
    }

    public static void spring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.GREEN_DYE, Items.PINK_DYE, Items.YELLOW_DYE, Items.LIME_DYE};
        for (int i = 0; i < 48; i++) {
            double a = i * 0.4, h = i * 0.03, r = 0.5 + (i % 3) * 0.1;
            var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[i % dyes.length]);
            emit(lvl, x, y, z, opt, x + Math.cos(a) * r, y - 0.7 + h, z + Math.sin(a) * r, 0, 0.03, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + Math.cos(a) * r, y - 0.7 + h, z + Math.sin(a) * r, 0, 0.03, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.5f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.8f, 1.7f);
        }
    }

    public static void moonlight(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 1.2;
        for (int i = 0; i < 64; i++) {
            double a = (Math.PI * 2 * i) / 64.0;
            double ox = Math.cos(a) * 0.5, oy = Math.sin(a) * 0.5;
            double dxi = ox - 0.22;
            if (dxi * dxi + oy * oy >= 0.2025) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + ox, cy + oy, z, 0, 0.01, 0);
            double ix = 0.22 + Math.cos(a) * 0.45, iy = Math.sin(a) * 0.45;
            if (ix * ix + iy * iy < 0.25) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + ix, cy + iy, z, 0, 0.01, 0);
        }
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + (Math.random() - 0.5) * 1.6, cy + (Math.random() - 0.5) * 1.0, z + (Math.random() - 0.5) * 0.6, 0, 0.02, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.0f, 1.6f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.2f);
        }
    }

    public static void featherfire(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var feather = new ItemParticleOption(ParticleTypes.ITEM, Items.FEATHER);
        for (int i = 0; i < 40; i++) {
            double h = i * 0.04;
            for (int strand = 0; strand < 2; strand++) {
                double a = i * 0.45 + strand * Math.PI;
                double px = x + Math.cos(a) * 0.6, pz = z + Math.sin(a) * 0.6;
                emit(lvl, x, y, z, ParticleTypes.FLAME, px, y - 0.7 + h, pz, 0, 0.04, 0);
                if (i % 3 == 0) emit(lvl, x, y, z, feather, px, y - 0.7 + h, pz, 0, 0.03, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.FIRECHARGE_USE, 0.8f, 1.4f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.1f, 1.5f);
        }
    }

    public static void halo(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var gold = new ItemParticleOption(ParticleTypes.ITEM, Items.GOLD_NUGGET);
        double cy = y + 1.0;
        for (int i = 0; i < 36; i++) {
            double a = (Math.PI * 2 * i) / 36.0;
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(a) * 0.45, cy, z + Math.sin(a) * 0.45, 0, 0, 0);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.45, cy, z + Math.sin(a) * 0.45, 0, 0.01, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, gold, x + Math.cos(a) * 0.45, cy, z + Math.sin(a) * 0.45, 0, -0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.6f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.8f, 1.8f);
        }
    }

    public static void frostnova(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        for (int i = 0; i < 36; i++) {
            double a = (Math.PI * 2 * i) / 36.0;
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x, y - 0.8, z, Math.cos(a) * 0.5, 0.03, Math.sin(a) * 0.5);
        }
        for (int k = 0; k < 8; k++) {
            double a = (Math.PI * 2 * k) / 8.0;
            for (double h = 0; h <= 1.4; h += 0.2) {
                emit(lvl, x, y, z, ice, x + Math.cos(a) * 1.2, y - 1.0 + h, z + Math.sin(a) * 1.2, 0, 0.01, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 1.0f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.7f, 1.5f);
        }
    }

    public static void stormring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int k = 0; k < 6; k++) {
            double a = (Math.PI * 2 * k) / 6.0;
            LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl);
            b.setPos(x + Math.cos(a) * 3.0, y - 1.0, z + Math.sin(a) * 3.0);
            b.setVisualOnly(true);
            lvl.addEntity(b);
        }
        for (int i = 0; i < 36; i++) {
            double a = (Math.PI * 2 * i) / 36.0;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y - 0.8, z, Math.cos(a) * 0.8, 0.05, Math.sin(a) * 0.8);
        }
        if (sound) snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 1.0f, 1.0f);
    }

    public static void dome(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int lat = 0; lat <= 6; lat++) {
            double phi = (Math.PI / 2) * lat / 6.0;
            double py = y - 1.0 + Math.cos(phi) * 1.6, rr = Math.sin(phi) * 1.6;
            for (int lon = 0; lon < 24; lon++) {
                double th = (Math.PI * 2 * lon) / 24.0;
                double px = x + Math.cos(th) * rr, pz = z + Math.sin(th) * rr;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, 0, 0, 0);
                if ((lat + lon) % 3 == 0) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, px, py, pz, 0, 0.02, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.3f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.0f);
        }
    }

    public static void vortex(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 60; i++) {
            double t = i / 60.0, r = 1.6 * (1 - t), a = i * 0.6;
            double px = x + Math.cos(a) * r, py = y - 0.9 + t * 2.2, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, px, py, pz, -Math.cos(a) * 0.1, 0.1, -Math.sin(a) * 0.1);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ENCHANT, px, py, pz, 0, 0.1, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.1f, 0.8f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.9f, 1.0f);
        }
    }

    public static void leafburst(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var g1 = new ItemParticleOption(ParticleTypes.ITEM, Items.GREEN_DYE);
        var g2 = new ItemParticleOption(ParticleTypes.ITEM, Items.LIME_DYE);
        for (int i = 0; i < 14; i++) {
            emit(lvl, x, y, z, i % 2 == 0 ? g1 : g2, x, y, z, (Math.random() - 0.5) * 0.5, 0.05 + Math.random() * 0.2, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + (Math.random() - 0.5) * 0.5, y + Math.random() * 0.3, z + (Math.random() - 0.5) * 0.5, 0, 0.03, 0);
        }
        if (sound) snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 0.3f);
    }

    public static void neonslash(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var cyan = new ItemParticleOption(ParticleTypes.ITEM, Items.CYAN_DYE);
        var purple = new ItemParticleOption(ParticleTypes.ITEM, Items.PURPLE_DYE);
        for (int j = 0; j <= 12; j++) {
            double t = j / 12.0 * 2 - 1;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + t * 0.8, y + t * 0.5, z, 0, 0, 0);
            if (j % 2 == 0) emit(lvl, x, y, z, cyan, x + t * 0.8, y + t * 0.5, z, 0, 0, 0);
            if (j % 2 == 1) emit(lvl, x, y, z, purple, x + t * 0.8 + 0.12, y + t * 0.5 - 0.1, z, 0, 0, 0);
        }
        emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, 0, 0, 0);
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.9f, 0.5f);
    }

    public static void glitch(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int b = 0; b < 5; b++) {
            double bx = x + (Math.random() - 0.5) * 1.0, by = y + (Math.random() - 0.5) * 0.8, bz = z + (Math.random() - 0.5) * 1.0;
            for (int i = 0; i < 4; i++) {
                emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.PORTAL : ParticleTypes.ELECTRIC_SPARK, bx + (i % 2) * 0.12, by + (i / 2) * 0.12, bz, 0, 0, 0);
            }
        }
        for (int i = 0; i <= 8; i++) {
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x - 0.5 + i * 0.125, y + (Math.random() - 0.5) * 0.1, z, 0, 0, 0);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.8f, 0.4f);
    }

    public static void flare(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int k = 0; k < 8; k++) {
            double a = (Math.PI * 2 * k) / 8.0;
            for (int j = 1; j <= 4; j++) {
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * j * 0.15, y + Math.sin(a) * j * 0.15, z, Math.cos(a) * 0.05, Math.sin(a) * 0.05, 0);
            }
        }
        for (int i = 0; i < 4; i++) {
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y, z, (Math.random() - 0.5) * 0.1, (Math.random() - 0.5) * 0.1, (Math.random() - 0.5) * 0.1);
        }
        if (sound) snd(mc, SoundEvents.FIRECHARGE_USE, 1.8f, 0.3f);
    }
}
