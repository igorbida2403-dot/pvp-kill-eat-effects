package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxEatB {
    private static void ghost(Canvas c, double u0, double v0, double s, net.minecraft.core.particles.ParticleOptions p, net.minecraft.core.particles.ParticleOptions eye, double wave) {
        for (int i = 0; i <= 10; i++) {
            double a = Math.PI * i / 10.0;
            c.p(p, u0 + Math.cos(a) * 0.3 * s, v0 + 0.3 * s + Math.sin(a) * 0.3 * s, 0);
        }
        c.line(p, u0 - 0.3 * s, v0 + 0.3 * s, u0 - 0.3 * s, v0 - 0.1 * s, 3, 0);
        c.line(p, u0 + 0.3 * s, v0 + 0.3 * s, u0 + 0.3 * s, v0 - 0.1 * s, 3, 0);
        for (int i = 0; i < 6; i++) {
            c.p(p, u0 - 0.3 * s + i * 0.12 * s, v0 - 0.1 * s + (i % 2 == 0 ? -0.08 : 0.04) * s + Math.sin(wave + i) * 0.03 * s, 0);
        }
        c.p(eye, u0 - 0.1 * s, v0 + 0.35 * s, 0.03);
        c.p(eye, u0 + 0.1 * s, v0 + 0.35 * s, 0.03);
        c.line(eye, u0 - 0.05 * s, v0 + 0.15 * s, u0 + 0.05 * s, v0 + 0.15 * s, 1, 0.03);
    }

    public static void ghostparty(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var white = it(Items.WHITE_DYE);
        var eye = it(Items.BLACK_DYE);
        int n = 6;
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.8f, 1.2f);
        for (int step = 0; step <= 64; step++) {
            double fade = step > 50 ? (step - 50) / 14.0 : 0;
            for (int k = 0; k < n; k++) {
                double a = step * 0.07 + k * Math.PI * 2 / n, r = 1.7 - fade * 1.2;
                double gx = x + Math.cos(a) * r, gz = z + Math.sin(a) * r, gy = y - 0.6 + Math.sin(step * 0.15 + k) * 0.25 + fade * 1.5;
                Canvas c = Canvas.toward(lvl, x, y, z, gx, gy, gz, x, z);
                ghost(c, 0, 0, 1.2 * (1 - fade * 0.8), white, eye, step * 0.4);
                if (step % 3 == 0) c.pv(ParticleTypes.SOUL, 0, 0.1, 0, 0, 0.05, 0);
            }
            if (sound && step == 30) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 1.8f);
        }
        for (int i = 0; i < 30; i++) emit(lvl, x, y, z, ParticleTypes.SOUL, x, y + 0.8, z, (Math.random() - 0.5) * 0.5, 0.1 + Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
    }

    public static void waterspout(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        var lapis = it(Items.LAPIS_LAZULI);
        var prism = it(Items.PRISMARINE_SHARD);
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.BLUE_DYE, Items.PURPLE_DYE};
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 0.8f);
        for (int step = 0; step <= 50; step++) {
            double h = step * 0.09;
            for (int s = 0; s < 3; s++) {
                double a = step * 0.5 + s * Math.PI * 2 / 3, r = 0.5 + 0.25 * Math.sin(step * 0.2 + s);
                emit(lvl, x, y, z, s % 2 == 0 ? lapis : prism, x + Math.cos(a) * r, y - 0.8 + h, z + Math.sin(a) * r, 0, 0.03, 0);
                if (step % 2 == 0) emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * r, y - 0.8 + h, z + Math.sin(a) * r, 0, 0.02, 0);
            }
            if (step >= 35) {
                for (int k = 0; k < 6; k++) {
                    double a = Math.random() * Math.PI * 2;
                    emit(lvl, x, y, z, prism, x, y + 3.7, z, Math.cos(a) * 0.25, 0.2, Math.sin(a) * 0.25);
                }
            }
        }
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 0.5, z);
        c.w0 = -3.0;
        for (int step = 0; step <= 16; step++) {
            double a = Math.PI * step / 16.0;
            for (int b = 0; b < 7; b++) c.p(it(dyes[b]), Math.cos(a) * (2.2 - b * 0.12), Math.sin(a) * (2.2 - b * 0.12), 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.4f, 1.0f);
    }

    public static void firebird(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var orange = it(Items.ORANGE_DYE);
        var red = it(Items.RED_DYE);
        if (sound) Timeline.sound(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.8f);
        for (int step = 0; step <= 64; step++) {
            double a = step * 0.14, r = step > 50 ? 1.8 * (1 - (step - 50) / 14.0) : 1.8;
            double bx = x + Math.cos(a) * r, bz = z + Math.sin(a) * r, by = y - 0.2 + Math.sin(step * 0.2) * 0.4;
            Canvas c = Canvas.toward(lvl, x, y, z, bx, by, bz, x, z);
            c.line(ParticleTypes.FLAME, -0.5, 0, 0.5, 0, 5, 0);
            c.circle(ParticleTypes.FLAME, 0.62, 0.05, 0.12, 6, 0);
            c.line(red, 0.72, 0.03, 0.9, 0, 2, 0);
            c.p(ParticleTypes.END_ROD, 0.65, 0.08, 0.05);
            for (int k = -1; k <= 1; k++) c.line(orange, -0.5, 0, -1.2, k * 0.25 - 0.1, 4, 0);
            wings(c, 0, -0.35, 0.45, Math.sin(step * 0.9), ParticleTypes.FLAME, orange);
            c.pv(ParticleTypes.FLAME, -0.7, 0, 0, -0.1, 0, 0);
            c.pv(ParticleTypes.LARGE_SMOKE, -0.9, 0.05, 0, -0.1, 0, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.0f);
        for (int i = 0; i < 40; i++) {
            double a = Math.PI * 2 * i / 40.0;
            emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.FLAME : ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.2, z, Math.cos(a) * 0.4, 0.15, Math.sin(a) * 0.4);
        }
    }

    public static void crystalgarden(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var shard = it(Items.AMETHYST_SHARD);
        var stem = it(Items.GREEN_DYE);
        var heads = new net.minecraft.world.item.Item[]{Items.PINK_DYE, Items.YELLOW_DYE, Items.RED_DYE, Items.CYAN_DYE};
        int n = 8, f = 10;
        double[] cx = new double[n], cz = new double[n], ch = new double[n], fx = new double[f], fz = new double[f], fh = new double[f];
        for (int k = 0; k < n; k++) {
            double a = Math.random() * Math.PI * 2, r = 0.8 + Math.random() * 1.4;
            cx[k] = x + Math.cos(a) * r;
            cz[k] = z + Math.sin(a) * r;
            ch[k] = 0.8 + Math.random() * 1.3;
        }
        for (int k = 0; k < f; k++) {
            double a = Math.random() * Math.PI * 2, r = 0.6 + Math.random() * 1.8;
            fx[k] = x + Math.cos(a) * r;
            fz[k] = z + Math.sin(a) * r;
            fh[k] = 0.5 + Math.random() * 0.7;
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.0f, 0.9f);
        for (int step = 0; step <= 40; step++) {
            double g = Math.min(1.0, step / 28.0);
            for (int k = 0; k < n; k++) {
                double h = ch[k] * g;
                for (int i = 0; i < 6; i++) {
                    double a = Math.PI * 2 * i / 6.0;
                    emit(lvl, x, y, z, shard, cx[k] + Math.cos(a) * 0.15 * (1 - g * 0.6), y - 0.8 + h, cz[k] + Math.sin(a) * 0.15 * (1 - g * 0.6), 0, 0, 0);
                }
                emit(lvl, x, y, z, ParticleTypes.END_ROD, cx[k], y - 0.7 + h, cz[k], 0, 0.01, 0);
            }
            for (int k = 0; k < f; k++) {
                double h = fh[k] * g;
                emit(lvl, x, y, z, stem, fx[k], y - 0.8 + h, fz[k], 0, 0, 0);
                if (g > 0.6) {
                    var head = it(heads[k % heads.length]);
                    for (int i = 0; i < 6; i++) {
                        double a = Math.PI * 2 * i / 6.0;
                        emit(lvl, x, y, z, head, fx[k] + Math.cos(a) * 0.11, y - 0.8 + fh[k], fz[k] + Math.sin(a) * 0.11, 0, 0, 0);
                    }
                }
            }
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + (Math.random() - 0.5) * 4, y - 0.5 + Math.random() * 2, z + (Math.random() - 0.5) * 4, 0, 0.02, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.2f);
    }

    public static void rainbowbridge(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.BLUE_DYE, Items.PURPLE_DYE};
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 0.9, z);
        c.w0 = -3.0;
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.0f);
        for (int step = 0; step <= 48; step++) {
            double a = Math.PI * step / 48.0;
            for (int b = 0; b < 7; b++) {
                double r = 2.6 - b * 0.13;
                c.p(it(dyes[b]), Math.cos(a) * r, Math.sin(a) * r * 0.9, 0);
                c.p(it(dyes[b]), Math.cos(a) * (r - 0.05), Math.sin(a) * (r - 0.05) * 0.9, 0.02);
            }
            if (step % 2 == 0) c.pv(ParticleTypes.END_ROD, Math.cos(a) * 2.4, Math.sin(a) * 2.2, 0, 0, 0.03, 0);
            if (step % 4 == 0) {
                c.pv(ParticleTypes.CLOUD, -2.5 + (Math.random() - 0.5) * 0.6, 0.1, 0, 0, 0.02, 0);
                c.pv(ParticleTypes.CLOUD, 2.5 + (Math.random() - 0.5) * 0.6, 0.1, 0, 0, 0.02, 0);
            }
        }
        for (int i = 0; i < 40; i++) c.pv(ParticleTypes.TOTEM_OF_UNDYING, (Math.random() - 0.5) * 5, Math.random() * 2.2, 0, 0, 0.05, 0);
        if (sound) {
            Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.3f);
            Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.3f, 1.0f);
        }
    }

    public static void moonrise(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var white = it(Items.WHITE_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.w0 = -3.5;
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 0.9f, 0.7f);
        for (int step = 0; step <= 36; step++) {
            double v = -0.5 + step * 0.16;
            c.circle(ParticleTypes.END_ROD, 0, v, 1.1, 20, 0);
            c.disc(white, 0, v, 1.0, 10, 0);
            c.pv(ParticleTypes.CLOUD, (Math.random() - 0.5) * 3, -0.6, 0, 0, 0.02, 0);
            c.p(ParticleTypes.END_ROD, (Math.random() - 0.5) * 8, 1.0 + Math.random() * 5, -0.2);
            if (step % 3 == 0) c.p(ParticleTypes.TOTEM_OF_UNDYING, (Math.random() - 0.5) * 8, 1.0 + Math.random() * 5, -0.2);
            if (step >= 24 && step <= 34) {
                double t = (step - 24) / 10.0;
                c.line(ParticleTypes.END_ROD, 4.0 - 5.0 * t, 6.0 - 3.0 * t, 4.0 - 5.0 * t + 0.6, 6.0 - 3.0 * t + 0.35, 3, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = Math.PI * 2 * i / 24.0;
            c.pv(ParticleTypes.END_ROD, Math.cos(a) * 1.2, 5.3 + Math.sin(a) * 1.2, 0, Math.cos(a) * 0.1, Math.sin(a) * 0.1, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.1f, 0.8f);
    }
}
