package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ServerWatch {
    private static final Set<Integer> KNOWN = new HashSet<>();
    private static final Map<Integer, Boolean> DEAD = new HashMap<>();
    private static final Set<Integer> BOSS_DONE = new HashSet<>();
    private static ClientLevel lastLevel = null;
    private static int warm = 0;

    public static void tick(Minecraft mc) {
        ClientLevel lvl = mc.level;
        if (lvl == null || mc.player == null) return;
        if (lvl != lastLevel) {
            lastLevel = lvl;
            KNOWN.clear();
            DEAD.clear();
            BOSS_DONE.clear();
            warm = 60;
        }
        if (warm > 0) {
            warm--;
            for (Player pl : lvl.players()) KNOWN.add(pl.getId());
            return;
        }
        for (Player pl : lvl.players()) {
            int id = pl.getId();
            if (pl != mc.player && KNOWN.add(id)) Events.trigger("playerjoin", pl.getX(), pl.getY(), pl.getZ());
            boolean dead = pl.isDeadOrDying();
            Boolean was = DEAD.put(id, dead);
            if (dead && !Boolean.TRUE.equals(was) && pl != mc.player && !Cfg.WEAPONS.containsKey(id)) {
                Events.trigger("playerdeath", pl.getX(), pl.getY(), pl.getZ());
            }
        }
        for (Entity en : lvl.entitiesForRendering()) {
            if (!(en instanceof LivingEntity le) || !le.isDeadOrDying()) continue;
            if (!Resolve.mobCategory(le).equals("boss")) continue;
            if (BOSS_DONE.add(en.getId()) && !Cfg.WEAPONS.containsKey(en.getId())) {
                Events.trigger("bossdeath", en.getX(), en.getY(), en.getZ());
            }
        }
        if (BOSS_DONE.size() > 100) BOSS_DONE.clear();
    }
}
