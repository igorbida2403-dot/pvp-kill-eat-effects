package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Watchers {
    public static final List<String> CATEGORIES = List.of("sword", "axe", "mace", "trident", "fist", "other");
    private static final Map<Integer, Integer> LAST = new HashMap<>();
    private static final Map<Integer, Integer> COOLDOWN = new HashMap<>();

    public static String category(ItemStack s) {
        if (s.isEmpty()) return "fist";
        if (s.is(ItemTags.SWORDS)) return "sword";
        if (s.is(ItemTags.AXES)) return "axe";
        if (s.is(Items.MACE)) return "mace";
        if (s.is(Items.TRIDENT)) return "trident";
        return "other";
    }

    public static void blockTick(Minecraft mc) {
        if (!Cfg.EXTRA.blockEnabled || mc.level == null) return;
        for (Player pl : mc.level.players()) {
            ItemStack shield = pl.getMainHandItem().is(Items.SHIELD) ? pl.getMainHandItem()
                    : (pl.getOffhandItem().is(Items.SHIELD) ? pl.getOffhandItem() : ItemStack.EMPTY);
            int id = pl.getId();
            if (shield.isEmpty()) {
                LAST.remove(id);
                continue;
            }
            int dmg = shield.getDamageValue();
            Integer prev = LAST.put(id, dmg);
            int cd = COOLDOWN.getOrDefault(id, 0);
            if (cd > 0) COOLDOWN.put(id, cd - 1);
            if (prev != null && dmg > prev && pl.isUsingItem() && cd <= 0) {
                COOLDOWN.put(id, 4);
                Runner.onBlock(mc, mc.level, pl);
            }
        }
    }
}
