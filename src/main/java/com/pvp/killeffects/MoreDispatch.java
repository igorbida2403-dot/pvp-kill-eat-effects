package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

public class MoreDispatch {
    public static void kill(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.KILL_SOUND;
        Timeline.begin();
        try {
            switch (mode) {
                case "eclipse" -> NewFx.eclipse(mc, lvl, x, y, z, s);
                case "iceberg" -> NewFx.iceberg(mc, lvl, x, y, z, s);
                case "heartbreak" -> NewFx.heartbreak(mc, lvl, x, y, z, s);
                case "gateway" -> NewFx.gateway(mc, lvl, x, y, z, s);
                case "nightmare" -> HorrorFxA.nightmare(mc, lvl, x, y, z, s);
                case "possession" -> HorrorFxA.possession(mc, lvl, x, y, z, s);
                case "bloodmoon" -> HorrorFxA.bloodmoon(mc, lvl, x, y, z, s);
                case "bonehands" -> HorrorFxA.bonehands(mc, lvl, x, y, z, s);
                default -> KillDispatch.fxKill(mc, lvl, x, y, z, mode);
            }
        } finally {
            Timeline.end(lvl, NewEffects.DURATION);
        }
    }

    public static void eat(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.EAT_SOUND;
        Timeline.begin();
        try {
            switch (mode) {
                case "spring" -> NewFx.spring(mc, lvl, x, y, z, s);
                case "moonlight" -> NewFx.moonlight(mc, lvl, x, y, z, s);
                case "featherfire" -> NewFx.featherfire(mc, lvl, x, y, z, s);
                case "halo" -> NewFx.halo(mc, lvl, x, y, z, s);
                case "vampire" -> HorrorFxA.vampire(mc, lvl, x, y, z, s);
                case "infection" -> HorrorFxA.infection(mc, lvl, x, y, z, s);
                case "whispers" -> HorrorFxA.whispers(mc, lvl, x, y, z, s);
                default -> PopEatDispatch.fxEat(mc, lvl, x, y, z, mode);
            }
        } finally {
            Timeline.end(lvl, NewEffects.DURATION);
        }
    }

    public static void pop(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.POP_SOUND;
        Timeline.begin();
        try {
            switch (mode) {
                case "frostnova" -> NewFx.frostnova(mc, lvl, x, y, z, s);
                case "stormring" -> NewFx.stormring(mc, lvl, x, y, z, s);
                case "dome" -> NewFx.dome(mc, lvl, x, y, z, s);
                case "vortex" -> NewFx.vortex(mc, lvl, x, y, z, s);
                case "demon" -> HorrorFxB.demon(mc, lvl, x, y, z, s);
                case "scream" -> HorrorFxB.scream(mc, lvl, x, y, z, s);
                case "haunting" -> HorrorFxB.haunting(mc, lvl, x, y, z, s);
                case "soulabsorb" -> HorrorFxB.soulabsorb(mc, lvl, x, y, z, s);
                case "totemsink" -> HorrorFxB.totemsink(mc, lvl, x, y, z, s);
                default -> PopEatDispatch.fxPop(mc, lvl, x, y, z, mode);
            }
        } finally {
            Timeline.end(lvl, NewEffects.DURATION);
        }
    }

    public static void hit(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.HIT_SOUND;
        Timeline.begin();
        try {
            switch (mode) {
                case "leafburst" -> NewFx.leafburst(mc, lvl, x, y, z, s);
                case "neonslash" -> NewFx.neonslash(mc, lvl, x, y, z, s);
                case "glitch" -> NewFx.glitch(mc, lvl, x, y, z, s);
                case "flare" -> NewFx.flare(mc, lvl, x, y, z, s);
                case "claws" -> HorrorFxB.claws(mc, lvl, x, y, z, s);
                case "bleed" -> HorrorFxB.bleed(mc, lvl, x, y, z, s);
                case "rot" -> HorrorFxB.rot(mc, lvl, x, y, z, s);
                case "bite" -> HorrorFxB.bite(mc, lvl, x, y, z, s);
                default -> HitDispatch.fxHit(mc, lvl, x, y, z, mode);
            }
        } finally {
            Timeline.end(lvl, NewEffects.DURATION);
        }
    }
}
