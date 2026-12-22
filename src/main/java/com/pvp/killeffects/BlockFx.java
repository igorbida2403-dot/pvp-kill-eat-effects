package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.NewEffects.snd;

public class BlockFx {

    private static double cx() { return Math.cos(NewEffects.YAW); }
    private static double cz() { return Math.sin(NewEffects.YAW); }

    public static void parry(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0, u = Math.cos(a) * 0.7, v = Math.sin(a) * 0.7;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + cx() * u, y + v, z + cz() * u, 0, 0, 0);
        }
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6);
        }
        emit(lvl, x, y, z, ParticleTypes.ENCHANTED_HIT, x, y, z, 0, 0, 0);
        if (sound) {
            snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.5f, 1.0f);
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 0.8f);
        }
    }

    public static void barrier(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int ring = 1; ring <= 3; ring++) {
            for (int i = 0; i < 12 + ring * 6; i++) {
                double a = (Math.PI * 2 * i) / (12.0 + ring * 6), u = Math.cos(a) * ring * 0.3, v = Math.sin(a) * ring * 0.3;
                emit(lvl, x, y, z, ring % 2 == 0 ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.END_ROD, x + cx() * u, y + v, z + cz() * u, 0, 0, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.4f, 0.8f);
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 0.8f);
        }
    }

    public static void reflect(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 28; i++) {
            double a = (Math.PI * 2 * i) / 28.0;
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, Math.cos(a) * 0.5, 0.02, Math.sin(a) * 0.5);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.3, 0.02, Math.sin(a) * 0.3);
        }
        emit(lvl, x, y, z, ParticleTypes.ENCHANTED_HIT, x, y, z, 0, 0, 0);
        if (sound) {
            snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.8f, 1.0f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.6f, 0.7f);
        }
    }

    public static void ironwall(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var iron = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.IRON_BLOCK.defaultBlockState());
        for (int i = 0; i < 16; i++) {
            emit(lvl, x, y, z, iron, x, y, z, (Math.random() - 0.5) * 0.5, Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6);
        }
        for (int i = 0; i < 2; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y, z, 0, 0.04, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.STONE_BREAK, 0.8f, 1.0f);
            snd(mc, SoundEvents.BELL_BLOCK, 0.6f, 0.8f);
        }
    }

    public static void holy(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int k = 0; k < 6; k++) {
            double a = (Math.PI * 2 * k) / 6.0;
            for (int j = 1; j <= 5; j++) {
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * j * 0.12, y + 0.3 + j * 0.15, z + Math.sin(a) * j * 0.12, 0, 0.03, 0);
            }
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, (Math.random() - 0.5) * 0.4, 0.2 + Math.random() * 0.2, (Math.random() - 0.5) * 0.4);
        }
        for (int i = 0; i < 3; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.5, y, z + (Math.random() - 0.5) * 0.5, 0, 0.08, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 1.4f, 1.0f);
            snd(mc, SoundEvents.BELL_BLOCK, 1.3f, 0.8f);
        }
    }

    public static void frostshield(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ice, x, y, z, (Math.random() - 0.5) * 0.5, Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 20; i++) {
            double a = (Math.PI * 2 * i) / 20.0, u = Math.cos(a) * 0.7, v = Math.sin(a) * 0.7;
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + cx() * u, y + v, z + cz() * u, 0, 0, 0);
            if (i % 4 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + cx() * u, y + v, z + cz() * u, 0, 0, 0);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.6f, 1.0f);
    }

    public static void fxBlock(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.BLOCK_SOUND;
        Timeline.begin();
        try {
            switch (mode) {
                case "parry" -> parry(mc, lvl, x, y, z, s);
                case "barrier" -> barrier(mc, lvl, x, y, z, s);
                case "reflect" -> reflect(mc, lvl, x, y, z, s);
                case "ironwall" -> ironwall(mc, lvl, x, y, z, s);
                case "holy" -> holy(mc, lvl, x, y, z, s);
                case "frostshield" -> frostshield(mc, lvl, x, y, z, s);
                case "bonewall" -> HorrorFxB.bonewall(mc, lvl, x, y, z, s);
                case "curseshield" -> HorrorFxB.curseshield(mc, lvl, x, y, z, s);
                case "angelshield" -> FxBlockB.angelshield(mc, lvl, x, y, z, s);
                case "holly" -> FxBlockB.holly(mc, lvl, x, y, z, s);
                case "runeward" -> FxBlockC.runeward(mc, lvl, x, y, z, s);
                case "mirrorshield" -> FxBlockC.mirrorshield(mc, lvl, x, y, z, s);
            }
        } finally {
            Timeline.end(lvl, NewEffects.DURATION);
        }
    }
}
