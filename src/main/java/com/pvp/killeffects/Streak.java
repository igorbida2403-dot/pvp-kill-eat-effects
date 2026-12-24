package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import java.util.HashMap;
import java.util.Map;

public class Streak {
    public static int count = 0;
    private static long last = 0;
    private static boolean milestone = false;

    public static Map<String, String> defaults() {
        Map<String, String> m = new HashMap<>();
        m.put("3", "random:fireworks,crown,lovestruck,xmastree");
        m.put("5", "random:cosmicbeam,eventhorizon,meteorstrike,thunderstorm");
        m.put("10", "random:dragonfire,meteorshower,skyabduct,abyssgrab");
        return m;
    }

    public static String label(int n) {
        String base;
        if (n == 2) base = "§e§lDOUBLE KILL";
        else if (n == 3) base = "§6§lTRIPLE KILL";
        else if (n == 4) base = "§c§lQUAD KILL";
        else if (n == 5) base = "§4§lRAMPAGE!";
        else if (n < 10) base = "§5§lUNSTOPPABLE";
        else base = "§d§lGODLIKE";
        return base + " §7x" + n;
    }

    public static String modeFor(int n) {
        Map<String, String> m = Cfg.EXTRA.streakModes;
        String exact = m.get(String.valueOf(n));
        if (exact != null) return exact;
        int max = 0;
        for (String k : m.keySet()) {
            try {
                max = Math.max(max, Integer.parseInt(k));
            } catch (NumberFormatException ignored) {
            }
        }
        if (max > 0 && n > max && n % 5 == 0) return m.get(String.valueOf(max));
        return null;
    }

    public static void register(Minecraft mc) {
        ExtraSettings e = Cfg.EXTRA;
        if (!e.streakEnabled) {
            count = 0;
            milestone = false;
            return;
        }
        long now = System.currentTimeMillis();
        if (now - last > (long) (e.streakGapSec * 1000)) count = 0;
        count++;
        last = now;
        milestone = modeFor(count) != null;
        if (count >= 2) {
            if (e.streakText && mc.player != null) say(mc, Component.literal(label(count)));
            NewEffects.VOLUME = (float) e.killVolume;
            NewEffects.play(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, Math.min(2.0f, 0.7f + count * 0.1f), 1.0f);
        }
    }

    private static void say(Minecraft mc, Component msg) {
        mc.gui.setOverlayMessage(msg, true);
    }

    public static boolean isMilestone() {
        return milestone;
    }

    public static String milestoneMode() {
        return milestone ? modeFor(count) : null;
    }

    public static void tick(Minecraft mc) {
        if (count == 0 || mc.player == null) return;
        if (mc.player.getHealth() <= 0 || System.currentTimeMillis() - last > (long) (Cfg.EXTRA.streakGapSec * 1000)) {
            count = 0;
            milestone = false;
        }
    }

    public static void test(int n) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        if (Cfg.EXTRA.streakText) say(mc, Component.literal(label(n)));
        String m = modeFor(n);
        String one = m == null ? "random" : Modes.modes(m, Modes.KILL_MODES).get(0);
        Runner.previewKill(one);
    }
}
