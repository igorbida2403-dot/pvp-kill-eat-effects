package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxPopA {
    public static void godsave(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(130);
        var gold = ParticleTypes.TOTEM_OF_UNDYING;
        var glow = ParticleTypes.END_ROD;
        var feather = it(Items.FEATHER);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 0.8f);
        for (int step = 1; step <= 14; step++) {
            for (int i = 0; i < 16; i++) {
                double a = Math.PI * 2 * i / 16.0, r = 0.5 + step * 0.25;
                emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * r, y + 8.0, z + Math.sin(a) * r, 0, 0, 0);
                if (i % 2 == 0) emit(lvl, x, y, z, glow, x + Math.cos(a) * r, y + 8.0, z + Math.sin(a) * r, 0, -0.02, 0);
            }
        }
        for (int step = 0; step <= 22; step++) {
            double head = 8 - step * 0.4;
            for (int i = 0; i < 6; i++) {
                double a = Math.PI * 2 * i / 6.0 + step * 0.5;
                emit(lvl, x, y, z, glow, x + Math.cos(a) * 0.35, y + head, z + Math.sin(a) * 0.35, 0, -0.1, 0);
            }
            emit(lvl, x, y, z, gold, x + (Math.random() - 0.5) * 0.5, y + head, z + (Math.random() - 0.5) * 0.5, 0, -0.1, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.0f, 1.0f);
        for (int step = 0; step <= 24; step++) {
            double t = Math.min(1.0, step / 18.0), ease = 1 - (1 - t) * (1 - t);
            for (int side = -1; side <= 1; side += 2) {
                double hv = 7.0 - 7.8 * ease, hu = side * (1.5 - 0.6 * ease);
                hand(c, hu, hv, 2.2, side * (0.2 + 1.0 * ease), 1.0 - 0.4 * ease, 0.1 * ease, gold, glow);
                c.line(glow, side * 1.8, 8.0, hu, hv + 0.5, 8, -0.1);
            }
        }
        for (int step = 0; step <= 24; step++) {
            wings(c, 0, 0, 1.3, Math.sin(step * 0.5), glow, gold);
            c.circle(gold, 0, 2.4, 0.3, 10, 0);
            c.pv(feather, (Math.random() - 0.5) * 3, 3.0, -0.2, 0, -0.1, 0);
            if (step % 4 == 0) c.pv(ParticleTypes.HEART, (Math.random() - 0.5) * 0.8, 0.5, 0.1, 0, 0.08, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f);
        }
        for (int i = 0; i < 60; i++) {
            double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
            emit(lvl, x, y, z, i % 2 == 0 ? gold : glow, x, y, z, sq * Math.cos(th) * 0.6, u * 0.6, sq * Math.sin(th) * 0.6);
        }
    }

    public static void heavengate(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(120);
        var gold = ParticleTypes.TOTEM_OF_UNDYING;
        var glow = ParticleTypes.END_ROD;
        var feather = it(Items.FEATHER);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.0f);
        for (int step = 0; step <= 20; step++) {
            double h = step * 0.35;
            for (int side = -1; side <= 1; side += 2) {
                c.p(glow, side * 1.6, h, 0);
                c.circle(gold, side * 1.6, h, 0.12, 4, 0);
            }
        }
        for (int i = 0; i <= 16; i++) {
            double a = Math.PI * i / 16.0;
            c.p(glow, Math.cos(a) * 1.6, 7.0 + Math.sin(a) * 1.0, 0);
            c.p(gold, Math.cos(a) * 1.5, 7.0 + Math.sin(a) * 0.9, 0);
        }
        for (int i = 0; i < 40; i++) c.disc(ParticleTypes.CLOUD, 0, 7.0, 1.4, 1, 0.05);
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.0f, 0.9f);
        for (int step = 0; step <= 12; step++) {
            for (int k = -4; k <= 4; k++) {
                double f = step / 12.0;
                c.p(gold, k * 0.5 * f, 7.0 * (1 - f), 0);
            }
        }
        for (int step = 0; step <= 14; step++) {
            double f = step / 14.0, v = 6.8 * (1 - f);
            c.line(glow, -0.5 + 0.2 * f, v, 0.5 + 0.2 * f, v, 3, 0.1);
            c.pv(feather, (Math.random() - 0.5) * 2.4, 6.5, 0, 0, -0.1, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.3f);
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.1f);
        }
        for (int i = 0; i < 50; i++) {
            emit(lvl, x, y, z, i % 2 == 0 ? gold : glow, x, y, z, (Math.random() - 0.5) * 0.8, Math.random() * 0.6, (Math.random() - 0.5) * 0.8);
        }
    }

    public static void deathgrip(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var bone = it(Items.BONE);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        var smoke = ParticleTypes.LARGE_SMOKE;
        var shard = blk(Blocks.BONE_BLOCK);
        Canvas c = Canvas.at(lvl, x, y, z, x, y - 1.0, z);
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 0.7f, 0.8f);
        for (int step = 0; step <= 26; step++) {
            double t = Math.min(1.0, step / 18.0), v = -3.0 + 3.4 * t, curl = step > 14 ? Math.min(1.0, (step - 14) / 8.0) : 0;
            figure(c, 0, 0, 1.0, 0.5, 0, white);
            hand(c, 0, v, 2.8, Math.sin(step * 0.6) * 0.08, 1.0 - 0.5 * curl, curl, bone, red);
            c.line(smoke, 0, -3.0, 0, v - 0.6, 6, 0);
            if (step % 3 == 0) c.pv(smoke, (Math.random() - 0.5) * 1.5, -0.5, 0, 0, 0.1, 0);
        }
        if (sound) {
            Timeline.sound(mc, Sfx.GROWL, 0.9f, 1.0f);
            Timeline.sound(mc, SoundEvents.TOTEM_USE, 1.0f, 1.0f);
        }
        for (int step = 0; step <= 12; step++) {
            for (int i = 0; i < 14; i++) {
                double a = Math.PI * 2 * i / 14.0, r = step * 0.35;
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(a) * r, y + 0.3, z + Math.sin(a) * r, Math.cos(a) * 0.1, 0.1, Math.sin(a) * 0.1);
                if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * r, y + 0.3, z + Math.sin(a) * r, 0, 0.05, 0);
            }
        }
        if (sound) Timeline.sound(mc, Sfx.SCREAM, 1.2f, 0.9f);
        for (int step = 0; step <= 10; step++) {
            double v = 0.4 - step * 0.5;
            hand(c, 0, v, 2.8, 0, 1.2, 0.4 + step * 0.05, smoke, red);
            for (int i = 0; i < 8; i++) c.pv(shard, (Math.random() - 0.5) * 2.4, v + (Math.random() - 0.5), 0, (Math.random() - 0.5) * 0.4, Math.random() * 0.3, 0);
        }
    }

    public static void hellmaw(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        var white = it(Items.WHITE_DYE);
        var red = it(Items.RED_DYE);
        var shard = blk(Blocks.BONE_BLOCK);
        Canvas c = Canvas.at(lvl, x, y, z, x, y + 1.2, z);
        if (sound) Timeline.sound(mc, SoundEvents.WITHER_SPAWN, 0.8f, 0.5f);
        for (int step = 0; step < 10; step++) {
            for (int i = 0; i < 8; i++) {
                double a = Math.random() * Math.PI * 2;
                emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * 2.2, y + Math.random() * 2.5, z + Math.sin(a) * 2.2, 0, 0.02, 0);
            }
        }
        for (int step = 0; step <= 30; step++) {
            double t = step / 30.0, s = 0.6 + 2.6 * (1 - (1 - t) * (1 - t)), jaw = 0.3 + 0.7 * Math.abs(Math.sin(step * 0.35));
            c.w0 = -2.5 - 1.0 * (1 - t);
            skull(c, 0, 0.8, s, jaw, white, red);
            double my = 0.8 - 0.3 * s - (0.12 + 0.5 * jaw) * s * 0.5;
            c.disc(ParticleTypes.FLAME, 0, my, 0.28 * s, 8, 0.05);
            c.pv(ParticleTypes.FLAME, (Math.random() - 0.5) * 0.4 * s, my, 0.1, 0, 0.02, 0.35);
            c.pv(ParticleTypes.LAVA, (Math.random() - 0.5) * 0.4 * s, my, 0.1, 0, 0.02, 0.2);
            if (sound && step == 12) {
                Timeline.sound(mc, Sfx.ROAR, 1.0f, 1.0f);
                Timeline.sound(mc, Sfx.SCREAM, 1.2f, 1.0f);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.TOTEM_USE, 1.0f, 1.0f);
        for (int i = 0; i < 80; i++) {
            double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
            double d = i % 2 == 0 ? 0.6 : 0.3;
            c.pv(i % 4 == 0 ? shard : (i % 4 == 1 ? ParticleTypes.FLAME : (i % 4 == 2 ? ParticleTypes.TOTEM_OF_UNDYING : ParticleTypes.LARGE_SMOKE)), 0, 1.0, -2.5, sq * Math.cos(th) * d, u * d, sq * Math.sin(th) * d);
        }
    }
}
