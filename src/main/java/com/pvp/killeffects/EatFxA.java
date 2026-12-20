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

public class EatFxA {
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
}
