package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxBlockC {
    private static Canvas cv(ClientLevel lvl, double x, double y, double z) {
        return new Canvas(lvl, x, y, z, x, y, z, Math.atan2(Math.cos(NewEffects.YAW), -Math.sin(NewEffects.YAW)));
    }

    public static void runeward(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(22);
        Canvas c = cv(lvl, x, y, z);
        for (int step = 0; step <= 14; step++) {
            double rot = step * 0.2;
            c.circle(ParticleTypes.END_ROD, 0, 0, 0.7, 16, 0);
            c.circle(ParticleTypes.ENCHANT, 0, 0, 0.5, 10, 0.02);
            for (int i = 0; i < 8; i++) {
                double a = rot + Math.PI * 2 * i / 8.0;
                c.line(ParticleTypes.ELECTRIC_SPARK, Math.cos(a) * 0.7, Math.sin(a) * 0.7, Math.cos(a) * 0.9, Math.sin(a) * 0.9, 1, 0);
            }
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.3f, 0.9f);
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 0.8f);
        }
        for (int i = 0; i < 12; i++) c.pv(ParticleTypes.END_ROD, 0, 0, 0.1, (Math.random() - 0.5) * 0.5, (Math.random() - 0.5) * 0.5, 0.1);
    }

    public static void mirrorshield(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(20);
        var glass = blk(Blocks.GLASS);
        Canvas c = cv(lvl, x, y, z);
        for (int step = 0; step <= 10; step++) {
            for (int i = 0; i < 6; i++) {
                double a = Math.PI * 2 * i / 6.0, a2 = Math.PI * 2 * (i + 1) / 6.0;
                c.line(ParticleTypes.END_ROD, Math.cos(a) * 0.7, Math.sin(a) * 0.7, Math.cos(a2) * 0.7, Math.sin(a2) * 0.7, 3, 0);
                if (step % 3 == 0) c.line(ParticleTypes.ELECTRIC_SPARK, 0, 0, Math.cos(a) * 0.7, Math.sin(a) * 0.7, 3, 0.02);
            }
            c.pv(glass, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2, 0, 0, 0, 0.1);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 0.9f);
            Timeline.sound(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.6f, 0.6f);
        }
        for (int i = 0; i < 16; i++) {
            double a = Math.PI * 2 * i / 16.0;
            c.pv(i % 2 == 0 ? glass : ParticleTypes.END_ROD, 0, 0, 0.1, Math.cos(a) * 0.5, Math.sin(a) * 0.5, 0.2);
        }
    }
}
