package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxKillB {
    public static void santasleigh(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var red = it(Items.RED_DYE);
        var gold = it(Items.GOLD_NUGGET);
        var brown = it(Items.BROWN_DYE);
        var white = it(Items.WHITE_DYE);
        var green = it(Items.GREEN_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y + 6.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.4f, 1.0f);
        for (int step = 0; step <= 50; step++) {
            double t = step / 50.0, su = -10 + 20 * t, sv = Math.sin(t * Math.PI) * 1.2;
            c.line(red, su - 0.9, sv, su + 0.5, sv, 8, 0);
            c.line(red, su - 0.9, sv, su - 0.9, sv + 0.55, 3, 0);
            c.line(gold, su - 1.0, sv - 0.25, su + 0.7, sv - 0.25, 8, 0);
            c.circle(red, su - 0.2, sv + 0.55, 0.22, 8, 0.05);
            c.p(white, su - 0.2, sv + 0.4, 0.1);
            c.p(white, su - 0.15, sv + 0.35, 0.1);
            for (int d = 0; d < 2; d++) {
                double du = su + 1.8 + d * 1.2, dv = sv + 0.05 + Math.sin(step * 0.9 + d) * 0.1;
                c.line(brown, du - 0.3, dv, du + 0.3, dv, 4, 0);
                c.line(brown, du + 0.3, dv, du + 0.45, dv + 0.3, 2, 0);
                c.line(gold, du + 0.45, dv + 0.3, du + 0.6, dv + 0.55, 2, 0);
                for (int l = 0; l < 4; l++) {
                    double lx = du - 0.3 + l * 0.2;
                    c.line(brown, lx, dv, lx + Math.sin(step * 1.2 + l) * 0.15, dv - 0.4, 2, 0);
                }
                if (d == 1) {
                    c.p(red, du + 0.55, dv + 0.25, 0.1);
                    c.p(ParticleTypes.END_ROD, du + 0.55, dv + 0.25, 0.1);
                }
            }
            c.line(gold, su + 0.5, sv, su + 1.5, sv + 0.05, 4, 0);
            c.pv(ParticleTypes.SNOWFLAKE, su - 1.1, sv - 0.1, 0, -0.03, -0.04, 0);
            if (step % 3 == 0) c.pv(gold, su - 1.0, sv - 0.3, 0, 0, -0.1, 0);
            if (step >= 20 && step % 4 == 0) c.pv(step % 8 == 0 ? red : green, su, sv - 0.4, 0, 0, -0.25, 0);
            if (sound && (step == 22 || step == 38)) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.2f);
        }
        for (int i = 0; i < 40; i++) {
            emit(lvl, x, y, z, i % 3 == 0 ? red : (i % 3 == 1 ? green : gold), x, y + 1.0, z, (Math.random() - 0.5) * 0.6, 0.2 + Math.random() * 0.4, (Math.random() - 0.5) * 0.6);
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.2f);
    }

    public static void xmastree(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var g1 = it(Items.GREEN_DYE);
        var g2 = it(Items.LIME_DYE);
        var gold = it(Items.GOLD_NUGGET);
        var orn = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.BLUE_DYE, Items.YELLOW_DYE, Items.PINK_DYE};
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.0f);
        for (int step = 0; step <= 44; step++) {
            double h = step * 0.1, r = 1.5 * (1 - h / 4.7) * (0.75 + 0.25 * Math.sin(h * 9));
            for (int i = 0; i < 12; i++) {
                double a = Math.PI * 2 * i / 12.0 + h * 3;
                emit(lvl, x, y, z, i % 2 == 0 ? g1 : g2, x + Math.cos(a) * r, y + h, z + Math.sin(a) * r, 0, 0, 0);
            }
            double ga = h * 4.5;
            emit(lvl, x, y, z, gold, x + Math.cos(ga) * (r + 0.06), y + h, z + Math.sin(ga) * (r + 0.06), 0, 0, 0);
            if (step % 3 == 0) {
                double oa = Math.random() * Math.PI * 2;
                emit(lvl, x, y, z, it(orn[(step / 3) % orn.length]), x + Math.cos(oa) * (r + 0.05), y + h, z + Math.sin(oa) * (r + 0.05), 0, 0, 0);
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(oa) * (r + 0.1), y + h, z + Math.sin(oa) * (r + 0.1), 0, 0.01, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + (Math.random() - 0.5) * 3, y + 3 + Math.random() * 2, z + (Math.random() - 0.5) * 3, 0, -0.05, 0);
        }
        Canvas c = Canvas.at(lvl, x, y, z, x, y + 4.9, z);
        for (int step = 0; step < 6; step++) {
            star5(c, 0, 0, 0.45 + step * 0.02, step * 0.1, ParticleTypes.END_ROD, 4);
            c.disc(ParticleTypes.TOTEM_OF_UNDYING, 0, 0, 0.4, 5, 0);
        }
        for (int i = 0; i < 6; i++) {
            double a = Math.PI * 2 * i / 6.0;
            for (int k = 0; k < 4; k++) emit(lvl, x, y, z, it(i % 2 == 0 ? Items.RED_DYE : Items.GREEN_DYE), x + Math.cos(a) * 1.1 + (Math.random() - 0.5) * 0.2, y + 0.15 + k * 0.05, z + Math.sin(a) * 1.1 + (Math.random() - 0.5) * 0.2, 0, 0, 0);
            emit(lvl, x, y, z, gold, x + Math.cos(a) * 1.1, y + 0.3, z + Math.sin(a) * 1.1, 0, 0, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 1.3f);
            Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.4f, 1.0f);
        }
    }

    public static void crystalrise(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var shard = it(Items.AMETHYST_SHARD);
        int n = 7;
        double[] ang = new double[n], hs = new double[n];
        for (int k = 0; k < n; k++) {
            ang[k] = k * Math.PI * 2 / n + Math.random() * 0.3;
            hs[k] = 1.2 + Math.random() * 1.4;
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.0f, 1.0f);
        for (int step = 0; step <= 24; step++) {
            double g = Math.min(1.0, step / 16.0);
            for (int k = 0; k < n; k++) {
                double h = hs[k] * g, r = 0.2 * (1 - g * 0.8), px = x + Math.cos(ang[k]) * 1.3, pz = z + Math.sin(ang[k]) * 1.3;
                for (int i = 0; i < 6; i++) {
                    double a = Math.PI * 2 * i / 6.0;
                    emit(lvl, x, y, z, shard, px + Math.cos(a) * r, y + h, pz + Math.sin(a) * r, 0, 0, 0);
                }
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, y + h + 0.1, pz, 0, 0.01, 0);
                if (step % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, y + h * Math.random(), pz, 0, 0, 0);
            }
        }
        for (int step = 1; step <= 6; step++) {
            for (int i = 0; i < 20; i++) {
                double a = Math.PI * 2 * i / 20.0;
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * step * 0.5, y + 0.1, z + Math.sin(a) * step * 0.5, 0, 0.02, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 1.4f);
        for (int k = 0; k < n; k++) {
            double px = x + Math.cos(ang[k]) * 1.3, pz = z + Math.sin(ang[k]) * 1.3;
            for (int i = 0; i < 12; i++) {
                emit(lvl, x, y, z, shard, px, y + hs[k], pz, (Math.random() - 0.5) * 0.7, Math.random() * 0.4, (Math.random() - 0.5) * 0.7);
            }
            emit(lvl, x, y, z, ParticleTypes.END_ROD, px, y + hs[k], pz, 0, 0.1, 0);
        }
    }

    public static void cosmicbeam(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 0.8f);
        for (int step = 0; step <= 24; step++) {
            double head = 22 - step * 0.9;
            for (int i = 0; i < 8; i++) {
                double a = Math.PI * 2 * i / 8.0 + step * 0.4;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.4, y + head, z + Math.sin(a) * 0.4, 0, -0.2, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + (Math.random() - 0.5) * 0.8, y + head, z + (Math.random() - 0.5) * 0.8, 0, -0.3, 0);
            emit(lvl, x, y, z, ParticleTypes.WITCH, x + (Math.random() - 0.5) * 0.8, y + head, z + (Math.random() - 0.5) * 0.8, 0, -0.3, 0);
            for (double h = head; h < head + 3; h += 0.5) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + h, z, 0, 0, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.0f);
            Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 0.8f);
        }
        for (int step = 0; step <= 10; step++) {
            for (int i = 0; i < 20; i++) {
                double a = Math.PI * 2 * i / 20.0;
                emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.END_ROD : ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * step * 0.5, y + 0.1, z + Math.sin(a) * step * 0.5, 0, 0.02, 0);
            }
            for (int i = 0; i < 12; i++) {
                double a = Math.PI * 2 * i / 12.0;
                emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.9, y + step * 0.8, z + Math.sin(a) * 0.9, 0, 0.05, 0);
            }
        }
        for (int i = 0; i < 40; i++) {
            double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
            emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.TOTEM_OF_UNDYING : ParticleTypes.END_ROD, x, y + 1.0, z, sq * Math.cos(th) * 0.6, u * 0.6, sq * Math.sin(th) * 0.6);
        }
    }
}
