package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxHitB {
    public static void shockwavepunch(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(40);
        var rock = blk(Blocks.STONE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 0.9f, 0.9f);
        for (int step = 0; step <= 16; step++) {
            double r = 0.3 * step;
            c.circle(ParticleTypes.ELECTRIC_SPARK, 0, 0, r, 14 + step, 0.05);
            if (step % 2 == 0) c.circle(ParticleTypes.END_ROD, 0, 0, r * 0.8, 10, 0);
            for (int i = 0; i < 14; i++) {
                double a = Math.PI * 2 * i / 14.0;
                emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * r, y - 0.3, z + Math.sin(a) * r, Math.cos(a) * 0.05, 0.02, Math.sin(a) * 0.05);
            }
            if (step % 4 == 0) {
                for (int i = 0; i < 8; i++) emit(lvl, x, y, z, rock, x, y - 0.2, z, (Math.random() - 0.5) * 0.7, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.7);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.5f, 1.0f);
    }

    public static void dragonclaw(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(44);
        var red = it(Items.RED_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int k = 0; k < 3; k++) {
            if (sound) Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.6f + k * 0.2f, 1.0f);
            double off = (k - 1) * 0.6;
            for (int j = 0; j <= 10; j++) {
                double f = j / 10.0;
                double u = -1.4 + 2.6 * f + off, v = 1.6 - 3.2 * f;
                c.p(ParticleTypes.FLAME, u, v, 0);
                c.p(red, u + 0.06, v, 0.02);
                if (j % 3 == 0) c.pv(ParticleTypes.CRIT, u, v, 0.05, 0.1, 0.1, 0);
            }
            for (int i = 0; i < 5; i++) c.pv(ParticleTypes.FLAME, -1.4 + 2.6 * Math.random() + off, 1.0 - 2.0 * Math.random(), 0, 0, -0.08, 0);
        }
        for (int k = 0; k < 3; k++) {
            double off = (k - 1) * 0.6;
            for (int j = 0; j <= 10; j += 2) {
                double f = j / 10.0;
                c.p(ParticleTypes.END_ROD, -1.4 + 2.6 * f + off, 1.6 - 3.2 * f, 0.03);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.7f);
    }

    public static void thunderstrike(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(46);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int i = 0; i < 24; i++) {
            c.disc(i % 2 == 0 ? ParticleTypes.CLOUD : ParticleTypes.LARGE_SMOKE, 0, 4.2, 1.6, 1, 0);
        }
        for (int b = 0; b < 3; b++) {
            if (sound) Timeline.sound(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.7f + b * 0.2f, 0.5f);
            double u = (b - 1) * 0.35;
            for (double v = 4.0; v >= 0; v -= 0.25) {
                u += (Math.random() - 0.5) * 0.35;
                c.p(ParticleTypes.ELECTRIC_SPARK, u, v, 0.1);
                c.p(ParticleTypes.END_ROD, u, v, 0.1);
            }
            for (int i = 0; i < 12; i++) c.pv(ParticleTypes.ELECTRIC_SPARK, u, 0, 0.1, (Math.random() - 0.5) * 0.6, Math.random() * 0.4, 0);
            c.circle(ParticleTypes.END_ROD, u, 0, 0.5 + b * 0.2, 12, 0.1);
        }
    }

    public static void icespike(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(44);
        var ice = blk(Blocks.BLUE_ICE);
        int n = 7;
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.0f, 1.0f);
        for (int step = 0; step <= 14; step++) {
            for (int k = 0; k < n; k++) {
                int local = step - k;
                if (local < 0 || local > 6) continue;
                double a = Math.PI * 2 * k / n, px = x + Math.cos(a) * 0.9, pz = z + Math.sin(a) * 0.9, r = 0.22 * (1 - local / 7.0);
                for (int i = 0; i < 6; i++) {
                    double b = Math.PI * 2 * i / 6.0;
                    emit(lvl, x, y, z, ice, px + Math.cos(b) * r, y - 0.7 + local * 0.24, pz + Math.sin(b) * r, 0, 0.01, 0);
                }
                emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, px, y - 0.6 + local * 0.24, pz, 0, 0.03, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.6f, 1.3f);
        for (int k = 0; k < n; k++) {
            double a = Math.PI * 2 * k / n, px = x + Math.cos(a) * 0.9, pz = z + Math.sin(a) * 0.9;
            for (int i = 0; i < 8; i++) emit(lvl, x, y, z, i % 2 == 0 ? ice : ParticleTypes.SNOWFLAKE, px, y + 0.8, pz, (Math.random() - 0.5) * 0.5, Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
        }
    }

    public static void vinewhip(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(44);
        var g1 = it(Items.GREEN_DYE);
        var g2 = it(Items.LIME_DYE);
        var bloom = new net.minecraft.world.item.Item[]{Items.PINK_DYE, Items.RED_DYE, Items.YELLOW_DYE};
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 1.4f, 0.6f);
        for (int step = 0; step <= 36; step++) {
            double h = step * 0.06;
            for (int s = 0; s < 3; s++) {
                double a = step * 0.4 + s * Math.PI * 2 / 3, r = 0.5 + 0.1 * Math.sin(step * 0.3 + s);
                emit(lvl, x, y, z, s % 2 == 0 ? g1 : g2, x + Math.cos(a) * r, y - 0.8 + h, z + Math.sin(a) * r, 0, 0.01, 0);
                if (step % 4 == 0) emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + Math.cos(a) * (r + 0.1), y - 0.8 + h, z + Math.sin(a) * (r + 0.1), 0, 0.02, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 0.8f);
        for (int s = 0; s < 8; s++) {
            double a = Math.PI * 2 * s / 8.0;
            var b = it(bloom[s % bloom.length]);
            for (int i = 0; i < 5; i++) {
                double q = Math.PI * 2 * i / 5.0;
                emit(lvl, x, y, z, b, x + Math.cos(a) * 0.6 + Math.cos(q) * 0.1, y + 1.3 + (s % 2) * 0.2, z + Math.sin(a) * 0.6 + Math.sin(q) * 0.1, 0, 0.01, 0);
            }
        }
        for (int i = 0; i < 4; i++) emit(lvl, x, y, z, ParticleTypes.HEART, x, y + 1.4, z, (Math.random() - 0.5) * 0.2, 0.08, (Math.random() - 0.5) * 0.2);
    }

    public static void voidslash(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(48);
        var black = it(Items.BLACK_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.5f, 1.2f);
        for (int j = 0; j <= 14; j++) {
            double f = j / 14.0, u = -2.6 + 5.2 * f, v = 1.4 - 2.8 * f;
            c.p(black, u, v, 0);
            c.p(ParticleTypes.PORTAL, u, v, 0.02);
            if (j % 2 == 0) c.p(ParticleTypes.END_ROD, u, v, 0.04);
        }
        if (sound) Timeline.sound(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.7f);
        for (int step = 1; step <= 10; step++) {
            double w = 0.12 * step;
            for (int i = 0; i < 20; i++) {
                double a = Math.PI * 2 * i / 20.0, eu = Math.cos(a) * w, ev = Math.sin(a) * 1.6 * (step / 10.0);
                c.p(ParticleTypes.PORTAL, eu * 0.9 - ev * 0.4, ev * 0.9 + eu * 0.4, 0.03);
            }
            for (int i = 0; i < 6; i++) {
                double a = Math.random() * Math.PI * 2;
                c.pv(ParticleTypes.PORTAL, Math.cos(a) * 1.6, Math.sin(a) * 1.6, 0, -Math.cos(a) * 0.15, -Math.sin(a) * 0.15, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = Math.PI * 2 * i / 24.0;
            c.pv(i % 2 == 0 ? black : ParticleTypes.END_ROD, 0, 0, 0.05, Math.cos(a) * 0.4, Math.sin(a) * 0.4, 0);
        }
    }
}
