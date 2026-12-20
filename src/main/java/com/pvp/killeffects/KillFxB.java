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

public class KillFxB {
    public static void star(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 2.3, r = 1.3;
        for (int k = 0; k < 5; k++) {
            double a1 = -Math.PI / 2 + k * 4 * Math.PI / 5;
            double a2 = -Math.PI / 2 + (k + 1) * 4 * Math.PI / 5;
            double x1 = x + Math.cos(a1) * r, y1 = cy + Math.sin(a1) * r;
            double x2 = x + Math.cos(a2) * r, y2 = cy + Math.sin(a2) * r;
            for (int j = 0; j <= 10; j++) {
                double f = j / 10.0;
                emit(lvl, x, y, z, ParticleTypes.END_ROD, x1 + (x2 - x1) * f, y1 + (y2 - y1) * f, z, 0, 0, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x1, y1, z, 0, 0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.3f, 1.5f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.2f);
        }
    }

    public static void volcano(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var magma = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MAGMA_BLOCK.defaultBlockState());
        for (int i = 0; i < 50; i++) {
            emit(lvl, x, y, z, ParticleTypes.LAVA, x, y + 0.3, z, (Math.random() - 0.5) * 0.4, 0.4 + Math.random() * 0.5, (Math.random() - 0.5) * 0.4);
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y + 0.3, z, (Math.random() - 0.5) * 0.2, 0.3 + Math.random() * 0.4, (Math.random() - 0.5) * 0.2);
            if (i % 2 == 0) emit(lvl, x, y, z, magma, x, y + 0.5, z, (Math.random() - 0.5) * 0.7, 0.3 + Math.random() * 0.6, (Math.random() - 0.5) * 0.7);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 1.0, z, (Math.random() - 0.5) * 0.2, 0.2, (Math.random() - 0.5) * 0.2);
        }
        if (sound) {
            snd(mc, SoundEvents.FIRECHARGE_USE, 1.4f, 0.5f);
            snd(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.7f);
        }
    }

    public static void shatter(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        var glass = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.GLASS.defaultBlockState());
        for (int i = 0; i < 56; i++) {
            double a = Math.random() * Math.PI * 2, sp = 0.3 + Math.random() * 0.6;
            emit(lvl, x, y, z, i % 2 == 0 ? ice : glass, x, y + 1.0, z, Math.cos(a) * sp, 0.2 + Math.random() * 0.6, Math.sin(a) * sp);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x, y + 1.0, z, Math.cos(a) * sp * 0.5, 0.1, Math.sin(a) * sp * 0.5);
        }
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 1.0, z, Math.cos(a) * 0.9, 0.05, Math.sin(a) * 0.9);
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 1.0f);
            snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 0.9f, 0.8f);
        }
    }

    public static void thunderstorm(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 36; i++) {
            double a = Math.random() * Math.PI * 2, r = Math.random() * 2.2;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + Math.cos(a) * r, y + 5.0, z + Math.sin(a) * r, 0, 0, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + Math.cos(a) * r, y + 4.8, z + Math.sin(a) * r, 0, 0, 0);
        }
        for (int k = 0; k < 3; k++) {
            double a = (Math.PI * 2 * k) / 3.0 + Math.random() * 0.5;
            LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl);
            b.setPos(x + Math.cos(a) * 1.5, y, z + Math.sin(a) * 1.5);
            b.setVisualOnly(true);
            lvl.addEntity(b);
        }
        for (int i = 0; i < 30; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y + 0.3, z, (Math.random() - 0.5) * 0.9, Math.random() * 0.5, (Math.random() - 0.5) * 0.9);
        }
        if (sound) {
            snd(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.8f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.6f, 0.4f);
        }
    }

    public static void crown(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        double cy = y + 2.4;
        var gold = new ItemParticleOption(ParticleTypes.ITEM, Items.GOLD_NUGGET);
        for (int i = 0; i < 40; i++) {
            double a = (Math.PI * 2 * i) / 40.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.7, cy, z + Math.sin(a) * 0.7, 0, 0, 0);
        }
        for (int sp = 0; sp < 5; sp++) {
            double a = (Math.PI * 2 * sp) / 5.0;
            for (int j = 1; j <= 4; j++) {
                emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(a) * 0.7, cy + j * 0.12, z + Math.sin(a) * 0.7, 0, 0.01, 0);
            }
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.7, cy + 0.65, z + Math.sin(a) * 0.7, 0, 0.02, 0);
        }
        for (int i = 0; i < 20; i++) {
            emit(lvl, x, y, z, gold, x + (Math.random() - 0.5) * 1.2, cy + 0.3, z + (Math.random() - 0.5) * 1.2, 0, -0.12, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.4f, 1.4f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.4f);
            snd(mc, SoundEvents.BELL_BLOCK, 1.0f, 1.8f);
        }
    }

    public static void tsunami(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var lapis = new ItemParticleOption(ParticleTypes.ITEM, Items.LAPIS_LAZULI);
        var prism = new ItemParticleOption(ParticleTypes.ITEM, Items.PRISMARINE_SHARD);
        for (int ring = 0; ring < 3; ring++) {
            for (int i = 0; i < 30; i++) {
                double a = (Math.PI * 2 * i) / 30.0, sp = 0.35 + ring * 0.3;
                emit(lvl, x, y, z, ring == 1 ? prism : lapis, x, y + 0.2 + ring * 0.2, z, Math.cos(a) * sp, 0.15 + ring * 0.05, Math.sin(a) * sp);
                if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.CLOUD, x, y + 0.3, z, Math.cos(a) * sp * 0.8, 0.1, Math.sin(a) * sp * 0.8);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.1f, 0.7f);
            snd(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 0.8f);
            snd(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 0.7f, 0.5f);
        }
    }

    public static void reaper(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i <= 24; i++) {
            double t = i / 24.0;
            double a = -Math.PI * 0.15 + t * Math.PI * 1.1;
            double px = x + Math.cos(a) * 1.4, py = y + 1.0 + Math.sin(a) * 1.4;
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, px, py, z, 0, 0.01, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.CRIT, px, py, z, 0, 0, 0);
        }
        emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y + 1.0, z, 0, 0, 0);
        for (int i = 0; i < 20; i++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + (Math.random() - 0.5) * 1.0, y + 0.3, z + (Math.random() - 0.5) * 1.0, 0, 0.08 + Math.random() * 0.08, 0);
            if (i % 3 == 0) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + (Math.random() - 0.5) * 0.8, y + 0.5, z + (Math.random() - 0.5) * 0.8, 0, 0.05, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.7f);
            snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.8f, 1.0f);
            snd(mc, SoundEvents.WITHER_SPAWN, 0.5f, 0.4f);
        }
    }
}
