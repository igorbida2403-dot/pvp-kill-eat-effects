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

public class EatFxB {
    public static void lanterns(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 10; i++) {
            double px = x + (Math.random() - 0.5) * 1.6, py = y - 0.6 + Math.random() * 0.8, pz = z + (Math.random() - 0.5) * 1.6;
            emit(lvl, x, y, z, ParticleTypes.FLAME, px, py, pz, 0, 0.04, 0);
            emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py + 0.1, pz, 0, 0.03, 0);
            for (int j = 1; j <= 3; j++) {
                emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py - j * 0.12, pz, 0, 0.02, 0);
            }
        }
        if (sound) {
            snd(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 1.2f);
            snd(mc, SoundEvents.FIRECHARGE_USE, 0.5f, 1.8f);
        }
    }

    public static void bubblegum(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var dyes = new net.minecraft.world.item.Item[]{Items.PINK_DYE, Items.CYAN_DYE, Items.YELLOW_DYE};
        for (int i = 0; i < 30; i++) {
            var opt = new ItemParticleOption(ParticleTypes.ITEM, dyes[i % 3]);
            emit(lvl, x, y, z, opt, x + (Math.random() - 0.5) * 1.2, y - 0.5 + Math.random() * 0.6, z + (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 0.04, 0.05 + Math.random() * 0.05, (Math.random() - 0.5) * 0.04);
        }
        for (int i = 0; i < 6; i++) {
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x + (Math.random() - 0.5) * 0.8, y + 0.3, z + (Math.random() - 0.5) * 0.8, 0, 0.04, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.BELL_BLOCK, 1.0f, 1.8f);
            snd(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.8f);
        }
    }

    public static void comet(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 28; i++) {
            double a = i * 0.22, r = 0.9;
            emit(lvl, x, y, z, i > 22 ? ParticleTypes.FLAME : ParticleTypes.END_ROD, x + Math.cos(a) * r, y + 0.9 + Math.sin(a * 0.5) * 0.2, z + Math.sin(a) * r, 0, 0, 0);
            emit(lvl, x, y, z, i > 22 ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.SNOWFLAKE, x + Math.cos(a + Math.PI) * r, y + 0.7 + Math.sin(a * 0.5) * 0.2, z + Math.sin(a + Math.PI) * r, 0, 0, 0);
        }
        if (sound) {
            snd(mc, SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.5f);
            snd(mc, SoundEvents.BEACON_POWER_SELECT, 0.8f, 1.6f);
        }
    }
}
