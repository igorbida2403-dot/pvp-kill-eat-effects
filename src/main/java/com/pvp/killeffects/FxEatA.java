package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxEatA {
    private static void eye(Canvas c, double s, double lid, net.minecraft.core.particles.ParticleOptions iris, net.minecraft.core.particles.ParticleOptions pupil) {
        for (int i = 0; i <= 10; i++) {
            double t = i / 10.0, u = (t * 2 - 1) * s, v = 0.5 * s * (1 - (t * 2 - 1) * (t * 2 - 1)) * (1 - lid);
            c.p(ParticleTypes.LARGE_SMOKE, u, v, 0);
            c.p(ParticleTypes.LARGE_SMOKE, u, -v, 0);
        }
        if (lid < 0.7) {
            c.circle(iris, 0, 0, 0.22 * s, 8, 0.02);
            c.disc(iris, 0, 0, 0.18 * s, 4, 0.02);
            c.line(pupil, 0, -0.18 * s, 0, 0.18 * s, 3, 0.04);
        }
    }

    public static void thousandeyes(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var red = it(Items.RED_DYE);
        var black = it(Items.BLACK_DYE);
        var smoke = ParticleTypes.LARGE_SMOKE;
        int n = 14;
        double[] ex = new double[n], ey = new double[n], ez = new double[n];
        for (int i = 0; i < n; i++) {
            double a = Math.random() * Math.PI * 2, r = 1.6 + Math.random();
            ex[i] = x + Math.cos(a) * r;
            ey[i] = y - 0.5 + Math.random() * 2.2;
            ez[i] = z + Math.sin(a) * r;
        }
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.6f, 0.8f);
        for (int step = 0; step < 42; step++) {
            for (int k = 0; k < 6; k++) emit(lvl, x, y, z, smoke, x + (Math.random() - 0.5) * 5, y + Math.random() * 2, z + (Math.random() - 0.5) * 5, 0, 0.02, 0);
            for (int i = 0; i < n; i++) {
                int age = step - i * 2;
                if (age < 0 || age > 16 || age % 2 != 0) continue;
                Canvas c = Canvas.toward(lvl, x, y, z, ex[i], ey[i], ez[i], x, z);
                eye(c, 0.35, age > 12 ? (age - 12) / 4.0 : 0, red, black);
            }
            if (sound && step == 20) Timeline.sound(mc, Sfx.GHAST, 0.8f, 0.5f);
        }
        double yaw = Math.toRadians(mc.player.getYRot());
        double gx = x - Math.sin(yaw) * 3.2, gz = z + Math.cos(yaw) * 3.2;
        for (int step = 0; step <= 16; step++) {
            Canvas c = Canvas.toward(lvl, x, y, z, gx, y + 1.2, gz, x, z);
            double s = 1.2 + step * 0.06;
            eye(c, s, 0, red, black);
            c.line(red, -s * 0.9, 0, -s * 0.3, 0.05, 4, 0.01);
            c.line(red, s * 0.9, 0, s * 0.3, 0.05, 4, 0.01);
            c.line(black, 0, -0.25 * s, 0, 0.25 * s, 5, 0.04);
        }
        if (sound) {
            Timeline.sound(mc, Sfx.SCREAM, 1.0f, 1.0f);
            Timeline.sound(mc, Sfx.ROAR, 0.7f, 0.9f);
        }
        for (int i = 0; i < 50; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, i % 2 == 0 ? smoke : red, gx, y + 1.2, gz, Math.cos(a) * 0.4, Math.random() * 0.4, Math.sin(a) * 0.4);
        }
    }

    public static void shadowgrasp(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var red = it(Items.RED_DYE);
        var smoke = ParticleTypes.LARGE_SMOKE;
        int n = 8;
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.7f, 0.6f);
        for (int step = 0; step <= 36; step++) {
            double t = step / 36.0, rad = 3.4 - 2.2 * Math.min(1.0, t * 1.3), rise = Math.min(1.0, step / 10.0);
            double curl = step > 24 ? Math.min(1.0, (step - 24) / 8.0) : 0;
            for (int k = 0; k < n; k++) {
                double a = k * Math.PI * 2 / n + step * 0.01, hx = x + Math.cos(a) * rad, hz = z + Math.sin(a) * rad;
                Canvas c = Canvas.toward(lvl, x, y, z, hx, y - 0.9, hz, x, z);
                c.minY = y - 1.0;
                double hv = -0.6 + rise * 1.2 + Math.sin(step * 0.7 + k) * 0.06;
                hand(c, 0, hv, 0.9, Math.sin(step * 0.5 + k) * 0.15, 1.0 + 0.25 * Math.sin(step * 0.9 + k), curl, smoke, red);
                c.line(smoke, 0, -0.6, 0, hv - 0.2, 5, 0);
            }
            if (sound && step % 9 == 0) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.6f, 0.5f);
        }
        if (sound) Timeline.sound(mc, Sfx.SCREAM, 0.7f, 0.7f);
        for (int i = 0; i < 50; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, i % 2 == 0 ? smoke : ParticleTypes.SOUL, x + Math.cos(a) * 1.2, y - 0.4, z + Math.sin(a) * 1.2, Math.cos(a) * 0.1, 0.1 + Math.random() * 0.2, Math.sin(a) * 0.1);
        }
    }

    public static void candycane(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        int n = 4, total = 22 + 10;
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.3f, 1.0f);
        for (int step = 0; step <= total; step++) {
            for (int k = 0; k < n; k++) {
                double a = k * Math.PI * 2 / n + 0.4, cx = x + Math.cos(a) * 1.4, cz = z + Math.sin(a) * 1.4;
                Canvas c = Canvas.toward(lvl, x, y, z, cx, y - 0.8, cz, x, z);
                if (step <= 22) {
                    double v = step * 0.1;
                    c.p(step % 2 == 0 ? red : white, 0, v, 0);
                    c.p(step % 2 == 0 ? white : red, 0.04, v, 0);
                } else {
                    double ha = Math.PI - (step - 22) * Math.PI / 10.0;
                    c.p((step % 2 == 0) ? red : white, 0.25 + Math.cos(ha) * 0.25, 2.2 + Math.sin(ha) * 0.25, 0);
                }
                if (step % 4 == 0) c.pv(ParticleTypes.SNOWFLAKE, 0, 2.4, 0, 0, -0.05, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + (Math.random() - 0.5) * 3, y + 2.5, z + (Math.random() - 0.5) * 3, 0, -0.05, 0);
            if (sound && step == 25) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.2f);
        }
        for (int i = 0; i < 24; i++) emit(lvl, x, y, z, i % 2 == 0 ? red : white, x, y + 0.5, z, (Math.random() - 0.5) * 0.5, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
    }

    public static void giftrain(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        var cols = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.GREEN_DYE, Items.BLUE_DYE, Items.YELLOW_DYE};
        var gold = it(Items.GOLD_NUGGET);
        int n = 10;
        double[] gx = new double[n], gz = new double[n];
        for (int i = 0; i < n; i++) {
            double a = Math.random() * Math.PI * 2, r = 0.6 + Math.random() * 1.8;
            gx[i] = x + Math.cos(a) * r;
            gz[i] = z + Math.sin(a) * r;
        }
        for (int step = 0; step <= 50; step++) {
            for (int i = 0; i < n; i++) {
                int age = step - i * 3;
                if (age < 0 || age > 16) continue;
                double v = 5.0 * (1 - age / 14.0);
                if (age > 14) continue;
                Canvas c = Canvas.toward(lvl, x, y, z, gx[i], y - 0.8, gz[i], x, z);
                var col = it(cols[i % cols.length]);
                c.circle(col, 0, v + 0.15, 0.15, 6, 0);
                c.line(gold, 0, v, 0, v + 0.3, 2, 0.02);
                c.line(gold, -0.15, v + 0.15, 0.15, v + 0.15, 2, 0.02);
                if (age == 14 && sound && i % 3 == 0) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.4f, 0.9f);
                if (age == 13) {
                    for (int k = 0; k < 14; k++) emit(lvl, x, y, z, it(cols[k % cols.length]), gx[i], y - 0.7, gz[i], (Math.random() - 0.5) * 0.4, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.4);
                    emit(lvl, x, y, z, ParticleTypes.END_ROD, gx[i], y - 0.6, gz[i], 0, 0.1, 0);
                }
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.3f);
    }

    public static void fairies(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        int n = 7;
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f);
        for (int step = 0; step <= 60; step++) {
            for (int k = 0; k < n; k++) {
                double ph = k * 0.9, conv = step > 46 ? (step - 46) / 14.0 : 0;
                double a = step * 0.12 * (1 + k * 0.05) + ph, r = (1.2 + 0.5 * Math.sin(step * 0.07 + ph)) * (1 - conv) + 0.5 * conv;
                double h = (0.2 + 0.8 * Math.sin(step * 0.09 + ph)) * (1 - conv) + 1.1 * conv;
                double px = x + Math.cos(a) * r, py = y + h, pz = z + Math.sin(a) * r;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, px, py - 0.05, pz, 0, -0.02, 0);
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px + Math.cos(a + 1.5) * 0.1, py + 0.05, pz + Math.sin(a + 1.5) * 0.1, 0, 0, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = Math.PI * 2 * i / 24.0;
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.1, z, Math.cos(a) * 0.35, 0.05, Math.sin(a) * 0.35);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.4f);
    }

    public static void heartwave(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.4f);
        for (int step = 0; step <= 52; step++) {
            for (int w = 0; w < 5; w++) {
                int age = step - w * 8;
                if (age < 0 || age > 12) continue;
                double r = 0.5 + age * 0.21;
                for (int i = 0; i < 10; i++) {
                    double a = Math.PI * 2 * i / 10.0 + w * 0.3;
                    emit(lvl, x, y, z, ParticleTypes.HEART, x + Math.cos(a) * r, y - 0.4 + age * 0.03, z + Math.sin(a) * r, 0, 0.02, 0);
                }
            }
            if (step % 3 == 0) emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.5, y + step * 0.03, z + (Math.random() - 0.5) * 0.5, 0, 0.06, 0);
        }
        Canvas c = Canvas.at(lvl, x, y, z, x, y + 1.9, z);
        for (int step = 0; step < 4; step++) {
            heart(c, 0, 0, 0.03 + step * 0.002, ParticleTypes.HEART, 30);
            heart(c, 0, 0, 0.025, ParticleTypes.END_ROD, 20);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.3f, 1.2f);
            Timeline.sound(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.5f);
        }
    }
}
