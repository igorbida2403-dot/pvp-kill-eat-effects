package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxPopC {
    public static void phoenixrise(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var orange = it(Items.ORANGE_DYE);
        var red = it(Items.RED_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        c.w0 = -1.0;
        if (sound) Timeline.sound(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 0.7f);
        for (int step = 0; step <= 40; step++) {
            double t = Math.min(1.0, step / 28.0), v = -2.0 + 4.5 * (1 - (1 - t) * (1 - t)), flap = Math.sin(step * 0.55);
            wings(c, 0, v, 2.0, flap, ParticleTypes.FLAME, orange);
            c.line(ParticleTypes.FLAME, 0, v + 0.3, 0, v + 2.6, 8, 0);
            c.circle(ParticleTypes.FLAME, 0, v + 3.0, 0.3, 8, 0);
            c.line(red, 0.25, v + 3.0, 0.7, v + 2.9, 2, 0);
            c.p(ParticleTypes.END_ROD, 0.1, v + 3.05, 0.05);
            for (int k = -2; k <= 2; k++) c.line(orange, 0, v + 0.3, k * 0.35, v - 1.2 - Math.abs(k) * 0.2, 5, 0);
            c.pv(ParticleTypes.LAVA, (Math.random() - 0.5) * 3, v + 1.0, 0, 0, -0.05, 0);
            c.pv(ParticleTypes.LARGE_SMOKE, (Math.random() - 0.5) * 2, v, 0, 0, 0.03, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.0f);
        for (int step = 1; step <= 12; step++) {
            for (int i = 0; i < 24; i++) {
                double a = Math.PI * 2 * i / 24.0;
                emit(lvl, x, y, z, i % 3 == 0 ? ParticleTypes.TOTEM_OF_UNDYING : ParticleTypes.FLAME, x + Math.cos(a) * step * 0.35, y - 0.8, z + Math.sin(a) * step * 0.35, 0, 0.1, 0);
            }
        }
    }

    public static void timestop(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.w0 = -1.5;
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.2f, 0.9f);
        for (int step = 0; step <= 44; step++) {
            double g = Math.min(1.0, step / 8.0);
            c.circle(ParticleTypes.END_ROD, 0, 0.4, 1.7 * g, 36, 0);
            for (int i = 0; i < 12; i++) {
                double a = Math.PI * 2 * i / 12.0;
                c.line(ParticleTypes.ELECTRIC_SPARK, Math.cos(a) * 1.5 * g, 0.4 + Math.sin(a) * 1.5 * g, Math.cos(a) * 1.7 * g, 0.4 + Math.sin(a) * 1.7 * g, 1, 0);
            }
            for (int i = 0; i < 16; i++) {
                double a = Math.PI * 2 * i / 16.0 + step * 0.04;
                c.p(ParticleTypes.PORTAL, Math.cos(a) * 1.95 * g, 0.4 + Math.sin(a) * 1.95 * g, 0);
            }
            c.line(ParticleTypes.TOTEM_OF_UNDYING, 0, 0.4, 0.2 * 1.0, 0.4 + 0.9, 3, 0);
            c.line(ParticleTypes.TOTEM_OF_UNDYING, 0, 0.4, 0.8 * Math.sin(2.1), 0.4 + 0.8 * Math.cos(2.1), 3, 0);
            if (step % 6 == 0) {
                c.circle(ParticleTypes.ELECTRIC_SPARK, 0, 0.4, 0.4 + step * 0.07, 24, 0.05);
                if (sound && step % 12 == 0) Timeline.sound(mc, SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.0f);
            }
            c.p(ParticleTypes.END_ROD, (Math.random() - 0.5) * 6, (Math.random() - 0.3) * 4, (Math.random() - 0.5) * 3);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.4f);
        for (int i = 0; i < 40; i++) c.pv(ParticleTypes.END_ROD, 0, 0.4, 0.1, (Math.random() - 0.5) * 0.9, (Math.random() - 0.5) * 0.9, 0);
    }

    public static void titanhand(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var stone = blk(Blocks.STONE);
        var moss = blk(Blocks.MOSSY_COBBLESTONE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        c.w0 = -0.8;
        if (sound) Timeline.sound(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 0.9f, 0.8f);
        for (int step = 0; step <= 30; step++) {
            double t = Math.min(1.0, step / 20.0), v = -3.5 + 3.2 * (1 - (1 - t) * (1 - t)), curl = step > 22 ? Math.min(0.5, (step - 22) / 12.0) : 0;
            hand(c, 0, v, 3.4, 0, 1.2, curl, stone, moss);
            c.line(stone, -0.5, -3.6, -0.5, v - 0.5, 6, 0);
            c.line(stone, 0.5, -3.6, 0.5, v - 0.5, 6, 0);
            for (int i = 0; i < 5; i++) emit(lvl, x, y, z, blk(Blocks.COARSE_DIRT), x + (Math.random() - 0.5) * 3, y - 0.9, z + (Math.random() - 0.5) * 3, (Math.random() - 0.5) * 0.3, 0.25, (Math.random() - 0.5) * 0.3);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 0.7f);
        for (int step = 0; step <= 24; step++) {
            hand(c, 0, -0.3, 3.4, 0, 1.2, 0.5, stone, moss);
            for (int i = 0; i < 4; i++) {
                double a = Math.random() * Math.PI * 2;
                c.pv(ParticleTypes.ENCHANT, Math.cos(a) * 1.2, 0.5 + Math.random() * 1.5, 0.3, 0, 0.1, 0);
            }
            c.pv(ParticleTypes.TOTEM_OF_UNDYING, (Math.random() - 0.5) * 2, 0.2, 0.2, 0, 0.1, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.STONE_BREAK, 1.2f, 0.6f);
        for (int i = 0; i < 60; i++) c.pv(i % 2 == 0 ? stone : moss, (Math.random() - 0.5) * 3, -0.3 + Math.random() * 1.5, 0, (Math.random() - 0.5) * 0.6, Math.random() * 0.4, 0);
    }

    public static void constellation(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        c.w0 = -2.0;
        int n = 7;
        double[] su = new double[n], sv = new double[n];
        for (int i = 0; i < n; i++) {
            su[i] = -3.0 + i * 1.0 + (Math.random() - 0.5) * 0.6;
            sv[i] = 6.5 + Math.sin(i * 1.7) * 1.3 + Math.random() * 0.5;
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.0f);
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < 4; k++) {
                c.p(ParticleTypes.END_ROD, su[i], sv[i], 0);
                c.p(ParticleTypes.TOTEM_OF_UNDYING, su[i] + (Math.random() - 0.5) * 0.2, sv[i] + (Math.random() - 0.5) * 0.2, 0);
            }
            if (i > 0) c.line(ParticleTypes.ELECTRIC_SPARK, su[i - 1], sv[i - 1], su[i], sv[i], 10, 0);
            if (sound && i % 2 == 0) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f + i * 0.05f, 0.8f);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.1f, 1.2f);
        for (int step = 0; step <= 12; step++) {
            double f = step / 12.0;
            for (int i = 0; i < n; i++) {
                c.p(i % 2 == 0 ? ParticleTypes.END_ROD : ParticleTypes.TOTEM_OF_UNDYING, su[i] * (1 - f), sv[i] + (0.5 - sv[i]) * f, 0);
            }
        }
        for (int i = 0; i < 40; i++) {
            double a = Math.PI * 2 * i / 40.0;
            c.pv(i % 2 == 0 ? ParticleTypes.END_ROD : ParticleTypes.TOTEM_OF_UNDYING, 0, 0.5, 0.1, Math.cos(a) * 0.5, Math.sin(a) * 0.5, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
    }
}
