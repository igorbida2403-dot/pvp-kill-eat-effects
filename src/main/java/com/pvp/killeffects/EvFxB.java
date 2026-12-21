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

public class EvFxB {

    private static double rnd() { return (Math.random() - 0.5); }

    public static void woodshatter(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var wood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.OAK_PLANKS.defaultBlockState());
        for (int i = 0; i < 24; i++) emit(lvl, x, y, z, wood, x, y, z, rnd() * 0.7, Math.random() * 0.4, rnd() * 0.7);
        for (int i = 0; i < 10; i++) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, rnd() * 0.6, rnd() * 0.6, rnd() * 0.6);
        for (int i = 0; i < 4; i++) emit(lvl, x, y, z, ParticleTypes.CLOUD, x, y, z, rnd() * 0.2, 0.05, rnd() * 0.2);
        if (sound) {
            snd(mc, SoundEvents.STONE_BREAK, 1.2f, 0.8f);
            snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.8f, 0.8f);
        }
    }

    public static void ironsplinter(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var iron = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.IRON_BLOCK.defaultBlockState());
        for (int i = 0; i < 18; i++) emit(lvl, x, y, z, iron, x, y, z, rnd() * 0.7, Math.random() * 0.4, rnd() * 0.7);
        for (int i = 0; i < 14; i++) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, rnd() * 0.8, rnd() * 0.8, rnd() * 0.8);
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.3f, 0.9f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.6f, 0.8f);
        }
    }

    public static void cursebreak(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(12);
        for (int i = 0; i < 16; i++) emit(lvl, x, y, z, ParticleTypes.WITCH, x, y, z, rnd() * 0.6, rnd() * 0.6, rnd() * 0.6);
        for (int step = 0; step <= 6; step++) {
            double r = 1.4 * (1 - step / 6.0);
            for (int i = 0; i < 14; i++) {
                double a = (Math.PI * 2 * i) / 14.0;
                emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * r, y, z + Math.sin(a) * r, -Math.cos(a) * 0.1, 0, -Math.sin(a) * 0.1);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.0f);
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.8f);
        }
    }

    public static void boomshield(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var wood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.OAK_PLANKS.defaultBlockState());
        emit(lvl, x, y, z, ParticleTypes.EXPLOSION_EMITTER, x, y, z, 0, 0, 0);
        for (int i = 0; i < 16; i++) {
            double a = (Math.PI * 2 * i) / 16.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y, z, Math.cos(a) * 0.4, 0.1, Math.sin(a) * 0.4);
        }
        for (int i = 0; i < 10; i++) emit(lvl, x, y, z, wood, x, y, z, rnd() * 0.7, Math.random() * 0.4, rnd() * 0.7);
        if (sound) {
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.2f, 0.7f);
            snd(mc, SoundEvents.STONE_BREAK, 1.0f, 0.8f);
        }
    }

    public static void windtrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 3; i++) emit(lvl, x, y, z, ParticleTypes.CLOUD, x + rnd() * 0.4, y + rnd() * 0.3, z + rnd() * 0.4, 0, 0, 0);
        for (int i = 0; i < 2; i++) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + rnd() * 0.3, y, z + rnd() * 0.3, 0, 0, 0);
    }

    public static void firetrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 4; i++) emit(lvl, x, y, z, ParticleTypes.FLAME, x + rnd() * 0.4, y + rnd() * 0.3, z + rnd() * 0.4, 0, 0.01, 0);
        for (int i = 0; i < 2; i++) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y, z, 0, 0.02, 0);
    }

    public static void sparkstream(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 4; i++) emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + rnd() * 0.5, y + rnd() * 0.4, z + rnd() * 0.5, 0, 0, 0);
        emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, rnd() * 0.1, 0.05, rnd() * 0.1);
    }

    public static void soultrail(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 2; i++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + rnd() * 0.3, y, z + rnd() * 0.3, 0, 0.02, 0);
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + rnd() * 0.3, y, z + rnd() * 0.3, 0, 0.01, 0);
        }
    }

    public static void rainbowwing(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (int i = 0; i < 4; i++) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[(int) (Math.random() * dyes.length)]);
            emit(lvl, x, y, z, opt, x + rnd() * 0.8, y + rnd() * 0.3, z + rnd() * 0.8, 0, 0, 0);
        }
    }

    public static void dustring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 14; i++) {
            double a = (Math.PI * 2 * i) / 14.0;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x, y, z, Math.cos(a) * 0.15, 0.02, Math.sin(a) * 0.15);
        }
        if (sound) snd(mc, SoundEvents.STONE_BREAK, 0.8f, 0.3f);
    }

    public static void shockjump(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 16; i++) {
            double a = (Math.PI * 2 * i) / 16.0;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.3, 0.02, Math.sin(a) * 0.3);
        }
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.6f, 0.3f);
    }

    public static void flamejump(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 14; i++) {
            double a = (Math.PI * 2 * i) / 14.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y, z, Math.cos(a) * 0.2, 0.03, Math.sin(a) * 0.2);
        }
        if (sound) snd(mc, SoundEvents.FIRECHARGE_USE, 1.4f, 0.3f);
    }

    public static void windring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 14; i++) {
            double a = (Math.PI * 2 * i) / 14.0;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x, y, z, Math.cos(a) * 0.25, 0.02, Math.sin(a) * 0.25);
        }
        emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y + 0.2, z, 0, 0, 0);
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.7f, 0.3f);
    }

    public static void starjump(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 14; i++) {
            double a = (Math.PI * 2 * i) / 14.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.2, 0.03, Math.sin(a) * 0.2);
        }
        for (int i = 0; i < 6; i++) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, rnd() * 0.3, 0.15, rnd() * 0.3);
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 0.4f);
    }
}
