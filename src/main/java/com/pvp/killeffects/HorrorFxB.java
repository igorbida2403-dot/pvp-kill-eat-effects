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

public class HorrorFxB {

    private static double cx() { return Math.cos(NewEffects.YAW); }
    private static double cz() { return Math.sin(NewEffects.YAW); }

    public static void demon(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(40);
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        double gy = y - 0.95;
        double[] vx = new double[5], vz = new double[5];
        for (int k = 0; k < 5; k++) {
            double a = -Math.PI / 2 + k * Math.PI * 2 / 5.0;
            vx[k] = x + Math.cos(a) * 1.8;
            vz[k] = z + Math.sin(a) * 1.8;
        }
        for (int i = 0; i < 48; i++) {
            double a = (Math.PI * 2 * i) / 48.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 1.8, gy, z + Math.sin(a) * 1.8, 0, 0.01, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, red, x + Math.cos(a) * 1.8, gy, z + Math.sin(a) * 1.8, 0, 0, 0);
        }
        for (int j = 0; j <= 10; j++) {
            double f = j / 10.0;
            for (int k = 0; k < 5; k++) {
                int n = (k + 2) % 5;
                emit(lvl, x, y, z, red, vx[k] + (vx[n] - vx[k]) * f, gy, vz[k] + (vz[n] - vz[k]) * f, 0, 0, 0);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.FLAME, vx[k] + (vx[n] - vx[k]) * f, gy, vz[k] + (vz[n] - vz[k]) * f, 0, 0.01, 0);
            }
        }
        for (double h = 0; h <= 2.4; h += 0.2) {
            for (int k = 0; k < 5; k++) {
                emit(lvl, x, y, z, ParticleTypes.FLAME, vx[k], gy + h, vz[k], 0, 0.05, 0);
                if (h > 1.0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, vx[k], gy + h, vz[k], 0, 0.04, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.WITHER_SPAWN, 0.8f, 0.5f);
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.2f, 0.5f);
            snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.6f, 0.7f);
        }
    }

    public static void scream(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(24);
        for (int step = 1; step <= 10; step++) {
            double r = step * 0.35;
            for (int i = 0; i < 28; i++) {
                double a = (Math.PI * 2 * i) / 28.0;
                emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * r, y - 0.7 + step * 0.05, z + Math.sin(a) * r, Math.cos(a) * 0.03, 0.02, Math.sin(a) * 0.03);
                if (step % 2 == 0 && i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y - 0.7 + step * 0.05, z + Math.sin(a) * r, 0, 0.02, 0);
            }
        }
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y, z, (Math.random() - 0.5) * 0.3, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.3);
        }
        if (sound) {
            snd(mc, SoundEvents.WITHER_SPAWN, 1.4f, 0.8f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.7f);
        }
    }

    public static void haunting(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(40);
        for (int i = 0; i < 60; i++) {
            for (int strand = 0; strand < 3; strand++) {
                double a = i * 0.35 + strand * Math.PI * 2 / 3.0, h = i * 0.075, r = 0.5 + 0.015 * i;
                double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r;
                emit(lvl, x, y, z, ParticleTypes.SOUL, px, y - 0.9 + h, pz, 0, 0.03, 0);
                if (i % 3 == 0 && strand == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, y - 0.9 + h, pz, 0, 0.03, 0);
            }
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y + 3.6, z, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.2, (Math.random() - 0.5) * 0.3);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.6f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.4f, 0.5f);
        }
    }

    public static void soulabsorb(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(40);
        var tot = new ItemParticleOption(ParticleTypes.ITEM, Items.TOTEM_OF_UNDYING);
        int streams = 10;
        double cy = y - 0.1;
        for (int j = 0; j <= 16; j++) {
            double u = 1 - j / 16.0;
            for (int s = 0; s < streams; s++) {
                double a = s * Math.PI * 2 / streams + (1 - u) * 2.4, r = 2.8 * u;
                double h0 = -0.6 + (s % 5) * 0.45;
                double px = x + Math.cos(a) * r, py = cy + h0 * u, pz = z + Math.sin(a) * r;
                emit(lvl, x, y, z, ParticleTypes.SOUL, px, py, pz, 0, 0, 0);
                if (s % 3 == 0) emit(lvl, x, y, z, tot, px, py, pz, 0, 0, 0);
                if (j % 2 == 0 && s % 2 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, px, py, pz, 0, 0, 0);
            }
        }
        for (int i = 0; i < 16; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, cy, z, (Math.random() - 0.5) * 0.9, (Math.random() - 0.5) * 0.9, (Math.random() - 0.5) * 0.9);
        }
        for (int i = 0; i < 12; i++) {
            double a = (Math.PI * 2 * i) / 12.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, cy, z, Math.cos(a) * 0.4, 0.05, Math.sin(a) * 0.4);
        }
        for (int i = 0; i < 4; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.6, cy + 0.4, z + (Math.random() - 0.5) * 0.6, 0, 0.08, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.4f, 0.8f);
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 0.7f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.1f);
        }
    }

    public static void totemsink(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(36);
        var tot = new ItemParticleOption(ParticleTypes.ITEM, Items.TOTEM_OF_UNDYING);
        double cy = y - 0.1;
        for (int j = 0; j <= 14; j++) {
            double u = 1 - j / 14.0, r = 2.4 * u;
            for (int k = 0; k < 3; k++) {
                double h = (k - 1) * 0.5 * u + (1 - u) * 0.5;
                for (int i = 0; i < 10; i++) {
                    double a = Math.PI * 2 * i / 10.0 + j * 0.3 * (k % 2 == 0 ? 1 : -1);
                    double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r;
                    emit(lvl, x, y, z, tot, px, cy + h, pz, 0, 0, 0);
                    if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, px, cy + h, pz, 0, 0.02, 0);
                }
            }
        }
        for (int i = 0; i < 18; i++) {
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, cy, z, (Math.random() - 0.5) * 0.8, (Math.random() - 0.5) * 0.8, (Math.random() - 0.5) * 0.8);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.8f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.3f);
        }
    }

    public static void claws(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        var blood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        for (int j = 0; j <= 8; j++) {
            double t = j / 8.0 * 2 - 1;
            for (int l = -1; l <= 1; l++) {
                emit(lvl, x, y, z, red, x + t * 0.7 + l * 0.2, y + t * 0.7, z, 0, 0, 0);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.CRIT, x + t * 0.7 + l * 0.2, y + t * 0.7, z, 0, 0, 0);
            }
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, blood, x + (Math.random() - 0.5) * 0.6, y, z + (Math.random() - 0.5) * 0.3, 0, -0.1, 0);
        }
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.3f, 0.5f);
    }

    public static void bleed(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var blood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        for (int i = 0; i < 16; i++) {
            emit(lvl, x, y, z, blood, x, y, z, (Math.random() - 0.5) * 0.5, Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, blood, x + (Math.random() - 0.5) * 0.4, y - i * 0.05, z, 0, -0.12, 0);
        }
        if (sound) snd(mc, SoundEvents.STONE_BREAK, 1.2f, 0.4f);
    }

    public static void rot(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var green = new ItemParticleOption(ParticleTypes.ITEM, Items.GREEN_DYE);
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + (Math.random() - 0.5) * 0.5, y, z + (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.05, 0.05, (Math.random() - 0.5) * 0.05);
        }
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, green, x, y, z, (Math.random() - 0.5) * 0.3, Math.random() * 0.2, (Math.random() - 0.5) * 0.3);
        }
        for (int i = 0; i < 3; i++) {
            emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x, y, z, 0, 0.04, 0);
        }
        if (sound) snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.4f);
    }

    public static void bite(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var bone = new ItemParticleOption(ParticleTypes.ITEM, Items.BONE);
        var blood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        for (int j = 0; j <= 10; j++) {
            double gap = 0.6 * (1 - j / 10.0);
            for (int i = -3; i <= 3; i++) {
                emit(lvl, x, y, z, bone, x + i * 0.16, y + gap + Math.abs(i) * 0.04, z, 0, 0, 0);
                emit(lvl, x, y, z, bone, x + i * 0.16, y - gap - Math.abs(i) * 0.04, z, 0, 0, 0);
            }
        }
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5);
            emit(lvl, x, y, z, blood, x, y, z, (Math.random() - 0.5) * 0.4, Math.random() * 0.3, (Math.random() - 0.5) * 0.4);
        }
        if (sound) {
            snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.8f, 0.6f);
            snd(mc, SoundEvents.STONE_BREAK, 1.0f, 0.5f);
        }
    }

    public static void bonewall(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var bone = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BONE_BLOCK.defaultBlockState());
        var boneItem = new ItemParticleOption(ParticleTypes.ITEM, Items.BONE);
        for (int gy = -1; gy <= 2; gy++) {
            for (int gx = -2; gx <= 2; gx++) {
                double u = gx * 0.28, v = gy * 0.3 - 0.1;
                emit(lvl, x, y, z, bone, x + cx() * u, y + v, z + cz() * u, 0, 0, 0);
                if ((gx + gy) % 2 == 0) emit(lvl, x, y, z, boneItem, x + cx() * u, y + v, z + cz() * u, 0, 0.01, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.STONE_BREAK, 0.8f, 1.0f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.6f);
        }
    }

    public static void curseshield(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int ring = 1; ring <= 3; ring++) {
            for (int i = 0; i < 10 + ring * 6; i++) {
                double a = (Math.PI * 2 * i) / (10.0 + ring * 6), u = Math.cos(a) * ring * 0.35, v = Math.sin(a) * ring * 0.35;
                emit(lvl, x, y, z, ring % 2 == 0 ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.WITCH, x + cx() * u, y + v, z + cz() * u, 0, 0, 0);
            }
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y, z, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.2f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.8f);
        }
    }
}
