package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxKillC {
    private static void cloak(Canvas c, double u0, double s, net.minecraft.core.particles.ParticleOptions body, net.minecraft.core.particles.ParticleOptions smoke, net.minecraft.core.particles.ParticleOptions eye) {
        c.line(body, u0 - 0.5 * s, 0, u0, 1.5 * s, 7, 0);
        c.line(body, u0 + 0.5 * s, 0, u0, 1.5 * s, 7, 0);
        for (int i = 1; i <= 6; i++) {
            double f = i / 7.0;
            c.line(smoke, u0 - 0.5 * s * (1 - f), 1.5 * s * f, u0 + 0.5 * s * (1 - f), 1.5 * s * f, 3, 0);
        }
        c.circle(body, u0, 1.7 * s, 0.2 * s, 8, 0);
        c.p(eye, u0 - 0.07 * s, 1.72 * s, 0.05);
        c.p(eye, u0 + 0.07 * s, 1.72 * s, 0.05);
    }

    public static void reaperscythe(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var black = it(Items.BLACK_DYE);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        var smoke = ParticleTypes.LARGE_SMOKE;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.6f, 0.8f);
        for (int step = 0; step <= 16; step++) {
            c.w0 = -0.7;
            cloak(c, 1.5, 1.0, black, smoke, red);
            c.w0 = 0;
            figure(c, -0.4, 0, 1.0, 0.7, 0, white);
        }
        if (sound) Timeline.sound(mc, Sfx.GROWL, 0.8f, 0.9f);
        for (int step = 0; step <= 12; step++) {
            double ang = 0.9 + 2.7 * step / 12.0, pu = 1.2, pv = 1.3;
            double tu = pu + Math.cos(ang) * 2.3, tv = pv + Math.sin(ang) * 2.3;
            c.w0 = -0.7;
            cloak(c, 1.5, 1.0, black, smoke, red);
            c.line(it(Items.BROWN_DYE), pu, pv, tu, tv, 10, 0);
            for (int i = 0; i <= 7; i++) {
                double b = ang + 1.6 - i * 0.12, r = 0.9 * (i / 7.0);
                c.p(ParticleTypes.END_ROD, tu + Math.cos(b) * r, tv + Math.sin(b) * r, 0);
                if (i % 2 == 0) c.p(ParticleTypes.ELECTRIC_SPARK, tu + Math.cos(b) * r, tv + Math.sin(b) * r, 0.02);
            }
            c.w0 = 0;
            figure(c, -0.4, 0, 1.0, 0.7, 0, white);
        }
        for (int i = 0; i < 24; i++) c.pv(ParticleTypes.CRIT, -0.4, 1.0, 0.1, (Math.random() - 0.5) * 0.8, (Math.random() - 0.5) * 0.8, 0.1);
        if (sound) Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.6f, 1.0f);
        for (int step = 0; step <= 30; step++) {
            double t = step / 30.0, su = -0.4 + 1.8 * t + Math.sin(step * 0.5) * 0.2 * (1 - t), sv = 0.5 + 0.9 * t + step * 0.02;
            c.w0 = 0;
            figure(c, su, sv - 0.4, 0.5 * (1 - t * 0.5), 1.0, Math.sin(step * 0.8), ParticleTypes.SOUL);
            c.pv(ParticleTypes.SOUL_FIRE_FLAME, su, sv, 0, 0, 0.04, 0);
            c.w0 = -0.7;
            cloak(c, 1.5, 1.0, black, smoke, red);
        }
        c.w0 = -0.7;
        for (int step = 1; step <= 10; step++) {
            double r = 1.2 * (1 - step / 10.0);
            for (int i = 0; i < 12; i++) {
                double a = Math.PI * 2 * i / 12.0 + step * 0.5;
                c.p(ParticleTypes.PORTAL, 1.5 + Math.cos(a) * r, 0.9 + Math.sin(a) * r * 1.4, 0);
            }
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.WITHER_SPAWN, 0.5f, 0.7f);
            Timeline.sound(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 0.8f);
        }
    }

    public static void meteorstrike(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var rock = blk(Blocks.DEEPSLATE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 0.6f);
        for (int step = 0; step <= 30; step++) {
            double t = step / 30.0, u = -9 + 9 * t, v = 15 - 15 * t * t;
            c.disc(ParticleTypes.FLAME, u, v, 0.9, 10, 0);
            c.disc(ParticleTypes.LAVA, u, v, 0.6, 3, 0);
            c.p(ParticleTypes.END_ROD, u, v, 0.05);
            for (int k = 1; k <= 10; k++) {
                double tt = Math.max(0, t - k * 0.02);
                c.p(k % 2 == 0 ? ParticleTypes.LARGE_SMOKE : ParticleTypes.FLAME, -9 + 9 * tt, 15 - 15 * tt * tt, 0);
            }
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 1.0f);
            Timeline.sound(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.9f, 0.6f);
        }
        emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x, y + 0.5, z, 0, 0, 0);
        for (int step = 1; step <= 12; step++) {
            for (int i = 0; i < 22; i++) {
                double a = Math.PI * 2 * i / 22.0;
                emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.FLAME : ParticleTypes.CRIT, x + Math.cos(a) * step * 0.4, y + 0.1, z + Math.sin(a) * step * 0.4, 0, 0.05, 0);
            }
            for (int i = 0; i < 4; i++) emit(lvl, x, y, z, rock, x, y + 0.3, z, (Math.random() - 0.5) * 0.8, 0.3 + Math.random() * 0.5, (Math.random() - 0.5) * 0.8);
        }
        for (int step = 0; step <= 24; step++) {
            double h = step * 0.25, r = 0.3 + step * 0.05;
            for (int i = 0; i < 6; i++) {
                double a = step * 0.5 + Math.PI * 2 * i / 6.0;
                emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y + h, z + Math.sin(a) * r, 0, 0.05, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.FLAME, x + (Math.random() - 0.5) * r, y + h * 0.7, z + (Math.random() - 0.5) * r, 0, 0.08, 0);
            for (int i = 0; i < 6; i++) {
                double a = Math.random() * Math.PI * 2;
                emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 2.6, y + 0.1, z + Math.sin(a) * 2.6, 0, 0.05, 0);
            }
        }
    }

    public static void dragonfire(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var red = it(Items.RED_DYE);
        var black = it(Items.BLACK_DYE);
        var orange = it(Items.ORANGE_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.minY = y - 0.01;
        if (sound) Timeline.sound(mc, Sfx.GROWL, 1.0f, 1.0f);
        for (int step = 0; step <= 44; step++) {
            double t = step / 44.0, du = -9 + 17 * t, dv = 5.5 + Math.sin(t * 6) * 0.3, s = 2.0;
            c.w0 = 0.8;
            demon(c, du, dv, s, Math.sin(step * 0.9), ParticleTypes.FLAME, orange, black, red);
            c.w0 = 0;
            if (du > -4.5 && du < 2.0) {
                double mu = du + 0.9, mv = dv + 1.7;
                for (int k = 0; k < 10; k++) {
                    double f = k / 9.0, u = mu + (0 - mu) * f + (Math.random() - 0.5) * 0.5 * f, v = mv + (0.3 - mv) * f + (Math.random() - 0.5) * 0.4 * f;
                    c.pv(k % 3 == 0 ? ParticleTypes.LAVA : ParticleTypes.FLAME, u, v, 0.4, 0, -0.02, 0);
                }
                for (int i = 0; i < 6; i++) {
                    double a = Math.random() * Math.PI * 2, d = Math.random() * (0.3 + t * 1.2);
                    emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * d, y + 0.1, z + Math.sin(a) * d, 0, 0.05, 0);
                }
                if (sound && step % 8 == 0) Timeline.sound(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.7f);
            }
        }
        for (int step = 0; step < 14; step++) {
            for (int i = 0; i < 8; i++) {
                double a = Math.random() * Math.PI * 2, d = Math.random() * 1.4;
                emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.FLAME : ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * d, y + 0.1, z + Math.sin(a) * d, 0, 0.08, 0);
            }
        }
        if (sound) Timeline.sound(mc, Sfx.ROAR, 0.6f, 0.7f);
    }

    public static void soulharvest(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var white = it(Items.WHITE_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        int n = 14;
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.8f, 0.9f);
        for (int step = 0; step <= 36; step++) {
            if (step < 14) figure(c, 0, 0, 1.0, 0.6, Math.sin(step), white);
            for (int k = 0; k < n; k++) {
                double t = Math.min(1.0, Math.max(0.0, (step - k * 1.5) / 16.0));
                if (t <= 0 || t >= 1) continue;
                double a = k * 2.4 + t * 6, r = 0.7 * (1 - t) + 0.1;
                c.p(ParticleTypes.SOUL, Math.cos(a) * r, 0.9 + t * 2.3, Math.sin(a) * r);
                c.p(ParticleTypes.SOUL_FIRE_FLAME, Math.cos(a) * r * 0.8, 0.9 + t * 2.3, Math.sin(a) * r * 0.8);
            }
            if (step > 18) c.disc(ParticleTypes.SOUL_FIRE_FLAME, 0, 3.2, 0.12 + (step - 18) * 0.02, 6, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 0.9f, 0.6f);
        for (int step = 0; step <= 28; step++) {
            double t = step / 28.0, u = 4.0 * t, v = 3.2 + Math.sin(t * Math.PI) * 1.5 + t * 2.0, r = 0.4 * (1 - t * 0.7);
            c.disc(ParticleTypes.SOUL_FIRE_FLAME, u, v, r, 6, 0);
            c.disc(ParticleTypes.END_ROD, u, v, r * 0.5, 3, 0.05);
            c.pv(ParticleTypes.SOUL, u - 0.3, v, 0, -0.04, -0.02, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 0.9f, 0.6f);
        for (int i = 0; i < 20; i++) c.pv(ParticleTypes.END_ROD, 4.0, 5.2, 0, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3, 0);
    }
}
