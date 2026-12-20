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

public class HitFxB {
    public static void gust(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        for (int i = 0; i < 14; i++) {
            double a = (Math.PI * 2 * i) / 14.0;
            emit(lvl, x, y, z, ParticleTypes.CLOUD, x, y, z, Math.cos(a) * 0.3, 0.02, Math.sin(a) * 0.3);
        }
        emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y, z, 0, 0, 0);
        if (sound) snd(mc, SoundEvents.PLAYER_ATTACK_CRIT, 0.7f, 0.5f);
    }

    public static void crystalshard(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        var shard = new ItemParticleOption(ParticleTypes.ITEM, Items.AMETHYST_SHARD);
        for (int i = 0; i < 12; i++) {
            emit(lvl, x, y, z, shard, x, y, z, (Math.random() - 0.5) * 0.5, 0.1 + Math.random() * 0.25, (Math.random() - 0.5) * 0.5);
        }
        for (int i = 0; i < 8; i++) {
            double a = (Math.PI * 2 * i) / 8.0;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y, z, Math.cos(a) * 0.25, 0.05, Math.sin(a) * 0.25);
        }
        if (sound) snd(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 0.5f);
    }
}
