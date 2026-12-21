package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxPopB {
    public static void northstar(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var gold = it(Items.GOLD_NUGGET);
        var red = it(Items.RED_DYE);
        var green = it(Items.GREEN_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.0f);
        for (int step = 0; step <= 28; step++) {
            double t = step / 28.0, su = -6 + 6 * t, sv = 14 - 11 * t;
            star5(c, su, sv, 1.2, step * 0.12, ParticleTypes.TOTEM_OF_UNDYING, 4);
            c.disc(ParticleTypes.END_ROD, su, sv, 0.5, 4, 0);
            for (int k = 1; k <= 5; k++) c.pv(k % 2 == 0 ? gold : ParticleTypes.SNOWFLAKE, su - k * 0.4, sv + k * 0.35, 0, 0, -0.03, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.4f, 1.3f);
        for (int step = 0; step <= 26; step++) {
            star5(c, 0, 3.2 + Math.sin(step * 0.3) * 0.12, 1.2 + Math.sin(step * 0.5) * 0.08, step * 0.1, ParticleTypes.TOTEM_OF_UNDYING, 4);
            c.disc(ParticleTypes.END_ROD, 0, 3.2, 0.45, 4, 0);
            for (int k = 0; k < 6; k++) {
                double a = Math.PI * 2 * k / 6.0 + step * 0.1;
                c.p(ParticleTypes.END_ROD, Math.cos(a) * 0.3, 3.0 - (step % 8) * 0.4, Math.sin(a) * 0.3);
            }
        }
        for (int step = 1; step <= 10; step++) {
            for (int i = 0; i < 18; i++) {
                double a = Math.PI * 2 * i / 18.0;
                emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * step * 0.45, y - 0.8, z + Math.sin(a) * step * 0.45, 0, 0.03, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 1.2f);
        for (int i = 0; i < 40; i++) emit(lvl, x, y, z, i % 2 == 0 ? red : green, x, y + 0.3, z, (Math.random() - 0.5) * 0.7, 0.2 + Math.random() * 0.4, (Math.random() - 0.5) * 0.7);
    }

    public static void snowguardian(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var gold = it(Items.GOLD_NUGGET);
        var red = it(Items.RED_DYE);
        var green = it(Items.GREEN_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.0f);
        for (int lat = 0; lat <= 8; lat++) {
            double phi = (Math.PI / 2) * lat / 8.0, py = y - 1.0 + Math.cos(phi) * 2.0, rr = Math.sin(phi) * 2.0;
            for (int lon = 0; lon < 24; lon++) {
                double th = Math.PI * 2 * lon / 24.0;
                emit(lvl, x, y, z, (lat + lon) % 2 == 0 ? ParticleTypes.SNOWFLAKE : ParticleTypes.CLOUD, x + Math.cos(th) * rr, py, z + Math.sin(th) * rr, 0, 0, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.3f);
        for (int step = 0; step <= 30; step++) {
            double rot = step * 0.1, grow = Math.min(1.0, step / 10.0);
            for (int arm = 0; arm < 6; arm++) {
                double a = rot + arm * Math.PI / 3.0, ca = Math.cos(a), sa = Math.sin(a);
                c.line(ParticleTypes.END_ROD, 0, 3.4, ca * 1.1 * grow, 3.4 + sa * 1.1 * grow, 6, 0);
                for (int b = 1; b <= 2; b++) {
                    double bu = ca * 0.45 * b * grow, bv = 3.4 + sa * 0.45 * b * grow;
                    c.line(ParticleTypes.SNOWFLAKE, bu, bv, bu + Math.cos(a + 0.8) * 0.3 * grow, bv + Math.sin(a + 0.8) * 0.3 * grow, 2, 0);
                    c.line(ParticleTypes.SNOWFLAKE, bu, bv, bu + Math.cos(a - 0.8) * 0.3 * grow, bv + Math.sin(a - 0.8) * 0.3 * grow, 2, 0);
                }
            }
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + (Math.random() - 0.5) * 3.5, y + 2.0 + Math.random(), z + (Math.random() - 0.5) * 3.5, 0, -0.05, 0);
            if (step % 5 == 0) {
                double a = Math.random() * Math.PI * 2;
                emit(lvl, x, y, z, i(step) ? red : green, x + Math.cos(a) * 1.4, y - 0.6, z + Math.sin(a) * 1.4, 0, 0.05, 0);
                emit(lvl, x, y, z, gold, x + Math.cos(a) * 1.4, y - 0.5, z + Math.sin(a) * 1.4, 0, 0.05, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.4f);
        for (int i = 0; i < 40; i++) {
            double a = Math.random() * Math.PI * 2;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.5, Math.random() * 0.4, Math.sin(a) * 0.5);
        }
    }

    private static boolean i(int step) {
        return (step / 5) % 2 == 0;
    }

    public static void valkyrie(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var gold = ParticleTypes.TOTEM_OF_UNDYING;
        var glow = ParticleTypes.END_ROD;
        var feather = it(Items.FEATHER);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 0.9f);
        for (int step = 0; step <= 30; step++) {
            double t = step / 30.0, v = 9.0 - 6.4 * (1 - (1 - t) * (1 - t));
            angel(c, 0, v, 1.5, Math.sin(step * 0.7), glow, gold, gold, gold);
            c.line(glow, 0.5, v + 1.0, 0.5, v - 1.8, 8, 0.05);
            c.pv(feather, (Math.random() - 0.5) * 3.5, v + 1.5, -0.1, 0, -0.1, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 0.9f);
        for (int step = 0; step <= 12; step++) {
            double v = 3.0 - step * 0.25;
            angel(c, 0, 2.6, 1.5, Math.sin(step * 0.9), glow, gold, gold, gold);
            c.line(glow, 0.5, v + 1.0, 0.5, v - 1.8, 8, 0.05);
        }
        for (int step = 1; step <= 10; step++) {
            for (int i = 0; i < 18; i++) {
                double a = Math.PI * 2 * i / 18.0;
                emit(lvl, x, y, z, i % 2 == 0 ? gold : glow, x + Math.cos(a) * step * 0.4, y - 0.8, z + Math.sin(a) * step * 0.4, 0, 0.03, 0);
            }
            for (double h = 0; h < 4; h += 0.5) emit(lvl, x, y, z, glow, x + 0.5, y - 0.8 + h * (step / 10.0), z, 0, 0.1, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f);
        }
    }

    public static void sigil(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        double gy = y - 0.95;
        double[] radii = {0.8, 1.4, 2.0};
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.1f);
        for (int step = 0; step <= 40; step++) {
            for (int r = 0; r < 3; r++) {
                int pts = 8 + r * 4;
                for (int i = 0; i < pts; i++) {
                    double a = (Math.PI * 2 * (step * pts / 40.0 + i)) / (pts * 1.0) * (r % 2 == 0 ? 1 : -1) + step * 0.05 * (r % 2 == 0 ? 1 : -1);
                    if (i > step * pts / 40) continue;
                    emit(lvl, x, y, z, ParticleTypes.ENCHANT, x + Math.cos(a) * radii[r], gy + 0.3, z + Math.sin(a) * radii[r], 0, 0.1, 0);
                    if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * radii[r], gy, z + Math.sin(a) * radii[r], 0, 0.02, 0);
                }
            }
            for (int k = 0; k < 6; k++) {
                double a = Math.PI * 2 * k / 6.0 + step * 0.03, h = step * 0.07;
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(a) * 2.0, gy + h, z + Math.sin(a) * 2.0, 0, 0.05, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.2f);
        for (int step = 0; step <= 12; step++) {
            double f = step / 12.0;
            for (int k = 0; k < 6; k++) {
                double a = Math.PI * 2 * k / 6.0 + 1.0;
                emit(lvl, x, y, z, ParticleTypes.WITCH, x + Math.cos(a) * 2.0 * (1 - f), gy + 2.8 * f, z + Math.sin(a) * 2.0 * (1 - f), 0, 0.05, 0);
            }
        }
        for (int i = 0; i < 40; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 1.8, z, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6);
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.0f);
    }
}
