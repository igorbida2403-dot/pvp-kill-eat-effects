package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

public class NewEffects {
    private static void snd(Minecraft mc, SoundEvent s, float v, float p) {
        mc.getSoundManager().play(SimpleSoundInstance.forUI(s, v, p));
    }

    public static void meteor(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (double h = 0; h <= 14; h += 0.5) {
            double px = x + h * 0.3, py = y + h, pz = z + h * 0.15;
            lvl.addAlwaysVisibleParticle(ParticleTypes.LAVA, px, py, pz, 0, 0, 0);
            lvl.addAlwaysVisibleParticle(ParticleTypes.FLAME, px, py, pz, 0, 0.02, 0);
            lvl.addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE, px, py, pz, 0, 0.03, 0);
        }
        lvl.addAlwaysVisibleParticle(ParticleTypes.EXPLOSION_EMITTER, x, y + 0.5, z, 0, 0, 0);
        for (int i = 0; i < 40; i++) {
            double a = (Math.PI * 2 * i) / 40.0;
            lvl.addAlwaysVisibleParticle(ParticleTypes.FLAME, x, y + 0.3, z, Math.cos(a) * 0.5, 0.3, Math.sin(a) * 0.5);
            lvl.addAlwaysVisibleParticle(ParticleTypes.CRIT, x, y + 0.5, z, Math.cos(a) * 0.8, 0.5, Math.sin(a) * 0.8);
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
            lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, x + Math.cos(a) * 0.6, y + i * 0.04, z + Math.sin(a) * 0.6, 0, 0.4, 0);
            if (i % 3 == 0) lvl.addAlwaysVisibleParticle(rack, x, y + 0.3, z, (Math.random() - 0.5) * 0.7, 0.3 + Math.random() * 0.6, (Math.random() - 0.5) * 0.7);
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
                lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x + c[0], y + h, z + c[1], 0, 0, 0);
                lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, x + c[0], y + h, z + c[1], 0, 0, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x + Math.cos(a) * 1.1, y + 2.5, z + Math.sin(a) * 1.1, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.4f, 1.2f);
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 1.0f);
        }
    }

    public static void crystal(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        lvl.addAlwaysVisibleParticle(ParticleTypes.EXPLOSION_EMITTER, x, y - 0.5, z, 0, 0, 0);
        for (int i = 0; i < 48; i++) {
            double a = (Math.PI * 2 * i) / 48.0;
            lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x, y - 0.5, z, Math.cos(a) * 0.9, 0.05, Math.sin(a) * 0.9);
            lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, x, y, z, Math.cos(a) * 1.1, 0.15, Math.sin(a) * 1.1);
            if (i % 2 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.6, 0.4, Math.sin(a) * 0.6);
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
                lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, px, y + ry, pz, 0, 0, 0);
                if ((lat + lon) % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.ENCHANT, px, y + ry, pz, 0, 0.1, 0);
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
            lvl.addAlwaysVisibleParticle(ParticleTypes.CLOUD, x + (Math.random() - 0.5) * 0.8, y + 1.2, z + (Math.random() - 0.5) * 0.8, 0, 0, 0);
        }
        for (int i = 0; i < 35; i++) {
            double ox = (Math.random() - 0.5) * 0.9, oz = (Math.random() - 0.5) * 0.9;
            lvl.addAlwaysVisibleParticle(nugget, x + ox, y + 1.1, z + oz, 0, -0.1, 0);
            if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x + ox, y + 1.1, z + oz, 0, -0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.4f, 1.6f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.8f, 1.8f);
        }
    }

    public static void music(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 20; i++) {
            double a = (Math.PI * 2 * i) / 20.0;
            lvl.addAlwaysVisibleParticle(ParticleTypes.NOTE, x + Math.cos(a) * 0.8, y + 0.2 + (i % 4) * 0.25, z + Math.sin(a) * 0.8, Math.random(), 0, 0);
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
            lvl.addAlwaysVisibleParticle(ParticleTypes.CLOUD, px, py, pz, -Math.sin(a) * 0.15, 0.1, Math.cos(a) * 0.15);
            if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE, px, py, pz, 0, 0.05, 0);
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
                lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x + wx, wy, z - 0.3, 0, 0.01, 0);
                if (i % 2 == 0) lvl.addAlwaysVisibleParticle(feather, x + wx, wy, z - 0.3, side * 0.02, -0.03, 0);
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
            lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, px, py, pz, (x - px) * 0.12, (cy - py) * 0.12, (z - pz) * 0.12);
            if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE, px, py, pz, (x - px) * 0.1, (cy - py) * 0.1, (z - pz) * 0.1);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x, cy, z, Math.cos(a) * 0.5, (Math.random() - 0.5) * 0.4, Math.sin(a) * 0.5);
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
                lvl.addAlwaysVisibleParticle(opt, x + Math.cos(a) * r, y + 0.4 + Math.sin(a) * r, z, 0, 0, 0);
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
            lvl.addAlwaysVisibleParticle(i % 2 == 0 ? sugar : honey, x, y + 0.6, z, (Math.random() - 0.5) * 0.7, 0.15 + Math.random() * 0.3, (Math.random() - 0.5) * 0.7);
            if (i % 6 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.8, y + 0.8, z + (Math.random() - 0.5) * 0.8, 0, 0.06, 0);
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
            lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, px, y + 0.2 + (i % 4) * 0.3, pz, -Math.sin(a) * 0.1, 0.03, Math.cos(a) * 0.1);
            if (i % 4 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, px, y, pz, 0, 0.1, 0);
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
            lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.7, 0.3, Math.sin(a) * 0.7);
        }
        if (sound) snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.8f, 1.2f);
    }

    public static void ghost(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 50; i++) {
            double a = i * 0.5, h = i * 0.04, r = 0.5 + h * 0.15;
            double px = x + Math.cos(a) * r, py = y - 0.8 + h, pz = z + Math.sin(a) * r;
            lvl.addAlwaysVisibleParticle(ParticleTypes.SOUL, px, py, pz, 0, 0.05, 0);
            if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.SOUL_FIRE_FLAME, px, py, pz, 0, 0.04, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.8f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 0.6f);
        }
    }
}
