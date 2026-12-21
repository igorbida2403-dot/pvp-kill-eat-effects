package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxHit {
    private static void impact(ClientLevel lvl, Canvas c, double x, double y, double z, net.minecraft.core.particles.ParticleOptions col, int n) {
        for (int i = 0; i < n; i++) {
            double a = Math.PI * 2 * i / n;
            c.pv(ParticleTypes.CRIT, 0, 0, 0.1, Math.cos(a) * 0.5, Math.sin(a) * 0.5, 0.1);
            if (i % 2 == 0) c.pv(col, 0, 0, 0.1, Math.cos(a) * 0.3, Math.sin(a) * 0.3, 0.1);
        }
    }

    public static void monsterhand(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(20);
        var red = it(Items.RED_DYE);
        var fire = ParticleTypes.SOUL_FIRE_FLAME;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 12; step++) {
            double t = step / 12.0, u = -4.5 + 5.0 * t, ang = 1.2 - 0.9 * t;
            hand(c, u, 0.2 * Math.sin(t * 3.0), 2.0, ang, 1.0, 0.05, fire, red);
            c.pv(ParticleTypes.LARGE_SMOKE, u - 0.6, 0, 0, -0.1, 0, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.6f, 1.0f);
            Timeline.sound(mc, SoundEvents.STONE_BREAK, 0.7f, 1.0f);
        }
        impact(lvl, c, x, y, z, red, 18);
        for (int i = 0; i < 8; i++) c.pv(blk(Blocks.REDSTONE_BLOCK), 0, 0, 0.2, (Math.random() - 0.5) * 0.5, Math.random() * 0.3, 0.2);
    }

    public static void demonfist(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(22);
        var red = it(Items.RED_DYE);
        var fire = ParticleTypes.FLAME;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 8; step++) {
            double t = step / 8.0, v = 4.5 * (1 - t * t) + 0.4;
            fist(c, 0, v, 2.2, 0, fire, red);
            c.pv(ParticleTypes.LARGE_SMOKE, 0, v + 1.2, 0, 0, 0.05, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 0.9f, 1.0f);
            Timeline.sound(mc, SoundEvents.FIRECHARGE_USE, 0.7f, 0.8f);
        }
        for (int step = 0; step < 4; step++) fist(c, 0, 0.4, 2.2 - step * 0.05, 0, fire, red);
        var rock = blk(Blocks.STONE);
        for (int i = 0; i < 24; i++) {
            double a = Math.PI * 2 * i / 24.0;
            emit(lvl, x, y, z, rock, x + Math.cos(a) * 0.4, y - 0.2, z + Math.sin(a) * 0.4, Math.cos(a) * 0.4, 0.3, Math.sin(a) * 0.4);
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * 0.6, y - 0.2, z + Math.sin(a) * 0.6, Math.cos(a) * 0.2, 0.05, Math.sin(a) * 0.2);
        }
        impact(lvl, c, x, y, z, red, 14);
    }

    public static void shadowtendril(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(18);
        var purple = it(Items.PURPLE_DYE);
        var smoke = ParticleTypes.LARGE_SMOKE;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 12; step++) {
            double t = step / 12.0, ang = -1.4 + 2.2 * t;
            for (int j = 0; j <= 16; j++) {
                double f = j / 16.0, r = 3.4 * f, wave = Math.sin(f * 8 - step * 0.9) * 0.25 * f;
                double u = -3.2 + Math.cos(ang) * r - Math.sin(ang) * wave, v = 2.4 + Math.sin(ang) * r + Math.cos(ang) * wave - 2.4 * f * 0.4;
                c.p(j % 2 == 0 ? smoke : purple, u, v, 0);
                if (j == 16) c.p(ParticleTypes.SOUL_FIRE_FLAME, u, v, 0.05);
            }
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.5f, 0.9f);
            Timeline.sound(mc, SoundEvents.SOUL_SAND_BREAK, 1.0f, 0.8f);
        }
        impact(lvl, c, x, y, z, purple, 16);
    }

    public static void skeletonpunch(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(18);
        var bone = it(Items.BONE);
        var red = it(Items.RED_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 9; step++) {
            double t = step / 9.0;
            c.w0 = 3.0 * (1 - t * t);
            fist(c, 0, 0, 0.8 + 1.4 * t, 0, bone, red);
            c.pv(ParticleTypes.CLOUD, 0, 0, 0.5, 0, 0, 0.1);
        }
        c.w0 = 0;
        if (sound) {
            Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.6f, 1.0f);
            Timeline.sound(mc, SoundEvents.STONE_BREAK, 0.8f, 1.0f);
        }
        var shard = blk(Blocks.BONE_BLOCK);
        for (int i = 0; i < 16; i++) c.pv(i % 2 == 0 ? shard : bone, 0, 0, 0.2, (Math.random() - 0.5) * 0.7, (Math.random() - 0.5) * 0.7, 0.3);
        impact(lvl, c, x, y, z, bone, 14);
    }

    public static void snowball(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(18);
        var ice = blk(Blocks.BLUE_ICE);
        var red = it(Items.RED_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 11; step++) {
            double t = step / 11.0, u = -4.0 + 4.0 * t, v = 1.5 * Math.sin(t * Math.PI) - 0.2;
            c.disc(ParticleTypes.CLOUD, u, v, 0.25, 5, 0);
            c.disc(ParticleTypes.SNOWFLAKE, u, v, 0.3, 4, 0);
            c.pv(ParticleTypes.SNOWFLAKE, u - 0.3, v, 0, -0.05, 0, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.3f, 0.7f);
            Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.6f, 0.5f);
        }
        for (int i = 0; i < 30; i++) {
            double a = Math.random() * Math.PI * 2;
            c.pv(i % 3 == 0 ? ice : ParticleTypes.SNOWFLAKE, 0, 0, 0.1, Math.cos(a) * 0.4, Math.sin(a) * 0.4 + 0.1, 0.2);
        }
        for (int i = 0; i < 4; i++) c.pv(red, 0, 0.2, 0.1, (Math.random() - 0.5) * 0.3, 0.2, 0.1);
    }

    public static void candywhip(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(18);
        var red = it(Items.RED_DYE);
        var white = it(Items.WHITE_DYE);
        var green = it(Items.GREEN_DYE);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 12; step++) {
            double ang = -1.3 + 2.0 * step / 12.0;
            for (int k = 0; k <= 14; k++) {
                double r = 0.2 + k * 0.18;
                c.p(k % 2 == 0 ? red : white, -2.0 + Math.sin(ang) * r, -1.0 + Math.cos(ang) * r, 0);
            }
            c.p(ParticleTypes.END_ROD, -2.0 + Math.sin(ang) * 2.8, -1.0 + Math.cos(ang) * 2.8, 0.05);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.6f, 1.2f);
            Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.6f, 0.7f);
        }
        star5(c, 0, 0.2, 0.6, 0, ParticleTypes.TOTEM_OF_UNDYING, 3);
        for (int i = 0; i < 20; i++) {
            double a = Math.PI * 2 * i / 20.0;
            c.pv(i % 3 == 0 ? red : (i % 3 == 1 ? green : white), 0, 0, 0.1, Math.cos(a) * 0.35, Math.sin(a) * 0.35, 0.1);
        }
    }

    public static void lightningpunch(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(18);
        var spark = ParticleTypes.ELECTRIC_SPARK;
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 8; step++) {
            double t = step / 8.0;
            c.w0 = 0;
            fist(c, -3.0 + 3.0 * t, 0, 1.6, -Math.PI / 2, spark, ParticleTypes.END_ROD);
            c.pv(spark, -3.5 + 3.0 * t, 0, 0, -0.3, 0, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.8f, 0.5f);
            Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.6f, 1.0f);
        }
        double u = 0;
        for (double v = 6; v >= 0; v -= 0.3) {
            u += (Math.random() - 0.5) * 0.5;
            c.p(spark, u, v, 0.1);
            c.p(ParticleTypes.END_ROD, u, v, 0.1);
        }
        impact(lvl, c, x, y, z, spark, 20);
    }

    public static void comethit(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(16);
        var gold = it(Items.GOLD_NUGGET);
        Canvas c = Canvas.at(lvl, x, y, z, x, y, z);
        for (int step = 0; step <= 10; step++) {
            double t = step / 10.0, u = -5.0 + 5.0 * t, v = 5.0 - 5.0 * t;
            c.disc(ParticleTypes.FLAME, u, v, 0.3, 6, 0);
            c.p(ParticleTypes.END_ROD, u, v, 0.05);
            for (int k = 1; k <= 6; k++) c.p(k % 2 == 0 ? gold : ParticleTypes.LAVA, u - k * 0.3, v + k * 0.3, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.2f, 0.8f);
            Timeline.sound(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 0.7f, 1.0f);
        }
        star5(c, 0, 0, 0.7, 0, ParticleTypes.TOTEM_OF_UNDYING, 3);
        impact(lvl, c, x, y, z, gold, 20);
    }
}
