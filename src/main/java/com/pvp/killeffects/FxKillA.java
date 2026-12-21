package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxKillA {
    public static void abyssgrab(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(130);
        var deep = blk(Blocks.DEEPSLATE);
        var dirt = blk(Blocks.COARSE_DIRT);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        var fire = ParticleTypes.SOUL_FIRE_FLAME;
        var smoke = ParticleTypes.LARGE_SMOKE;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.minY = y;
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.5f, 1.0f);
        for (int step = 1; step <= 12; step++) {
            for (int k = 0; k < 7; k++) {
                double a = k * Math.PI * 2 / 7.0 + Math.sin(k * 3.1) * 0.25, r = step * 0.22;
                emit(lvl, x, y, z, deep, x + Math.cos(a) * r, y + 0.05, z + Math.sin(a) * r, 0, 0.02, 0);
                if (step % 2 == 0) emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * r, y + 0.1, z + Math.sin(a) * r, 0, 0.03, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.STONE_BREAK, 0.6f, 1.0f);
        for (int step = 0; step <= 12; step++) {
            double h = step * 0.1;
            for (int side = -1; side <= 1; side += 2) {
                for (int i = 0; i < 6; i++) {
                    double a = Math.PI * 2 * i / 6.0;
                    c.p(i % 2 == 0 ? smoke : fire, side * 0.9 + Math.cos(a) * 0.12, h, Math.sin(a) * 0.12);
                }
                if (step >= 6) hand(c, side * 0.9, h + 0.25, 0.9, side * 0.3, 1.0, 0.1, fire, red);
            }
        }
        if (sound) Timeline.sound(mc, Sfx.GROWL, 0.7f, 1.0f);
        for (int step = 0; step <= 28; step++) {
            double grip = Math.min(1.0, step / 8.0), pull = step <= 8 ? 0 : (step - 8) * 0.1;
            figure(c, 0, -pull, 1.0, 0.9, Math.sin(step * 1.4) * 0.8, white);
            for (int side = -1; side <= 1; side += 2) {
                double hu = side * (0.9 - 0.62 * grip);
                hand(c, hu, 1.1 - pull, 0.9, side * 0.3, 1.0 - 0.6 * grip, grip, fire, red);
                c.line(smoke, side * 0.9, 0, hu, 0.85 - pull, 6, 0);
            }
            if (step > 8) {
                for (int i = 0; i < 4; i++) emit(lvl, x, y, z, dirt, x + (Math.random() - 0.5) * 1.6, y + 0.1, z + (Math.random() - 0.5) * 1.6, (Math.random() - 0.5) * 0.2, 0.2, (Math.random() - 0.5) * 0.2);
            }
        }
        for (int step = 0; step < 8; step++) {
            for (int i = 0; i < 8; i++) {
                double a = Math.random() * Math.PI * 2, d = Math.sqrt(Math.random()) * 0.9;
                emit(lvl, x, y, z, smoke, x + Math.cos(a) * d, y + 0.1, z + Math.sin(a) * d, 0, 0.02, 0);
            }
            if (step % 3 == 0) {
                for (int e = 0; e < 3; e++) {
                    c.p(red, (e - 1) * 0.5 - 0.1, 0.2 + e * 0.05, 0.05);
                    c.p(red, (e - 1) * 0.5 + 0.1, 0.2 + e * 0.05, 0.05);
                }
            }
        }
        for (int step = 0; step <= 8; step++) {
            skull(c, 0, 0.5 + step * 0.14, 0.4 + step * 0.25, step / 8.0, white, red);
        }
        if (sound) {
            Timeline.sound(mc, Sfx.SCREAM, 1.0f, 1.0f);
            Timeline.sound(mc, Sfx.ROAR, 0.8f, 0.8f);
        }
        for (int i = 0; i < 48; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, i % 2 == 0 ? smoke : fire, x, y + 1.4, z, Math.cos(a) * 0.5, Math.random() * 0.4, Math.sin(a) * 0.5);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 1.4, z, Math.cos(a) * 0.7, Math.random() * 0.3, Math.sin(a) * 0.7);
        }
    }

    public static void skyabduct(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(140);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        var black = it(Items.BLACK_DYE);
        var feather = it(Items.FEATHER);
        var fire = ParticleTypes.SOUL_FIRE_FLAME;
        var smoke = ParticleTypes.LARGE_SMOKE;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.minY = y - 0.01;
        if (sound) Timeline.sound(mc, Sfx.GROWL, 1.1f, 0.8f);
        for (int step = 0; step <= 26; step++) {
            double t = step / 26.0, mu = -9 + 9 * t, mv = 0.9 + 5.5 * (1 - t) * (1 - t);
            c.w0 = 0.6;
            demon(c, mu, mv, 1.3, Math.sin(step * 1.1), smoke, fire, black, red);
            c.w0 = 0;
            figure(c, 0, 0, 1.0, 0.7, Math.sin(step * 0.9) * 0.6, white);
        }
        for (int step = 0; step < 8; step++) {
            c.w0 = 0.6;
            demon(c, 0, 0.9, 1.3, Math.sin(step * 1.3), smoke, fire, black, red);
            c.w0 = 0;
            figure(c, 0, 0, 1.0, 1.0, Math.sin(step * 2.2), white);
            if (step == 4) {
                for (int i = 0; i < 16; i++) c.pv(ParticleTypes.CRIT, 0, 1.0, 0.3, (Math.random() - 0.5) * 0.6, Math.random() * 0.4, 0);
            }
        }
        for (int step = 0; step <= 46; step++) {
            double t = step / 46.0, mu = Math.sin(t * 5) * 0.8 + 3.0 * t, mv = 0.9 + 12 * t, s = 1.3 - 0.75 * t;
            c.w0 = 0.6;
            demon(c, mu, mv, s, Math.sin(step * 1.5), smoke, fire, black, red);
            c.w0 = 0;
            figure(c, mu, mv - 1.04 * s, s * 0.8, 1.0, Math.sin(step * 0.8), white);
            c.pv(feather, mu, mv - 0.3, 0.3, (Math.random() - 0.5) * 0.1, -0.12, 0);
            c.pv(smoke, mu, mv - 0.5, 0.4, 0, 0.02, 0);
        }
        if (sound) Timeline.sound(mc, Sfx.SCREAM, 0.7f, 0.6f);
        for (int i = 0; i < 24; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * 0.5, y + 0.2, z + Math.sin(a) * 0.5, Math.cos(a) * 0.15, 0.05, Math.sin(a) * 0.15);
        }
    }

    public static void jumpscare(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        var fire = ParticleTypes.SOUL_FIRE_FLAME;
        var smoke = ParticleTypes.LARGE_SMOKE;
        Canvas c = Canvas.at(lvl, x, y, z, x, y + 1.4, z);
        for (int step = 0; step < 10; step++) {
            double r = 2.6 - step * 0.18;
            for (int i = 0; i < 10; i++) {
                double a = Math.random() * Math.PI * 2;
                emit(lvl, x, y, z, smoke, x + Math.cos(a) * r, y + 0.3 + Math.random() * 2.2, z + Math.sin(a) * r, -Math.cos(a) * 0.03, 0, -Math.sin(a) * 0.03);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.5f, 1.0f);
        for (int step = 0; step < 6; step++) {
            if (step % 2 == 0) {
                c.w0 = -4;
                c.p(red, -0.35, 0, 0);
                c.p(red, 0.35, 0, 0);
            }
        }
        for (int step = 0; step <= 30; step++) {
            double t = step / 30.0, e = t * t;
            c.w0 = -5 + 5.4 * e;
            skull(c, 0, 0, 0.5 + 2.4 * e, t > 0.8 ? 0.6 + 0.4 * Math.sin(step * 2.0) : t * 0.6, white, red);
        }
        c.w0 = 0.4;
        if (sound) {
            Timeline.sound(mc, Sfx.SCREAM, 1.2f, 1.0f);
            Timeline.sound(mc, Sfx.GHAST, 1.0f, 0.9f);
        }
        for (int step = 0; step < 6; step++) {
            skull(c, 0, 0, 2.9 + step * 0.05, 0.6 + 0.4 * Math.sin(step * 3.0), white, red);
        }
        for (int i = 0; i < 70; i++) {
            double a = Math.random() * Math.PI * 2;
            c.pv(i % 3 == 0 ? red : (i % 3 == 1 ? smoke : fire), Math.cos(a) * 0.6, Math.sin(a) * 0.6, 0.5, Math.cos(a) * 0.4, Math.sin(a) * 0.4, 0.2);
        }
    }

    public static void tentacles(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var purple = it(Items.PURPLE_DYE);
        var white = it(Items.WHITE_DYE);
        var fire = ParticleTypes.SOUL_FIRE_FLAME;
        var smoke = ParticleTypes.LARGE_SMOKE;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.minY = y;
        int n = 6;
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.6f, 1.0f);
        for (int step = 0; step <= 30; step++) {
            for (int k = 0; k < n; k++) {
                double a0 = k * Math.PI * 2 / n;
                int from = Math.max(0, step * 2 - 6);
                for (int j = from; j <= Math.min(step * 2, 44); j++) {
                    double h = j * 0.05, r = 2.0 - 1.65 * Math.min(1.0, j / 30.0) + Math.sin(j * 0.5 + k) * 0.1, a = a0 + j * 0.16;
                    double px = x + Math.cos(a) * r, pz = z + Math.sin(a) * r;
                    emit(lvl, x, y, z, j % 2 == 0 ? purple : smoke, px, y + h, pz, 0, 0.01, 0);
                    if (j % 5 == 0) emit(lvl, x, y, z, fire, px, y + h, pz, 0, 0.01, 0);
                }
            }
            double sink = step > 20 ? (step - 20) * 0.15 : 0;
            figure(c, 0, -sink, 1.0, 0.8, Math.sin(step * 1.6), white);
            if (step >= 12 && step <= 20) {
                for (int i = 0; i < 4; i++) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 0.9, z, (Math.random() - 0.5) * 0.5, Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
            }
        }
        if (sound) Timeline.sound(mc, Sfx.GROWL, 0.6f, 0.9f);
        for (int i = 0; i < 40; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, i % 2 == 0 ? smoke : purple, x, y + 0.3, z, Math.cos(a) * 0.4, 0.2, Math.sin(a) * 0.4);
        }
    }
}
