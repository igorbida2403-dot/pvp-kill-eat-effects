package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

public class MoreDispatch {
    public static void kill(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.KILL_SOUND;
        switch (mode) {
            case "eclipse" -> NewFx.eclipse(mc, lvl, x, y, z, s);
            case "iceberg" -> NewFx.iceberg(mc, lvl, x, y, z, s);
            case "heartbreak" -> NewFx.heartbreak(mc, lvl, x, y, z, s);
            case "gateway" -> NewFx.gateway(mc, lvl, x, y, z, s);
            default -> KillDispatch.fxKill(mc, lvl, x, y, z, mode);
        }
    }

    public static void eat(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.EAT_SOUND;
        switch (mode) {
            case "spring" -> NewFx.spring(mc, lvl, x, y, z, s);
            case "moonlight" -> NewFx.moonlight(mc, lvl, x, y, z, s);
            case "featherfire" -> NewFx.featherfire(mc, lvl, x, y, z, s);
            case "halo" -> NewFx.halo(mc, lvl, x, y, z, s);
            default -> PopEatDispatch.fxEat(mc, lvl, x, y, z, mode);
        }
    }

    public static void pop(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.POP_SOUND;
        switch (mode) {
            case "frostnova" -> NewFx.frostnova(mc, lvl, x, y, z, s);
            case "stormring" -> NewFx.stormring(mc, lvl, x, y, z, s);
            case "dome" -> NewFx.dome(mc, lvl, x, y, z, s);
            case "vortex" -> NewFx.vortex(mc, lvl, x, y, z, s);
            default -> PopEatDispatch.fxPop(mc, lvl, x, y, z, mode);
        }
    }

    public static void hit(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.HIT_SOUND;
        switch (mode) {
            case "leafburst" -> NewFx.leafburst(mc, lvl, x, y, z, s);
            case "neonslash" -> NewFx.neonslash(mc, lvl, x, y, z, s);
            case "glitch" -> NewFx.glitch(mc, lvl, x, y, z, s);
            case "flare" -> NewFx.flare(mc, lvl, x, y, z, s);
            default -> HitDispatch.fxHit(mc, lvl, x, y, z, mode);
        }
    }
}
