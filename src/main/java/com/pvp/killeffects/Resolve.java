package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.List;
import static com.pvp.killeffects.Cfg.CONFIG;
import static com.pvp.killeffects.Cfg.EXTRA;

public class Resolve {
    public static final List<String> MOB_CATS = List.of("player", "hostile", "animal", "boss", "other");
    public static final List<String> FOODS = List.of("golden_apple", "enchanted_golden_apple", "golden_carrot", "apple", "bread", "cooked_beef", "cooked_porkchop", "cooked_chicken", "cooked_mutton", "cooked_salmon", "cooked_cod", "carrot", "baked_potato", "cookie", "melon_slice", "sweet_berries", "glow_berries", "rotten_flesh", "spider_eye", "pufferfish", "chorus_fruit", "honey_bottle", "pumpkin_pie", "mushroom_stew", "other");
    private static final net.minecraft.world.item.Item[] FOOD_ITEMS = {Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.GOLDEN_CARROT, Items.APPLE, Items.BREAD, Items.COOKED_BEEF, Items.COOKED_PORKCHOP, Items.COOKED_CHICKEN, Items.COOKED_MUTTON, Items.COOKED_SALMON, Items.COOKED_COD, Items.CARROT, Items.BAKED_POTATO, Items.COOKIE, Items.MELON_SLICE, Items.SWEET_BERRIES, Items.GLOW_BERRIES, Items.ROTTEN_FLESH, Items.SPIDER_EYE, Items.PUFFERFISH, Items.CHORUS_FRUIT, Items.HONEY_BOTTLE, Items.PUMPKIN_PIE, Items.MUSHROOM_STEW};

    public static String foodKey(ItemStack s) {
        for (int i = 0; i < FOOD_ITEMS.length; i++) {
            if (s.is(FOOD_ITEMS[i])) return FOODS.get(i);
        }
        return "other";
    }

    public static String mobCategory(LivingEntity t) {
        if (t instanceof Player) return "player";
        var type = t.getType();
        if (type == EntityType.WITHER || type == EntityType.ENDER_DRAGON || type == EntityType.WARDEN || type == EntityType.ELDER_GUARDIAN) return "boss";
        MobCategory cat = type.getCategory();
        if (cat == MobCategory.MONSTER) return "hostile";
        if (cat == MobCategory.CREATURE) return "animal";
        return "other";
    }

    public static String killMode(LivingEntity t) {
        String weapon = Cfg.WEAPONS.remove(t.getId());
        String sm = Streak.milestoneMode();
        if (sm != null) return sm;
        if (t instanceof Player pl && EXTRA.nickEnabled) {
            String n = EXTRA.nickModes.get(pl.getName().getString().toLowerCase());
            if (n != null) return n;
        }
        if (EXTRA.mobEnabled) {
            String m = EXTRA.mobModes.get(mobCategory(t));
            if (m != null) return m;
        }
        if (EXTRA.weaponEnabled && weapon != null) {
            String w = EXTRA.weaponModes.get(weapon);
            if (w != null) return w;
        }
        return CONFIG.killMode;
    }

    public static String popMode(Minecraft mc, Player p) {
        String s = p == mc.player ? EXTRA.ownPopMode : EXTRA.enemyPopMode;
        if (s != null && !s.isEmpty()) return s;
        return CONFIG.popMode;
    }

    public static String eatMode() {
        String w = EXTRA.foodEnabled ? EXTRA.foodModes.get(Cfg.FOOD) : null;
        return w != null ? w : CONFIG.eatMode;
    }
}
