package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AuraWatch {
    public static final List<String> CONDITIONS = List.of("always", "lowhp", "strength", "speed", "totem", "sprint", "combat");
    private static int tick = 0;
    private static long lastCombat = 0;
    private static final Map<Integer, List<String>> ACTIVE = new HashMap<>();
    private static List<String> previewModes = null;
    private static long previewUntil = 0;

    public static void preview(String mode, int seconds) {
        previewModes = List.of(mode.equals("random") ? Modes.pick("random", Modes.AURA_MODES) : mode);
        previewUntil = System.currentTimeMillis() + seconds * 1000L;
    }

    public static void tick(Minecraft mc) {
        ClientLevel lvl = mc.level;
        LocalPlayer p = mc.player;
        if (lvl == null || p == null) return;
        tick++;
        long now = System.currentTimeMillis();
        if (p.getAttackAnim(0.0f) > 0.0f || p.hurtTime > 0) lastCombat = now;
        ExtraSettings e = Cfg.EXTRA;
        NewEffects.SCALE = e.auraScale;
        double ph = tick * 0.3;
        if (previewModes != null) {
            if (now < previewUntil) {
                if (tick % 2 == 0) {
                    for (String m : previewModes) AuraFx.run(mc, lvl, m, p.getX(), p.getY(), p.getZ(), ph);
                }
            } else {
                previewModes = null;
            }
        }
        if (!e.auraEnabled) {
            ACTIVE.clear();
            return;
        }
        if (tick % Math.max(1, e.auraInterval) != 0) return;
        if (e.auraOwn) handle(mc, lvl, p, ph, true, now);
        if (e.auraOthers) {
            for (Player pl : lvl.players()) {
                if (pl != p) handle(mc, lvl, pl, ph, false, now);
            }
        }
    }

    private static void handle(Minecraft mc, ClientLevel lvl, Player pl, double ph, boolean own, long now) {
        ExtraSettings e = Cfg.EXTRA;
        List<String> cur = ACTIVE.get(pl.getId());
        if (!cond(pl, own, now)) {
            if (cur != null) ACTIVE.remove(pl.getId());
            return;
        }
        if (cur == null) {
            cur = Modes.modes(e.auraMode, Modes.AURA_MODES);
            ACTIVE.put(pl.getId(), cur);
        }
        for (String m : cur) AuraFx.run(mc, lvl, m, pl.getX(), pl.getY(), pl.getZ(), ph);
    }

    private static boolean cond(Player pl, boolean own, long now) {
        ExtraSettings e = Cfg.EXTRA;
        switch (e.auraWhen) {
            case "lowhp":
                return pl.getHealth() <= e.auraHp;
            case "strength":
                return pl.hasEffect(MobEffects.STRENGTH);
            case "speed":
                return pl.hasEffect(MobEffects.SPEED);
            case "totem":
                return pl.getOffhandItem().is(Items.TOTEM_OF_UNDYING) || pl.getMainHandItem().is(Items.TOTEM_OF_UNDYING);
            case "sprint":
                return pl.isSprinting();
            case "combat":
                return own ? now - lastCombat < 4000 : (pl.hurtTime > 0 || pl.getAttackAnim(0.0f) > 0.0f);
            default:
                return true;
        }
    }
}
