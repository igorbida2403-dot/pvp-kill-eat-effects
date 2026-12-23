package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import java.util.List;
import java.util.Map;

public class Events {
    public static final List<String> NAMES = List.of("pearl", "pearlland", "hurt", "shieldbreak", "elytra", "jump", "playerdeath", "playerjoin", "bossdeath");
    public static final String UNKNOWN = "§cUnknown event. Available: §f" + String.join(", ", NAMES);
    private static final Map<String, Double> DEF_DUR = Map.of("pearl", 0.0, "pearlland", 0.8, "hurt", 0.5, "shieldbreak", 0.6, "elytra", 0.0, "jump", 0.4, "playerdeath", 1.5, "playerjoin", 1.5, "bossdeath", 2.5);
    public static final List<String> PEARL = List.of("random", "voidtrail", "startrail", "glitchtrail", "ghosttrail", "rainbowtrail");
    public static final List<String> PEARLLAND = List.of("random", "voidburst", "implosion", "ripplering", "starburst", "glitchpop");
    public static final List<String> HURT = List.of("random", "bloodsplash", "glassburst", "screamring", "heartcrack", "zapring");
    public static final List<String> SHIELDBREAK = List.of("random", "woodshatter", "ironsplinter", "cursebreak", "boomshield");
    public static final List<String> ELYTRA = List.of("random", "windtrail", "firetrail", "sparkstream", "soultrail", "rainbowwing");
    public static final List<String> JUMP = List.of("random", "dustring", "shockjump", "flamejump", "windring", "starjump");

    public static final List<String> PLAYERDEATH = List.of("random", "ashes", "tombstone", "soulrise", "feathers", "bellcall");
    public static final List<String> PLAYERJOIN = List.of("random", "lightbeam", "fireworkpop", "portalarrive", "starlanding", "welcomewave");
    public static final List<String> BOSSDEATH = List.of("random", "bossblast", "dragonsoul", "victorybeam", "bossashes");

    public static List<String> list(String ev) {
        return switch (ev) {
            case "pearl" -> PEARL;
            case "pearlland" -> PEARLLAND;
            case "hurt" -> HURT;
            case "shieldbreak" -> SHIELDBREAK;
            case "elytra" -> ELYTRA;
            case "jump" -> JUMP;
            case "playerdeath" -> PLAYERDEATH;
            case "playerjoin" -> PLAYERJOIN;
            case "bossdeath" -> BOSSDEATH;
            default -> List.of("random");
        };
    }

    public static ExtraSettings.EventCfg cfg(String name) {
        if (!NAMES.contains(name)) return null;
        ExtraSettings e = Cfg.EXTRA;
        ExtraSettings.EventCfg c = e.events.get(name);
        if (c == null) {
            c = new ExtraSettings.EventCfg();
            c.dur = DEF_DUR.getOrDefault(name, 0.6);
            e.events.put(name, c);
        }
        return c;
    }

    public static void trigger(String ev, double x, double y, double z) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;
        ExtraSettings.EventCfg c = cfg(ev);
        if (c == null || !c.enabled) return;
        play(mc, mc.level, ev, c, x, y, z, null);
    }

    private static void play(Minecraft mc, ClientLevel lvl, String ev, ExtraSettings.EventCfg c, double x, double y, double z, String forced) {
        NewEffects.SCALE = c.scale;
        NewEffects.VOLUME = (float) c.volume;
        NewEffects.EVENT_SOUND = c.sound;
        NewEffects.DURATION = (int) Math.round(c.dur * 20);
        List<String> ms = forced != null ? List.of(forced) : Modes.modes(c.mode, list(ev));
        for (String m : ms) {
            Timeline.begin();
            try {
                fire(mc, lvl, x, y, z, m);
            } finally {
                Timeline.end(lvl, NewEffects.DURATION);
            }
        }
    }

    public static boolean preview(String ev, String mode) {
        if (!NAMES.contains(ev)) return false;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        ExtraSettings.EventCfg c = cfg(ev);
        if (mode.equals("random")) mode = Modes.pick("random", list(ev));
        if (!list(ev).contains(mode)) return false;
        double yaw = Math.toRadians(mc.player.getYRot());
        double fx = mc.player.getX() - Math.sin(yaw) * 2.5, fz = mc.player.getZ() + Math.cos(yaw) * 2.5;
        double px = mc.player.getX(), pz = mc.player.getZ(), py = mc.player.getY();
        switch (ev) {
            case "pearl", "pearlland" -> play(mc, mc.level, ev, c, fx, py + 1.0, fz, mode);
            case "shieldbreak" -> play(mc, mc.level, ev, c, fx, py + 1.2, fz, mode);
            case "hurt" -> play(mc, mc.level, ev, c, px, py + 1.0, pz, mode);
            default -> play(mc, mc.level, ev, c, px, py + 0.1, pz, mode);
        }
        return true;
    }

    private static void fire(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = NewEffects.EVENT_SOUND;
        switch (mode) {
            case "voidtrail" -> EvFxA.voidtrail(mc, lvl, x, y, z, s);
            case "startrail" -> EvFxA.startrail(mc, lvl, x, y, z, s);
            case "glitchtrail" -> EvFxA.glitchtrail(mc, lvl, x, y, z, s);
            case "ghosttrail" -> EvFxA.ghosttrail(mc, lvl, x, y, z, s);
            case "rainbowtrail" -> EvFxA.rainbowtrail(mc, lvl, x, y, z, s);
            case "voidburst" -> EvFxA.voidburst(mc, lvl, x, y, z, s);
            case "implosion" -> EvFxA.implosion(mc, lvl, x, y, z, s);
            case "ripplering" -> EvFxA.ripplering(mc, lvl, x, y, z, s);
            case "starburst" -> EvFxA.starburst(mc, lvl, x, y, z, s);
            case "glitchpop" -> EvFxA.glitchpop(mc, lvl, x, y, z, s);
            case "bloodsplash" -> EvFxA.bloodsplash(mc, lvl, x, y, z, s);
            case "glassburst" -> EvFxA.glassburst(mc, lvl, x, y, z, s);
            case "screamring" -> EvFxA.screamring(mc, lvl, x, y, z, s);
            case "heartcrack" -> EvFxA.heartcrack(mc, lvl, x, y, z, s);
            case "zapring" -> EvFxA.zapring(mc, lvl, x, y, z, s);
            case "woodshatter" -> EvFxB.woodshatter(mc, lvl, x, y, z, s);
            case "ironsplinter" -> EvFxB.ironsplinter(mc, lvl, x, y, z, s);
            case "cursebreak" -> EvFxB.cursebreak(mc, lvl, x, y, z, s);
            case "boomshield" -> EvFxB.boomshield(mc, lvl, x, y, z, s);
            case "windtrail" -> EvFxB.windtrail(mc, lvl, x, y, z, s);
            case "firetrail" -> EvFxB.firetrail(mc, lvl, x, y, z, s);
            case "sparkstream" -> EvFxB.sparkstream(mc, lvl, x, y, z, s);
            case "soultrail" -> EvFxB.soultrail(mc, lvl, x, y, z, s);
            case "rainbowwing" -> EvFxB.rainbowwing(mc, lvl, x, y, z, s);
            case "dustring" -> EvFxB.dustring(mc, lvl, x, y, z, s);
            case "shockjump" -> EvFxB.shockjump(mc, lvl, x, y, z, s);
            case "flamejump" -> EvFxB.flamejump(mc, lvl, x, y, z, s);
            case "windring" -> EvFxB.windring(mc, lvl, x, y, z, s);
            case "starjump" -> EvFxB.starjump(mc, lvl, x, y, z, s);
            case "ashes" -> SrvFx.ashes(mc, lvl, x, y, z, s);
            case "tombstone" -> SrvFx.tombstone(mc, lvl, x, y, z, s);
            case "soulrise" -> SrvFx.soulrise(mc, lvl, x, y, z, s);
            case "feathers" -> SrvFx.feathers(mc, lvl, x, y, z, s);
            case "bellcall" -> SrvFx.bellcall(mc, lvl, x, y, z, s);
            case "lightbeam" -> SrvFx.lightbeam(mc, lvl, x, y, z, s);
            case "fireworkpop" -> SrvFx.fireworkpop(mc, lvl, x, y, z, s);
            case "portalarrive" -> SrvFx.portalarrive(mc, lvl, x, y, z, s);
            case "starlanding" -> SrvFx.starlanding(mc, lvl, x, y, z, s);
            case "welcomewave" -> SrvFx.welcomewave(mc, lvl, x, y, z, s);
            case "bossblast" -> SrvFx.bossblast(mc, lvl, x, y, z, s);
            case "dragonsoul" -> SrvFx.dragonsoul(mc, lvl, x, y, z, s);
            case "victorybeam" -> SrvFx.victorybeam(mc, lvl, x, y, z, s);
            case "bossashes" -> SrvFx.bossashes(mc, lvl, x, y, z, s);
        }
    }
}
