package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.NewEffects.snd;

public class EvFxA {

    private static double rnd() { return (Math.random() - 0.5); }

    public static void voidtrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 4; i++) emit(lvl, x, y, z, ParticleTypes.PORTAL, x + rnd() * 0.3, y + rnd() * 0.3, z + rnd() * 0.3, rnd() * 0.2, rnd() * 0.2, rnd() * 0.2);
        emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 0, 0.01, 0);
    }

    public static void startrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 2; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + rnd() * 0.2, y + rnd() * 0.2, z + rnd() * 0.2, 0, 0, 0);
        emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, rnd() * 0.1, 0.05, rnd() * 0.1);
    }

    public static void glitchtrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 3; i++) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + rnd() * 0.5, y + rnd() * 0.5, z + rnd() * 0.5, 0, 0, 0);
        for (int i = 0; i < 2; i++) emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y, z, rnd() * 0.3, rnd() * 0.3, rnd() * 0.3);
    }

    public static void ghosttrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 2; i++) emit(lvl, x, y, z, ParticleTypes.SOUL, x + rnd() * 0.2, y, z + rnd() * 0.2, 0, 0.03, 0);
        emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y, z, 0, 0.02, 0);
    }

    public static void rainbowtrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (int i = 0; i < 3; i++) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[(int) (Math.random() * dyes.length)]);
            emit(lvl, x, y, z, opt, x + rnd() * 0.3, y + rnd() * 0.3, z + rnd() * 0.3, 0, 0, 0);
        }
    }

    public static void voidburst(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y, z, Math.cos(a) * 0.8, rnd() * 0.5, Math.sin(a) * 0.8);
        }
        for (int i = 0; i < 8; i++) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y, z, rnd() * 0.4, 0.1 + Math.random() * 0.2, rnd() * 0.4);
        if (sound) snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.1f, 0.8f);
    }

    public static void implosion(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(14);
        for (int step = 0; step <= 8; step++) {
            double r = 1.8 * (1 - step / 8.0);
            for (int i = 0; i < 16; i++) {
                double a = (Math.PI * 2 * i) / 16.0;
                emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * r, y, z + Math.sin(a) * r, -Math.cos(a) * 0.1, 0, -Math.sin(a) * 0.1);
            }
        }
        for (int i = 0; i < 12; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, rnd() * 0.5, rnd() * 0.5, rnd() * 0.5);
        if (sound) snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 0.6f);
    }

    public static void ripplering(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(14);
        for (int step = 1; step <= 6; step++) {
            for (int i = 0; i < 20; i++) {
                double a = (Math.PI * 2 * i) / 20.0;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * step * 0.4, y - 0.5, z + Math.sin(a) * step * 0.4, 0, 0, 0);
            }
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 0.8f);
    }

    public static void starburst(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 16; i++) {
            double u = Math.random() * 2 - 1, th = Math.random() * Math.PI * 2, sq = Math.sqrt(1 - u * u);
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, sq * Math.cos(th) * 0.5, u * 0.5, sq * Math.sin(th) * 0.5);
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, sq * Math.cos(th) * 0.3, u * 0.3, sq * Math.sin(th) * 0.3);
        }
        if (sound) snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.2f, 1.0f);
    }

    public static void glitchpop(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int b = 0; b < 5; b++) {
            double bx = x + rnd() * 1.2, by = y + rnd() * 1.0, bz = z + rnd() * 1.2;
            for (int i = 0; i < 4; i++) emit(lvl, x, y, z, i % 2 == 0 ? ParticleTypes.PORTAL : ParticleTypes.ELECTRIC_SPARK, bx + (i % 2) * 0.12, by + (i / 2) * 0.12, bz, 0, 0, 0);
        }
        for (int i = 0; i <= 8; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x - 0.5 + i * 0.125, y, z, 0, 0, 0);
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.6f, 0.6f);
    }

    public static void bloodsplash(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var blood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        for (int i = 0; i < 20; i++) emit(lvl, x, y, z, blood, x, y, z, rnd() * 0.6, Math.random() * 0.4, rnd() * 0.6);
        for (int i = 0; i < 6; i++) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, rnd() * 0.5, rnd() * 0.5, rnd() * 0.5);
        if (sound) snd(mc, SoundEvents.STONE_BREAK, 1.0f, 0.5f);
    }

    public static void glassburst(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var glass = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.GLASS.defaultBlockState());
        for (int i = 0; i < 18; i++) emit(lvl, x, y, z, glass, x, y, z, rnd() * 0.6, Math.random() * 0.4, rnd() * 0.6);
        for (int i = 0; i < 6; i++) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, rnd() * 0.5, rnd() * 0.5, rnd() * 0.5);
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 0.6f);
    }

    public static void screamring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(10);
        for (int step = 1; step <= 5; step++) {
            for (int i = 0; i < 20; i++) {
                double a = (Math.PI * 2 * i) / 20.0;
                emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * step * 0.35, y - 0.3, z + Math.sin(a) * step * 0.35, Math.cos(a) * 0.03, 0.02, Math.sin(a) * 0.03);
            }
        }
        if (sound) snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.6f);
    }

    public static void heartcrack(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        for (int i = 0; i < 40; i++) {
            double t = Math.PI * 2 * i / 40.0;
            double hx = 16 * Math.pow(Math.sin(t), 3);
            double hy = 13 * Math.cos(t) - 5 * Math.cos(2 * t) - 2 * Math.cos(3 * t) - Math.cos(4 * t);
            emit(lvl, x, y, z, red, x + hx * 0.04, y + 0.6 + hy * 0.04, z, (hx < 0 ? -1 : 1) * 0.08, 0.02, 0);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 0.7f);
    }

    public static void zapring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 16; i++) {
            double a = (Math.PI * 2 * i) / 16.0;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.5, 0.05, Math.sin(a) * 0.5);
        }
        for (int i = 0; i < 6; i++) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, rnd() * 0.5, rnd() * 0.5, rnd() * 0.5);
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.4f, 0.5f);
    }
}
