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

public class HorrorFxA {

    public static void nightmare(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        for (int blink = 0; blink < 2; blink++) {
            for (int i = 0; i < 24; i++) {
                double a = Math.random() * Math.PI * 2, r = Math.random();
                emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y + 0.3 + Math.random() * 2.0, z + Math.sin(a) * r, (Math.random() - 0.5) * 0.03, 0.03, (Math.random() - 0.5) * 0.03);
            }
            for (int side = -1; side <= 1; side += 2) {
                for (int i = 0; i < 4; i++) {
                    emit(lvl, x, y, z, red, x + side * 0.22 + (Math.random() - 0.5) * 0.05, y + 1.7 + (Math.random() - 0.5) * 0.05, z + 0.3, 0, 0, 0);
                }
            }
        }
        if (sound) {
            snd(mc, SoundEvents.WITHER_SPAWN, 0.8f, 0.4f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.6f);
        }
    }

    public static void possession(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(40);
        for (int i = 0; i < 24; i++) {
            double a = i * 0.55, h = 0.3 + i * 0.11, r = 0.5 + 0.02 * i;
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * r, y + h, z + Math.sin(a) * r, 0, 0.02, 0);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + Math.cos(a) * r, y + h, z + Math.sin(a) * r, 0, 0.02, 0);
        }
        double top = y + 3.0;
        for (int i = 0; i < 24; i++) {
            double t = i / 24.0, a = i * 0.7, r = 1.1 * (1 - t);
            double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, px, top + 0.3 - t * 0.3, pz, -Math.cos(a) * 0.05, -0.02, -Math.sin(a) * 0.05);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, top + 0.3 - t * 0.3, pz, 0, 0, 0);
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, top, z, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.6f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 0.5f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.4f, 0.5f);
        }
    }

    public static void bloodmoon(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(45);
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        var blood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        double my = y + 5.0;
        for (int i = 0; i < 40; i++) {
            double a = (Math.PI * 2 * i) / 40.0;
            emit(lvl, x, y, z, red, x + Math.cos(a) * 0.9, my + Math.sin(a) * 0.9, z, 0, 0, 0);
        }
        for (int i = 0; i < 24; i++) {
            double a = Math.random() * Math.PI * 2, r = Math.sqrt(Math.random()) * 0.8;
            emit(lvl, x, y, z, red, x + Math.cos(a) * r, my + Math.sin(a) * r, z, 0, 0, 0);
        }
        for (int i = 0; i < 60; i++) {
            emit(lvl, x, y, z, blood, x + (Math.random() - 0.5) * 2.0, my - 0.3, z + (Math.random() - 0.5) * 2.0, 0, -0.4, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.WITHER_SPAWN, 0.8f, 0.5f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.6f, 0.4f);
        }
    }

    public static void bonehands(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(35);
        var bone = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BONE_BLOCK.defaultBlockState());
        for (int step = 0; step <= 8; step++) {
            for (int hnd = 0; hnd < 5; hnd++) {
                double a = (Math.PI * 2 * hnd) / 5.0;
                emit(lvl, x, y, z, bone, x + Math.cos(a) * 1.1, y + step * 0.15, z + Math.sin(a) * 1.1, 0, 0, 0);
            }
        }
        for (int j = 1; j <= 3; j++) {
            for (int hnd = 0; hnd < 5; hnd++) {
                double a = (Math.PI * 2 * hnd) / 5.0;
                for (int f = -2; f <= 2; f++) {
                    emit(lvl, x, y, z, bone, x + Math.cos(a) * 1.1 + f * 0.04 * j, y + 1.2 + j * 0.1, z + Math.sin(a) * 1.1 + f * 0.03 * j, 0, 0, 0);
                }
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, bone, x, y + 1.0, z, Math.cos(a) * 0.4, 0.2, Math.sin(a) * 0.4);
        }
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, (Math.random() - 0.5) * 0.2, 0.05, (Math.random() - 0.5) * 0.2);
        }
        if (sound) {
            snd(mc, SoundEvents.STONE_BREAK, 1.0f, 0.6f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.1f, 0.7f);
        }
    }

    public static void vampire(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(30);
        var blood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        int streams = 8;
        for (int j = 0; j <= 14; j++) {
            double u = 1 - j / 14.0;
            for (int s = 0; s < streams; s++) {
                double a = s * Math.PI * 2 / streams + (1 - u) * 2.5, r = 2.6 * u;
                double py = y + 0.4 + (0.9 - (s % 3) * 0.7) * u;
                emit(lvl, x, y, z, s % 2 == 0 ? blood : red, x + Math.cos(a) * r, py, z + Math.sin(a) * r, 0, 0, 0);
            }
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 0.4, z, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.5f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.5f, 0.5f);
        }
    }

    public static void infection(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(30);
        var dyes = new net.minecraft.world.item.Item[]{Items.GREEN_DYE, Items.LIME_DYE, Items.BLACK_DYE};
        for (int j = 0; j < 30; j++) {
            double r = 0.3 + j * 0.05;
            for (int k = 0; k < 3; k++) {
                double a = Math.random() * Math.PI * 2;
                var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[(j + k) % 3]);
                emit(lvl, x, y, z, opt, x + Math.cos(a) * r, y - 0.5 + Math.random() * 1.4, z + Math.sin(a) * r, Math.cos(a) * 0.02, 0.02, Math.sin(a) * 0.02);
            }
            if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + (Math.random() - 0.5) * r * 2, y + Math.random() * 1.2, z + (Math.random() - 0.5) * r * 2, 0, 0.03, 0);
            if (j % 5 == 0) emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + (Math.random() - 0.5) * r * 2, y + Math.random(), z + (Math.random() - 0.5) * r * 2, 0, 0.03, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 0.8f, 0.5f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.3f, 0.6f);
        }
    }

    public static void whispers(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(36);
        for (int j = 0; j < 30; j++) {
            for (int s = 0; s < 5; s++) {
                double a = j * 0.25 + s * Math.PI * 2 / 5.0, r = 1.2 - j * 0.01, h = -0.4 + s * 0.3 + j * 0.03;
                double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r;
                emit(lvl, x, y, z, ParticleTypes.SOUL, px, y + h, pz, 0, 0.01, 0);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, px, y + h, pz, 0, 0.01, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.4f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 0.7f, 0.4f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 0.5f, 0.6f);
        }
    }
}
