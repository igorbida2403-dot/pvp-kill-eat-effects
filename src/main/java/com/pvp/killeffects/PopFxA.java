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

public class PopFxA {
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
}
