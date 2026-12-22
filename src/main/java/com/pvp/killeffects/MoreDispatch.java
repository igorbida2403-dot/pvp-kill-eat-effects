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
                case "eventhorizon" -> LongFxA.eventhorizon(mc, lvl, x, y, z, s);
                case "meteorshower" -> LongFxA.meteorshower(mc, lvl, x, y, z, s);
                case "grave" -> LongFxA.grave(mc, lvl, x, y, z, s);
                case "portalsummon" -> LongFxA.portalsummon(mc, lvl, x, y, z, s);
                case "phoenixflight" -> LongFxA.phoenixflight(mc, lvl, x, y, z, s);
                case "stormcloud" -> LongFxA.stormcloud(mc, lvl, x, y, z, s);
                case "abyssgrab" -> FxKillA.abyssgrab(mc, lvl, x, y, z, s);
                case "skyabduct" -> FxKillA.skyabduct(mc, lvl, x, y, z, s);
                case "jumpscare" -> FxKillA.jumpscare(mc, lvl, x, y, z, s);
                case "tentacles" -> FxKillA.tentacles(mc, lvl, x, y, z, s);
                case "santasleigh" -> FxKillB.santasleigh(mc, lvl, x, y, z, s);
                case "xmastree" -> FxKillB.xmastree(mc, lvl, x, y, z, s);
                case "crystalrise" -> FxKillB.crystalrise(mc, lvl, x, y, z, s);
                case "cosmicbeam" -> FxKillB.cosmicbeam(mc, lvl, x, y, z, s);
                case "reaperscythe" -> FxKillC.reaperscythe(mc, lvl, x, y, z, s);
                case "meteorstrike" -> FxKillC.meteorstrike(mc, lvl, x, y, z, s);
                case "dragonfire" -> FxKillC.dragonfire(mc, lvl, x, y, z, s);
                case "soulharvest" -> FxKillC.soulharvest(mc, lvl, x, y, z, s);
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
                case "auroraveil" -> LongFxB.auroraveil(mc, lvl, x, y, z, s);
                case "butterflyswarm" -> LongFxB.butterflyswarm(mc, lvl, x, y, z, s);
                case "lanternfestival" -> LongFxB.lanternfestival(mc, lvl, x, y, z, s);
                case "fireworkshow" -> LongFxB.fireworkshow(mc, lvl, x, y, z, s);
                case "cometshower" -> LongFxB.cometshower(mc, lvl, x, y, z, s);
                case "thousandeyes" -> FxEatA.thousandeyes(mc, lvl, x, y, z, s);
                case "shadowgrasp" -> FxEatA.shadowgrasp(mc, lvl, x, y, z, s);
                case "candycane" -> FxEatA.candycane(mc, lvl, x, y, z, s);
                case "giftrain" -> FxEatA.giftrain(mc, lvl, x, y, z, s);
                case "fairies" -> FxEatA.fairies(mc, lvl, x, y, z, s);
                case "heartwave" -> FxEatA.heartwave(mc, lvl, x, y, z, s);
                case "ghostparty" -> FxEatB.ghostparty(mc, lvl, x, y, z, s);
                case "waterspout" -> FxEatB.waterspout(mc, lvl, x, y, z, s);
                case "firebird" -> FxEatB.firebird(mc, lvl, x, y, z, s);
                case "crystalgarden" -> FxEatB.crystalgarden(mc, lvl, x, y, z, s);
                case "rainbowbridge" -> FxEatB.rainbowbridge(mc, lvl, x, y, z, s);
                case "moonrise" -> FxEatB.moonrise(mc, lvl, x, y, z, s);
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
                case "timerewind" -> LongFxC.timerewind(mc, lvl, x, y, z, s);
                case "dragonpass" -> LongFxC.dragonpass(mc, lvl, x, y, z, s);
                case "lightningcage" -> LongFxC.lightningcage(mc, lvl, x, y, z, s);
                case "soulstorm" -> LongFxC.soulstorm(mc, lvl, x, y, z, s);
                case "rebirthpillar" -> LongFxC.rebirthpillar(mc, lvl, x, y, z, s);
                case "galaxyspin" -> LongFxC.galaxyspin(mc, lvl, x, y, z, s);
                case "godsave" -> FxPopA.godsave(mc, lvl, x, y, z, s);
                case "heavengate" -> FxPopA.heavengate(mc, lvl, x, y, z, s);
                case "deathgrip" -> FxPopA.deathgrip(mc, lvl, x, y, z, s);
                case "hellmaw" -> FxPopA.hellmaw(mc, lvl, x, y, z, s);
                case "northstar" -> FxPopB.northstar(mc, lvl, x, y, z, s);
                case "snowguardian" -> FxPopB.snowguardian(mc, lvl, x, y, z, s);
                case "valkyrie" -> FxPopB.valkyrie(mc, lvl, x, y, z, s);
                case "sigil" -> FxPopB.sigil(mc, lvl, x, y, z, s);
                case "phoenixrise" -> FxPopC.phoenixrise(mc, lvl, x, y, z, s);
                case "timestop" -> FxPopC.timestop(mc, lvl, x, y, z, s);
                case "titanhand" -> FxPopC.titanhand(mc, lvl, x, y, z, s);
                case "constellation" -> FxPopC.constellation(mc, lvl, x, y, z, s);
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
                case "monsterhand" -> FxHit.monsterhand(mc, lvl, x, y, z, s);
                case "demonfist" -> FxHit.demonfist(mc, lvl, x, y, z, s);
                case "shadowtendril" -> FxHit.shadowtendril(mc, lvl, x, y, z, s);
                case "skeletonpunch" -> FxHit.skeletonpunch(mc, lvl, x, y, z, s);
                case "snowball" -> FxHit.snowball(mc, lvl, x, y, z, s);
                case "candywhip" -> FxHit.candywhip(mc, lvl, x, y, z, s);
                case "lightningpunch" -> FxHit.lightningpunch(mc, lvl, x, y, z, s);
                case "comethit" -> FxHit.comethit(mc, lvl, x, y, z, s);
                case "shockwavepunch" -> FxHitB.shockwavepunch(mc, lvl, x, y, z, s);
                case "dragonclaw" -> FxHitB.dragonclaw(mc, lvl, x, y, z, s);
                case "thunderstrike" -> FxHitB.thunderstrike(mc, lvl, x, y, z, s);
                case "icespike" -> FxHitB.icespike(mc, lvl, x, y, z, s);
                case "vinewhip" -> FxHitB.vinewhip(mc, lvl, x, y, z, s);
                case "voidslash" -> FxHitB.voidslash(mc, lvl, x, y, z, s);
                default -> HitDispatch.fxHit(mc, lvl, x, y, z, mode);
            }
        } finally {
            Timeline.end(lvl, NewEffects.DURATION);
        }
    }
}
