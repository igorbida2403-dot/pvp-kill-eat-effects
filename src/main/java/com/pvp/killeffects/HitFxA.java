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

public class HitFxA {
    public static void slash(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int l = -1; l <= 1; l++) {
            for (int j = 0; j <= 8; j++) {
                double t = j / 8.0 * 2 - 1;
                emit(lvl, x, y, z, ParticleTypes.CRIT, x + t * 0.7 + l * 0.18, y + t * 0.7 - l * 0.1, z, 0, 0, 0);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.ENCHANTED_HIT, x + t * 0.7 + l * 0.18, y + t * 0.7 - l * 0.1, z, 0, 0, 0);
            }
        }
        emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y, z, 0, 0, 0);
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.0f, 0.7f);
    }

    public static void sparks(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 20; i++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.6);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5);
        }
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.4f, 0.5f);
    }

    public static void fireburst(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 12; i++) {
            double a = (Math.PI * 2 * i) / 12.0;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y, z, Math.cos(a) * 0.25, 0.05, Math.sin(a) * 0.25);
        }
        for (int i = 0; i < 3; i++) {
            emit(lvl, x, y, z, ParticleTypes.LAVA, x, y, z, 0, 0, 0);
        }
        if (sound) snd(mc, SoundEvents.FIRECHARGE_USE, 1.2f, 0.4f);
    }

    public static void frostbite(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ICE.defaultBlockState());
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, ice, x, y, z, (Math.random() - 0.5) * 0.5, Math.random() * 0.4, (Math.random() - 0.5) * 0.5);
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x, y, z, (Math.random() - 0.5) * 0.4, Math.random() * 0.3, (Math.random() - 0.5) * 0.4);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 0.5f);
    }

    public static void zap(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int branch = 0; branch < 3; branch++) {
            double px = x, py = y + 0.7, pz = z;
            double dirx = (Math.random() - 0.5) * 0.35, dirz = (Math.random() - 0.5) * 0.35;
            for (int j = 0; j < 7; j++) {
                emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, px, py, pz, 0, 0, 0);
                if (j % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, pz, 0, 0, 0);
                px += dirx + (Math.random() - 0.5) * 0.2;
                pz += dirz + (Math.random() - 0.5) * 0.2;
                py -= 0.2;
            }
        }
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.8f, 0.5f);
    }

    public static void ripple(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 24; i++) {
            double a = (Math.PI * 2 * i) / 24.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.2, 0, Math.sin(a) * 0.2);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.35, 0, Math.sin(a) * 0.35);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 0.5f);
    }

    public static void shadow(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 14; i++) {
            emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y, z, (Math.random() - 0.5) * 0.3, 0.05 + Math.random() * 0.15, (Math.random() - 0.5) * 0.3);
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y, z, (Math.random() - 0.5) * 0.2, 0.05, (Math.random() - 0.5) * 0.2);
        }
        if (sound) snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 0.6f);
    }

    public static void stardust(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 16; i++) {
            double a = (Math.PI * 2 * i) / 16.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.3, Math.sin(a) * 0.3, 0);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.8f, 0.5f);
    }

    public static void hearts(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE);
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x + (Math.random() - 0.5) * 0.6, y + 0.2, z + (Math.random() - 0.5) * 0.6, 0, 0.08, 0);
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, red, x, y, z, (Math.random() - 0.5) * 0.4, Math.random() * 0.3, (Math.random() - 0.5) * 0.4);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 0.4f);
    }

    public static void coins(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var nugget = new ItemParticleOption(ParticleTypes.ITEM, Items.GOLD_NUGGET);
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, nugget, x, y, z, (Math.random() - 0.5) * 0.5, 0.15 + Math.random() * 0.3, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 3; i++) {
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, (Math.random() - 0.5) * 0.3, 0.2, (Math.random() - 0.5) * 0.3);
        }
        if (sound) snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.4f, 0.5f);
    }

    public static void bloodsplat(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
        for (int i = 0; i < 18; i++) {
            emit(lvl, x, y, z, red, x, y, z, (Math.random() - 0.5) * 0.5, Math.random() * 0.4, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 4; i++) {
            emit(lvl, x, y, z, ParticleTypes.CRIT, x, y, z, (Math.random() - 0.5) * 0.4, 0.2, (Math.random() - 0.5) * 0.4);
        }
        if (sound) snd(mc, SoundEvents.STONE_BREAK, 1.0f, 0.5f);
    }

    public static void venom(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var drip = new ItemParticleOption(ParticleTypes.ITEM, Items.LIME_DYE);
        for (int i = 0; i < 8; i++) {
            emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + (Math.random() - 0.5) * 0.6, y + Math.random() * 0.4, z + (Math.random() - 0.5) * 0.6, 0, 0.02, 0);
        }
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, drip, x + (Math.random() - 0.5) * 0.5, y, z + (Math.random() - 0.5) * 0.5, 0, -0.05, 0);
        }
        if (sound) snd(mc, SoundEvents.SOUL_SAND_BREAK, 1.6f, 0.4f);
    }

    public static void crescent(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i <= 12; i++) {
            double t = i / 12.0;
            double a = -Math.PI / 3 + t * 2 * Math.PI / 3;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.8 - 0.4, y + Math.sin(a) * 0.8, z, 0, 0, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.CRIT, x + Math.cos(a) * 0.8 - 0.4, y + Math.sin(a) * 0.8, z, 0, 0, 0);
        }
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.2f, 0.6f);
    }

    public static void shockring(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 20; i++) {
            double a = (Math.PI * 2 * i) / 20.0;
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y, z, Math.cos(a) * 0.25, Math.sin(a) * 0.25, 0);
            if (i % 2 == 0) emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.15, Math.sin(a) * 0.15, 0);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 0.4f);
    }

    public static void embers(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 10; i++) {
            emit(lvl, x, y, z, ParticleTypes.FLAME, x, y, z, (Math.random() - 0.5) * 0.2, 0.05 + Math.random() * 0.1, (Math.random() - 0.5) * 0.2);
        }
        for (int i = 0; i < 2; i++) {
            emit(lvl, x, y, z, ParticleTypes.LAVA, x, y, z, 0, 0, 0);
        }
        for (int i = 0; i < 4; i++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y, z, (Math.random() - 0.5) * 0.1, 0.06, (Math.random() - 0.5) * 0.1);
        }
        if (sound) snd(mc, SoundEvents.FIRECHARGE_USE, 1.5f, 0.3f);
    }

    public static void confettihit(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (int i = 0; i < 14; i++) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[i % dyes.length]);
            emit(lvl, x, y, z, opt, x, y, z, (Math.random() - 0.5) * 0.5, 0.1 + Math.random() * 0.25, (Math.random() - 0.5) * 0.5);
        }
        if (sound) snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.7f, 0.4f);
    }

    public static void runehit(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 16; i++) {
            emit(lvl, x, y, z, ParticleTypes.ENCHANT, x + (Math.random() - 0.5) * 0.6, y + (Math.random() - 0.5) * 0.4, z + (Math.random() - 0.5) * 0.6, (Math.random() - 0.5) * 0.5, 0.2, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.WITCH, x, y, z, (Math.random() - 0.5) * 0.3, 0.1, (Math.random() - 0.5) * 0.3);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 0.4f);
    }

    public static void blossom(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var petal = new ItemParticleOption(ParticleTypes.ITEM, Items.PINK_DYE);
        for (int i = 0; i < 14; i++) {
            emit(lvl, x, y, z, petal, x, y, z, (Math.random() - 0.5) * 0.3, 0.05 + Math.random() * 0.15, (Math.random() - 0.5) * 0.3);
        }
        for (int i = 0; i < 2; i++) {
            emit(lvl, x, y, z, ParticleTypes.HEART, x, y + 0.2, z, 0, 0.06, 0);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.9f, 0.4f);
    }
}
