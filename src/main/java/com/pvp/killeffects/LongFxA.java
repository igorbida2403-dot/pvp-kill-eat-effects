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

public class LongFxA {

    public static void eventhorizon(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        double cy = y + 1.6;
        for (int j = 0; j < 50; j++) {
            double t = j / 50.0;
            for (int arm = 0; arm < 3; arm++) {
                double a = arm * Math.PI * 2 / 3.0 + t * 10, r = 2.2 * (1 - t) + 0.2;
                double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r;
                emit(lvl, x, y, z, ParticleTypes.PORTAL, px, cy + Math.sin(a * 0.5) * 0.1, pz, -Math.cos(a) * 0.1, 0, -Math.sin(a) * 0.1);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * r * 0.9, cy, z + Math.sin(a) * r * 0.9, 0, 0, 0);
            }
            if (j % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + (Math.random() - 0.5) * 2, cy + (Math.random() - 0.5) * 0.4, z + (Math.random() - 0.5) * 2, 0, 0, 0);
        }
        for (double h = 0; h <= 2.0; h += 0.2) {
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, cy + 0.2 + h, z, 0, 0.1, 0);
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, cy - 0.2 - h, z, 0, -0.1, 0);
        }
        for (int i = 0; i < 20; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, cy, z, (Math.random() - 0.5) * 0.8, (Math.random() - 0.5) * 0.8, (Math.random() - 0.5) * 0.8);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.6f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.6f, 0.5f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 0.6f);
        }
    }

    public static void meteorshower(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        double[] tx = new double[7], tz = new double[7];
        for (int m = 0; m < 7; m++) {
            double a = Math.random() * Math.PI * 2, r = 0.5 + Math.random() * 3.5;
            tx[m] = x + Math.cos(a) * r;
            tz[m] = z + Math.sin(a) * r;
        }
        for (int step = 0; step <= 40; step++) {
            for (int m = 0; m < 7; m++) {
                int l = step - m * 4;
                if (l < 0) continue;
                if (l <= 12) {
                    double f = l / 12.0;
                    double px = tx[m] + 5 * (1 - f), py = y + 10 * (1 - f), pz = tz[m] + 2 * (1 - f);
                    emit(lvl, x, y, z, ParticleTypes.FLAME, px, py, pz, 0, 0, 0);
                    if (l % 2 == 0) emit(lvl, x, y, z, ParticleTypes.LAVA, px, py, pz, 0, 0, 0);
                    if (l % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, px, py, pz, 0, 0.02, 0);
                } else if (l == 13) {
                    emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, tx[m], y + 0.3, tz[m], 0, 0, 0);
                    for (int i = 0; i < 10; i++) {
                        double a = (Math.PI * 2 * i) / 10.0;
                        emit(lvl, x, y, z, ParticleTypes.FLAME, tx[m], y + 0.3, tz[m], Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3);
                    }
                }
            }
        }
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.4f, 0.5f);
            snd(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.8f);
        }
    }

    public static void grave(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var stone = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.STONE.defaultBlockState());
        for (double h = 0; h <= 1.2; h += 0.1) {
            for (double w = -0.4; w <= 0.4; w += 0.1) {
                emit(lvl, x, y, z, stone, x + w, y + h, z, 0, 0, 0);
            }
        }
        for (int i = 0; i <= 8; i++) {
            double a = Math.PI * i / 8.0;
            emit(lvl, x, y, z, stone, x + Math.cos(a) * 0.4, y + 1.2 + Math.sin(a) * 0.25, z, 0, 0, 0);
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.FLAME, x + (i % 2 == 0 ? -0.7 : 0.7), y + 0.1 + (i / 2) * 0.1, z, 0, 0.01, 0);
        }
        for (int i = 0; i < 40; i++) {
            double a = i * 0.5, h = i * 0.05, r = 0.4 + i * 0.01;
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * r, y + 1.4 + h, z + Math.sin(a) * r, 0, 0.02, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + Math.cos(a) * r, y + 1.4 + h, z + Math.sin(a) * r, 0, 0.02, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.STONE_BREAK, 1.0f, 0.5f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.6f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.4f, 0.5f);
        }
    }

    private static void gate(ClientLevel lvl, double x, double y, double z, double cy, double s) {
        for (int i = 0; i < 28; i++) {
            double a = (Math.PI * 2 * i) / 28.0;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.9 * s, cy + Math.sin(a) * 1.5 * s, z, 0, 0, 0);
        }
    }

    public static void portalsummon(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        double cy = y + 1.2;
        for (int step = 1; step <= 12; step++) gate(lvl, x, y, z, cy, step / 12.0);
        for (int step = 0; step < 20; step++) {
            for (int k = 0; k < 6; k++) {
                double a = Math.random() * Math.PI * 2, r = Math.sqrt(Math.random());
                emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.9 * r, cy + Math.sin(a) * 1.5 * r, z, 0, 0.02, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + (Math.random() - 0.5) * 1.6, cy + (Math.random() - 0.5) * 2.6, z, 0, 0, 0);
        }
        for (int step = 0; step < 12; step++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + (Math.random() - 0.5) * 0.8, cy + (Math.random() - 0.5) * 1.4, z + step * 0.12, 0, 0, 0.12);
        }
        for (int step = 12; step >= 1; step--) gate(lvl, x, y, z, cy, step / 12.0);
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.0f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 0.8f, 1.4f);
        }
    }

    public static void phoenixflight(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        for (int j = 0; j <= 36; j++) {
            double t = j / 36.0, a = t * Math.PI * 3, r = 2.5 * (1 - t * 0.3);
            double hx = x + Math.cos(a) * r, hz = z + Math.sin(a) * r, py = y + 0.5 + t * 4.0;
            double perpx = -Math.sin(a), perpz = Math.cos(a);
            emit(lvl, x, y, z, ParticleTypes.FLAME, hx, py, hz, 0, 0, 0);
            for (int w = 1; w <= 3; w++) {
                emit(lvl, x, y, z, ParticleTypes.FLAME, hx + perpx * w * 0.25, py + 0.1 * w, hz + perpz * w * 0.25, 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.FLAME, hx - perpx * w * 0.25, py + 0.1 * w, hz - perpz * w * 0.25, 0, 0, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, hx, py - 0.2, hz, 0, 0.02, 0);
        }
        for (int j = 0; j <= 12; j++) {
            double f = j / 12.0;
            double py = y + 4.5 * (1 - f);
            emit(lvl, x, y, z, ParticleTypes.FLAME, x + 0.5 * (1 - f), py, z, 0, -0.05, 0);
            emit(lvl, x, y, z, ParticleTypes.FLAME, x - 0.3, py + 0.2, z, 0, -0.05, 0);
            emit(lvl, x, y, z, ParticleTypes.LAVA, x, py, z, 0, 0, 0);
        }
        emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x, y + 0.5, z, 0, 0, 0);
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y + 0.5, z, Math.cos(a) * 0.5, 0.15, Math.sin(a) * 0.5);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.5, z, Math.cos(a) * 0.4, 0.4, Math.sin(a) * 0.4);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.0f);
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.7f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.8f, 0.7f);
        }
    }

    public static void stormcloud(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        for (int i = 0; i < 30; i++) {
            double a = Math.random() * Math.PI * 2, r = Math.random() * 2.2;
            emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.CLOUD : ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y + 5.0, z + Math.sin(a) * r, 0, 0, 0);
        }
        for (int b = 0; b < 8; b++) {
            double px = x + (Math.random() - 0.5) * 4, pz = z + (Math.random() - 0.5) * 4;
            for (double h = 5; h >= 0; h -= 0.35) {
                px += (Math.random() - 0.5) * 0.4;
                pz += (Math.random() - 0.5) * 0.4;
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, y + h, pz, 0, 0, 0);
                if (((int) (h * 10)) % 7 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, px, y + h, pz, 0, 0, 0);
            }
            for (int i = 0; i < 8; i++) {
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, y + 0.2, pz, (Math.random() - 0.5) * 0.5, 0.2, (Math.random() - 0.5) * 0.5);
            }
            for (int i = 0; i < 4; i++) {
                double a = Math.random() * Math.PI * 2;
                emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * 2, y + 5.0, z + Math.sin(a) * 2, 0, 0, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.8f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.4f, 0.5f);
        }
    }
}
