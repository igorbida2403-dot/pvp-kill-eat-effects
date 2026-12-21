package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class FxBlockB {
    private static Canvas cv(ClientLevel lvl, double x, double y, double z) {
        return new Canvas(lvl, x, y, z, x, y, z, Math.atan2(Math.cos(NewEffects.YAW), -Math.sin(NewEffects.YAW)));
    }

    public static void angelshield(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(16);
        var feather = it(Items.FEATHER);
        Canvas c = cv(lvl, x, y, z);
        for (int step = 0; step <= 8; step++) {
            wings(c, 0, -0.9, 0.55, Math.sin(step * 0.9), ParticleTypes.END_ROD, ParticleTypes.TOTEM_OF_UNDYING);
            c.circle(ParticleTypes.TOTEM_OF_UNDYING, 0, 0.9, 0.22, 8, 0);
            c.pv(feather, (Math.random() - 0.5) * 1.6, 0.4, 0, 0, -0.05, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.BEACON_POWER_SELECT, 1.4f, 0.9f);
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 0.8f);
        }
        for (int i = 0; i < 12; i++) c.pv(ParticleTypes.END_ROD, 0, 0, 0.1, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4, 0.1);
    }

    public static void holly(Minecraft mc, ClientLevel lvl, double x, double y, double z, boolean sound) {
        Timeline.need(16);
        var g1 = it(Items.GREEN_DYE);
        var g2 = it(Items.LIME_DYE);
        var red = it(Items.RED_DYE);
        Canvas c = cv(lvl, x, y, z);
        for (int step = 0; step <= 8; step++) {
            int shown = step * 3;
            for (int i = 0; i < Math.min(24, shown); i++) {
                double a = Math.PI * 2 * i / 24.0;
                c.p(i % 2 == 0 ? g1 : g2, Math.cos(a) * 0.7, Math.sin(a) * 0.7, 0);
                if (i % 6 == 0) {
                    c.p(red, Math.cos(a) * 0.62, Math.sin(a) * 0.62, 0.05);
                    c.p(red, Math.cos(a) * 0.58, Math.sin(a) * 0.58, 0.05);
                }
            }
            c.pv(ParticleTypes.SNOWFLAKE, (Math.random() - 0.5) * 1.2, 0.6, 0, 0, -0.05, 0);
        }
        if (sound) {
            Timeline.sound(mc, SoundEvents.BELL_BLOCK, 1.5f, 0.8f);
            Timeline.sound(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 0.8f);
        }
        for (int i = 0; i < 14; i++) c.pv(ParticleTypes.END_ROD, 0, 0, 0.1, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4, 0.1);
    }
}
