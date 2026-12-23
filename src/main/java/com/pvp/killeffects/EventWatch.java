package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class EventWatch {
    private static boolean wasGround = true;
    private static int prevHurt = 0;
    private static int tick = 0;
    private static final Map<Integer, double[]> PEARLS = new HashMap<>();
    private static final Map<Integer, Integer> ELYTRA = new HashMap<>();
    private static final Map<Integer, Boolean> WAS_BLOCK = new HashMap<>();
    private static final Map<Integer, Integer> BREAK_CD = new HashMap<>();

    public static void tick(Minecraft mc) {
        ClientLevel lvl = mc.level;
        LocalPlayer p = mc.player;
        if (lvl == null || p == null) return;
        tick++;
        Streak.tick(mc);
        AuraWatch.tick(mc);
        ServerWatch.tick(mc);

        boolean g = p.onGround();
        if (wasGround && !g && p.getDeltaMovement().y > 0.2) Events.trigger("jump", p.getX(), p.getY() + 0.1, p.getZ());
        wasGround = g;

        int h = p.hurtTime;
        if (h > prevHurt) Events.trigger("hurt", p.getX(), p.getY() + 1.0, p.getZ());
        prevHurt = h;

        Set<Integer> seen = new HashSet<>();
        for (Entity e : lvl.entitiesForRendering()) {
            if (e.getType() != EntityType.ENDER_PEARL) continue;
            int id = e.getId();
            seen.add(id);
            PEARLS.put(id, new double[]{e.getX(), e.getY(), e.getZ()});
            if (tick % 2 == 0) Events.trigger("pearl", e.getX(), e.getY(), e.getZ());
        }
        Iterator<Map.Entry<Integer, double[]>> it = PEARLS.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, double[]> en = it.next();
            if (!seen.contains(en.getKey())) {
                double[] pos = en.getValue();
                Events.trigger("pearlland", pos[0], pos[1], pos[2]);
                it.remove();
            }
        }

        for (Player pl : lvl.players()) {
            int id = pl.getId();
            if (pl.isFallFlying()) {
                int t = ELYTRA.merge(id, 1, Integer::sum);
                if (t % 3 == 0) Events.trigger("elytra", pl.getX(), pl.getY() + 0.5, pl.getZ());
            } else {
                ELYTRA.remove(id);
            }

            boolean blocking = pl.isUsingItem() && pl.getUseItem().is(Items.SHIELD);
            Boolean was = WAS_BLOCK.put(id, blocking);
            int cd = BREAK_CD.getOrDefault(id, 0);
            if (cd > 0) BREAK_CD.put(id, cd - 1);
            if (Boolean.TRUE.equals(was) && !blocking && cd <= 0) {
                for (Player at : lvl.players()) {
                    if (at == pl) continue;
                    if (at.distanceTo(pl) < 5.5f && at.getMainHandItem().is(ItemTags.AXES) && at.getAttackAnim(0.0f) > 0.0f) {
                        BREAK_CD.put(id, 40);
                        Events.trigger("shieldbreak", pl.getX(), pl.getY() + 1.2, pl.getZ());
                        break;
                    }
                }
            }
        }
    }
}
