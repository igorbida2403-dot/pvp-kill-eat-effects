package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class SrvFx {
    private static double r() {
        return Math.random() - 0.5;
    }

    public static void ashes(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(70);
        var ash = it(Items.BLACK_DYE);
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.7f);
        for (int step = 0; step < 36; step++) {
            for (int i = 0; i < 5; i++) {
                double a = Math.random() * Math.PI * 2, d = Math.random() * 0.6;
                emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.LARGE_SMOKE : ash, x + Math.cos(a) * d, y + step * 0.05, z + Math.sin(a) * d, 0, 0.05, 0);
            }
        }
        for (int i = 0; i < 24; i++) {
            double a = i * 0.5, h = i * 0.12;
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * 0.4, y + 0.5 + h, z + Math.sin(a) * 0.4, 0, 0.04, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 0.9f, 0.8f);
    }

    public static void tombstone(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(70);
        var stone = blk(Blocks.STONE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.STONE_BREAK, 1.0f, 0.6f);
        for (double h = 0; h <= 1.2; h += 0.1) {
            for (double w = -0.4; w <= 0.4; w += 0.1) c.p(stone, w, h, 0);
        }
        for (int i = 0; i <= 8; i++) {
            double a = Math.PI * i / 8.0;
            c.p(stone, Math.cos(a) * 0.4, 1.2 + Math.sin(a) * 0.25, 0);
        }
        c.line(ParticleTypes.END_ROD, 0, 0.5, 0, 1.0, 5, 0.03);
        c.line(ParticleTypes.END_ROD, -0.25, 0.8, 0.25, 0.8, 4, 0.03);
        if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 0.8f, 0.6f);
        for (int step = 0; step < 24; step++) {
            for (int side = -1; side <= 1; side += 2) c.pv(ParticleTypes.FLAME, side * 0.7, 0.2, 0.1, 0, 0.01, 0);
            c.pv(ParticleTypes.SOUL, (Math.random() - 0.5) * 0.4, 1.5 + step * 0.05, 0, 0, 0.03, 0);
        }
    }

    public static void soulrise(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(80);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 1.1f, 0.8f);
        for (int step = 0; step <= 40; step++) {
            double t = step / 40.0, v = t * 6.0, u = Math.sin(t * 9) * 0.3 * (1 - t);
            figure(c, u, v, 0.8 * (1 - t * 0.5), 1.0, Math.sin(step * 0.5), ParticleTypes.SOUL);
            c.pv(ParticleTypes.SOUL_FIRE_FLAME, u, v, 0, 0, 0.03, 0);
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + v, z, 0, 0.02, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 0.8f, 1.0f);
        for (int i = 0; i < 20; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 6.0, z, r() * 0.4, r() * 0.4, r() * 0.4);
    }

    public static void feathers(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(70);
        var feather = it(Items.FEATHER);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 0.8f);
        for (int step = 0; step < 36; step++) {
            for (int i = 0; i < 3; i++) emit(lvl, x, y, z, feather, x + r() * 3, y + 5.0, z + r() * 3, 0, -0.08, 0);
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + r() * 2, y + 0.2 + step * 0.05, z + r() * 2, 0, 0.03, 0);
        }
        for (int i = 0; i < 20; i++) {
            double a = Math.PI * 2 * i / 20.0;
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(a) * 0.5, y + 2.2, z + Math.sin(a) * 0.5, 0, 0, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 0.8f);
    }

    public static void bellcall(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(60);
        for (int wave = 0; wave < 3; wave++) {
            if (sound) Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.0f - wave * 0.15f, 0.9f);
            for (int step = 1; step <= 8; step++) {
                for (int i = 0; i < 18; i++) {
                    double a = Math.PI * 2 * i / 18.0;
                    emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * step * 0.4, y + 0.1, z + Math.sin(a) * step * 0.4, 0, 0.02, 0);
                }
                emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + r() * 0.3, y + step * 0.2, z + r() * 0.3, 0, 0.04, 0);
            }
        }
    }

    public static void lightbeam(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(50);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.2f);
        for (int step = 0; step <= 16; step++) {
            double head = 12 - step * 0.75;
            for (int i = 0; i < 6; i++) {
                double a = Math.PI * 2 * i / 6.0 + step * 0.4;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.3, y + head, z + Math.sin(a) * 0.3, 0, -0.2, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + head, z, 0, -0.1, 0);
        }
        for (int step = 1; step <= 8; step++) {
            for (int i = 0; i < 16; i++) {
                double a = Math.PI * 2 * i / 16.0;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * step * 0.4, y + 0.1, z + Math.sin(a) * step * 0.4, 0, 0.03, 0);
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.0f);
    }

    public static void fireworkpop(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(40);
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (double h = 0; h <= 5.5; h += 0.4) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + h, z, 0, 0.02, 0);
        if (sound) Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.2f, 0.9f);
        for (var d : dyes) {
            var opt = it(d);
            for (int i = 0; i < 8; i++) {
                double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
                emit(lvl, x, y, z, opt, x, y + 6.0, z, sq * Math.cos(th) * 0.45, u * 0.45, sq * Math.sin(th) * 0.45);
            }
        }
        for (int i = 0; i < 12; i++) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 6.0, z, r() * 0.7, r() * 0.7, r() * 0.7);
    }

    public static void portalarrive(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(60);
        Canvas c = Canvas.at(lvl, x, y, z, x, y + 1.1, z);
        if (sound) Timeline.sound(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.0f);
        for (int step = 1; step <= 10; step++) c.circle(ParticleTypes.PORTAL, 0, 0, 0.9 * step / 10.0, 24, 0);
        for (int step = 0; step < 14; step++) {
            c.disc(ParticleTypes.PORTAL, 0, 0, 1.0, 10, 0);
            c.pv(ParticleTypes.END_ROD, r() * 1.4, r() * 2.0, 0, 0, 0.02, 0);
        }
        for (int step = 10; step >= 1; step--) c.circle(ParticleTypes.PORTAL, 0, 0, 0.9 * step / 10.0, 24, 0);
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 0.8f, 1.5f);
    }

    public static void starlanding(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(50);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f);
        for (int step = 0; step <= 16; step++) {
            double t = step / 16.0, v = 8.0 * (1 - t) + 1.0, u = -3.0 * (1 - t);
            star5(c, u, v, 0.8, step * 0.2, ParticleTypes.TOTEM_OF_UNDYING, 3);
            c.disc(ParticleTypes.END_ROD, u, v, 0.3, 3, 0);
            c.pv(ParticleTypes.END_ROD, u + 0.4, v + 0.4, 0, 0.05, 0.05, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.2f);
        for (int i = 0; i < 30; i++) {
            double a = Math.PI * 2 * i / 30.0;
            emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.TOTEM_OF_UNDYING : ParticleTypes.END_ROD, x, y + 1.0, z, Math.cos(a) * 0.4, 0.2, Math.sin(a) * 0.4);
        }
    }

    public static void welcomewave(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(50);
        if (sound) Timeline.sound(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.3f);
        for (int step = 1; step <= 10; step++) {
            for (int i = 0; i < 14; i++) {
                double a = Math.PI * 2 * i / 14.0;
                emit(lvl, x, y, z, i % 3 == 0 ? ParticleTypes.HEART : ParticleTypes.END_ROD, x + Math.cos(a) * step * 0.35, y + 0.2 + step * 0.04, z + Math.sin(a) * step * 0.35, 0, 0.03, 0);
            }
        }
        for (int i = 0; i < 16; i++) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + r() * 0.6, y + 0.5, z + r() * 0.6, 0, 0.15, 0);
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.0f);
    }

    public static void bossblast(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(90);
        if (sound) {
            Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.6f, 1.0f);
            Timeline.sound(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 0.8f, 1.0f);
        }
        for (int k = 0; k < 4; k++) emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x + r() * 2, y + 1.0 + r(), z + r() * 2, 0, 0, 0);
        for (int step = 1; step <= 14; step++) {
            for (int i = 0; i < 24; i++) {
                double a = Math.PI * 2 * i / 24.0;
                emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.FLAME : ParticleTypes.CRIT, x + Math.cos(a) * step * 0.5, y + 0.2, z + Math.sin(a) * step * 0.5, 0, 0.05, 0);
            }
            for (int i = 0; i < 6; i++) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + r() * step * 0.2, y + step * 0.3, z + r() * step * 0.2, 0, 0.06, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.WITHER_SPAWN, 0.8f, 0.6f);
        for (int i = 0; i < 40; i++) {
            double a = i * 0.5;
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * 0.8, y + 1.0 + i * 0.2, z + Math.sin(a) * 0.8, 0, 0.06, 0);
        }
    }

    public static void dragonsoul(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(110);
        if (sound) Timeline.sound(mc, Sfx.ROAR, 0.8f, 0.9f);
        for (int step = 0; step <= 60; step++) {
            double t = step / 60.0, h = t * 12.0;
            for (int s = 0; s < 3; s++) {
                double a = step * 0.35 + s * Math.PI * 2 / 3, rr = 0.6 + t * 1.5;
                emit(lvl, x, y, z, s % 2 == 0 ? ParticleTypes.PORTAL : ParticleTypes.WITCH, x + Math.cos(a) * rr, y + h, z + Math.sin(a) * rr, 0, 0.05, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + h, z, 0, 0.05, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 0.7f);
        for (int step = 1; step <= 10; step++) {
            for (int i = 0; i < 20; i++) {
                double a = Math.PI * 2 * i / 20.0;
                emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * step * 0.6, y + 12.0, z + Math.sin(a) * step * 0.6, 0, 0.05, 0);
            }
        }
        for (int i = 0; i < 40; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 12.0, z, r() * 0.8, r() * 0.8, r() * 0.8);
    }

    public static void victorybeam(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        if (sound) Timeline.sound(mc, SoundEvents.BEACON_ACTIVATE, 1.2f, 1.1f);
        for (int step = 0; step <= 36; step++) {
            double h = step * 0.3;
            for (int k = 0; k < 6; k++) {
                double a = Math.PI * 2 * k / 6.0;
                emit(lvl, x, y, z, k % 2 == 0 ? ParticleTypes.TOTEM_OF_UNDYING : ParticleTypes.END_ROD, x + Math.cos(a) * 2.5, y + h, z + Math.sin(a) * 2.5, 0, 0.05, 0);
            }
        }
        for (int fw = 0; fw < 4; fw++) {
            if (sound) Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.0f);
            double fx = x + r() * 5, fz = z + r() * 5, top = y + 10 + Math.random() * 3;
            for (var d : dyes) {
                var opt = it(d);
                for (int i = 0; i < 6; i++) {
                    double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
                    emit(lvl, x, y, z, opt, fx, top, fz, sq * Math.cos(th) * 0.45, u * 0.45, sq * Math.sin(th) * 0.45);
                }
            }
        }
        if (sound) Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.0f);
    }

    public static void bossashes(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(100);
        var ash = it(Items.BLACK_DYE);
        if (sound) Timeline.sound(mc, SoundEvents.WITHER_SPAWN, 0.7f, 0.5f);
        for (int step = 0; step <= 50; step++) {
            double rr = 0.5 + step * 0.05;
            for (int i = 0; i < 6; i++) {
                double a = step * 0.3 + Math.PI * 2 * i / 6.0, h = step * 0.07 + Math.random() * 0.6;
                emit(lvl, x, y, z, i % 2 == 0 ? ash : ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * rr, y + h, z + Math.sin(a) * rr, -Math.sin(a) * 0.05, 0.03, Math.cos(a) * 0.05);
            }
            if (step % 3 == 0) emit(lvl, x, y, z, ParticleTypes.FLAME, x + r() * rr, y + 0.2, z + r() * rr, 0, 0.1, 0);
        }
        if (sound) Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.5f);
        for (int i = 0; i < 24; i++) emit(lvl, x, y, z, ParticleTypes.SOUL, x + r() * 2, y + 0.5, z + r() * 2, 0, 0.1 + Math.random() * 0.1, 0);
    }
}
