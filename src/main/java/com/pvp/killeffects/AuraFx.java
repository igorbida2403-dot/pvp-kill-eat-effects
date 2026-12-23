package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.item.Items;
import static com.pvp.killeffects.NewEffects.emit;
import static com.pvp.killeffects.Shapes.*;

public class AuraFx {
    private static double r() {
        return Math.random() - 0.5;
    }

    public static void run(Minecraft mc, ClientLevel lvl, String mode, double x, double y, double z, double ph) {
        switch (mode) {
            case "flames" -> flames(lvl, x, y, z, ph);
            case "souls" -> souls(lvl, x, y, z, ph);
            case "electric" -> electric(lvl, x, y, z, ph);
            case "holy" -> holy(lvl, x, y, z, ph);
            case "frost" -> frost(lvl, x, y, z, ph);
            case "shadow" -> shadow(lvl, x, y, z, ph);
            case "rainbow" -> rainbow(lvl, x, y, z, ph);
            case "void" -> voidAura(lvl, x, y, z, ph);
            case "nature" -> nature(lvl, x, y, z, ph);
            case "blood" -> blood(lvl, x, y, z, ph);
            case "stars" -> stars(lvl, x, y, z, ph);
        }
    }

    private static void flames(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 3; k++) {
            double a = ph * 1.3 + k * Math.PI * 2 / 3, h = (ph * 0.4 + k * 0.6) % 1.9;
            emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 0.55, y + h, z + Math.sin(a) * 0.55, 0, 0.02, 0);
        }
        if (Math.random() < 0.4) emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + r() * 0.5, y + 1.9, z + r() * 0.5, 0, 0.03, 0);
    }

    private static void souls(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 3; k++) {
            double a = ph * 0.9 + k * Math.PI * 2 / 3, h = 0.4 + k * 0.5 + Math.sin(ph + k) * 0.2;
            emit(lvl, x, y, z, ParticleTypes.SOUL, x + Math.cos(a) * 0.8, y + h, z + Math.sin(a) * 0.8, 0, 0.01, 0);
        }
        if (Math.random() < 0.5) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + r(), y + 0.2, z + r(), 0, 0.04, 0);
    }

    private static void electric(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 4; k++) {
            emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + r() * 1.2, y + Math.random() * 1.9, z + r() * 1.2, 0, 0, 0);
        }
        if (Math.random() < 0.3) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + r() * 0.8, y + Math.random() * 1.9, z + r() * 0.8, 0, 0, 0);
    }

    private static void holy(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 2; k++) {
            double a = ph * 1.2 + k * Math.PI;
            emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + Math.cos(a) * 0.3, y + 2.2, z + Math.sin(a) * 0.3, 0, 0, 0);
        }
        emit(lvl, x, y, z, ParticleTypes.END_ROD, x + r() * 0.8, y + 0.2, z + r() * 0.8, 0, 0.05, 0);
        if (Math.random() < 0.2) emit(lvl, x, y, z, it(Items.FEATHER), x + r(), y + 2.0, z + r(), 0, -0.04, 0);
    }

    private static void frost(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 3; k++) {
            double a = ph + k * Math.PI * 2 / 3, h = (ph * 0.3 + k * 0.6) % 1.9;
            emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * 0.7, y + h, z + Math.sin(a) * 0.7, 0, 0, 0);
        }
        if (Math.random() < 0.5) emit(lvl, x, y, z, ParticleTypes.CLOUD, x + r(), y + 0.1, z + r(), 0, 0.01, 0);
        if (Math.random() < 0.2) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + r(), y + Math.random() * 1.9, z + r(), 0, 0, 0);
    }

    private static void shadow(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 3; k++) {
            emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x + r() * 0.9, y + Math.random() * 1.8, z + r() * 0.9, 0, 0.02, 0);
        }
        if (Math.random() < 0.5) emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x + r() * 0.6, y + Math.random() * 1.8, z + r() * 0.6, 0, 0.03, 0);
    }

    private static void rainbow(ClientLevel lvl, double x, double y, double z, double ph) {
        var dyes = new net.minecraft.world.item.Item[]{Items.RED_DYE, Items.ORANGE_DYE, Items.YELLOW_DYE, Items.LIME_DYE, Items.CYAN_DYE, Items.PURPLE_DYE};
        for (int k = 0; k < 4; k++) {
            double a = ph * 1.1 + k * Math.PI / 2, h = 0.3 + (k % 3) * 0.6 + Math.sin(ph + k) * 0.15;
            emit(lvl, x, y, z, it(dyes[(int) ((ph * 2 + k) % 6)]), x + Math.cos(a) * 0.75, y + h, z + Math.sin(a) * 0.75, 0, 0, 0);
        }
    }

    private static void voidAura(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 3; k++) {
            double a = ph * 1.5 + k * Math.PI * 2 / 3, rr = 1.1;
            emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * rr, y + 0.9 + Math.sin(ph + k) * 0.4, z + Math.sin(a) * rr, -Math.cos(a) * 0.4, 0, -Math.sin(a) * 0.4);
        }
        if (Math.random() < 0.3) emit(lvl, x, y, z, ParticleTypes.END_ROD, x + r() * 0.6, y + Math.random() * 1.8, z + r() * 0.6, 0, 0, 0);
    }

    private static void nature(ClientLevel lvl, double x, double y, double z, double ph) {
        var leaf = it(Math.random() < 0.5 ? Items.GREEN_DYE : Items.LIME_DYE);
        emit(lvl, x, y, z, leaf, x + r() * 1.4, y + 2.0, z + r() * 1.4, 0, -0.04, 0);
        if (Math.random() < 0.5) emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + r() * 1.2, y + Math.random() * 1.8, z + r() * 1.2, 0, 0.02, 0);
    }

    private static void blood(ClientLevel lvl, double x, double y, double z, double ph) {
        var red = it(Items.RED_DYE);
        for (int k = 0; k < 2; k++) {
            emit(lvl, x, y, z, red, x + r() * 0.7, y + 1.5, z + r() * 0.7, 0, -0.1, 0);
        }
        if (Math.random() < 0.3) emit(lvl, x, y, z, ParticleTypes.CRIT, x + r() * 0.8, y + Math.random() * 1.8, z + r() * 0.8, 0, 0, 0);
    }

    private static void stars(ClientLevel lvl, double x, double y, double z, double ph) {
        for (int k = 0; k < 3; k++) {
            double a = ph * (0.8 + k * 0.3) + k * 2.1, rr = 0.6 + k * 0.25, h = 0.5 + k * 0.5;
            emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * rr, y + h, z + Math.sin(a) * rr, 0, 0, 0);
        }
        if (Math.random() < 0.3) emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + r(), y + Math.random() * 1.9, z + r(), 0, 0.02, 0);
    }
}
