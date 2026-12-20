package com.pvp.killeffects;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class KillEffectsMod implements ClientModInitializer {
    public static KillEffectsConfig CONFIG;
    private static final Map<Integer, Long> TARGETS = new HashMap<>();
    private static final Map<Integer, Integer> TOTEMS = new HashMap<>();
    private static final List<String> KILL_MODES = List.of("random", "lightning", "blood", "explosion", "soul", "wither", "sword", "mace", "christmas", "santa", "moon", "sun", "universe", "meteor", "nether", "cage", "tornado", "angel_wings", "blackhole", "fireworks", "dna", "ascend", "saturn", "lovestruck", "star", "volcano");
    private static final List<String> EAT_MODES = List.of("random", "golden", "heart", "sparkle", "flame", "dragon", "emerald", "frost", "gift", "cookie", "galaxy", "neon", "nebula", "gold_rush", "music", "rainbow", "candy", "aura", "sakura", "fireflies", "ocean", "wizard", "confetti", "diamond", "storm");
    private static final List<String> POP_MODES = List.of("random", "phoenix", "angel", "void", "winter", "shockwave", "crystal", "shield", "thunder", "ghost", "supernova", "aurora", "blizzard", "inferno", "starfall", "lotus", "runes");
    private boolean wasEating = false;
    private int lastCount = 0;
    private InteractionHand eatHand = InteractionHand.MAIN_HAND;
    private int eatTicks = 0;

    @Override
    public void onInitializeClient() {
        CONFIG = KillEffectsConfig.load();

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClientSide() && CONFIG.killEnabled && entity instanceof LivingEntity && (!CONFIG.playersOnly || entity instanceof Player)) {
                TARGETS.put(entity.getId(), System.currentTimeMillis());
            }
            return InteractionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.level == null || mc.player == null) return;
            if (CONFIG.killEnabled) {
                long now = System.currentTimeMillis();
                Iterator<Map.Entry<Integer, Long>> it = TARGETS.entrySet().iterator();
                while (it.hasNext()) {
                    var e = it.next();
                    if (now - e.getValue() > 5000) { it.remove(); continue; }
                    Entity ent = mc.level.getEntity(e.getKey());
                    if (ent instanceof LivingEntity living && (living.isDeadOrDying() || living.getHealth() <= 0)) {
                        onKill(mc, mc.level, living);
                        it.remove();
                    }
                }
            }
            if (CONFIG.popEnabled) {
                for (Player pl : mc.level.players()) {
                    int cur = (pl.getMainHandItem().is(Items.TOTEM_OF_UNDYING) ? pl.getMainHandItem().getCount() : 0)
                            + (pl.getOffhandItem().is(Items.TOTEM_OF_UNDYING) ? pl.getOffhandItem().getCount() : 0);
                    Integer prev = TOTEMS.put(pl.getId(), cur);
                    if (prev != null && cur < prev && ((pl == mc.player && pl.hasEffect(MobEffects.ABSORPTION)) || (pl != mc.player && pl.hurtTime > 0))) {
                        onPop(mc, mc.level, pl);
                    }
                }
            }
            LocalPlayer p = mc.player;
            if (CONFIG.eatEnabled) {
                ItemStack active = p.getUseItem();
                if (p.isUsingItem() && active.has(DataComponents.FOOD)) {
                    if (!wasEating) {
                        wasEating = true;
                        eatHand = p.getUsedItemHand();
                        lastCount = p.getItemInHand(eatHand).getCount();
                        eatTicks = 0;
                    }
                    eatTicks++;
                } else if (wasEating) {
                    int nowCount = p.getItemInHand(eatHand).getCount();
                    if (nowCount < lastCount || eatTicks >= 28) onEat(mc, mc.level, p);
                    wasEating = false;
                    eatTicks = 0;
                }
            }
        });

        ClientCommandRegistrationCallback.EVENT.register((d, reg) -> {
            d.register(ClientCommands.literal("killeffect")
                .then(ClientCommands.literal("info").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[v6] §dKill: §f" + CONFIG.killMode + " §6Eat: §f" + CONFIG.eatMode + " §ePop: §f" + CONFIG.popMode)); return 1; }))
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.killEnabled = !CONFIG.killEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill] §f" + CONFIG.killEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.killSound = !CONFIG.killSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Sound] §f" + CONFIG.killSound)); return 1; }))
                .then(ClientCommands.literal("playersonly").executes(c -> { CONFIG.playersOnly = !CONFIG.playersOnly; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[PlayersOnly] §f" + CONFIG.playersOnly)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.killMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { CONFIG.killMode = buildMode(StringArgumentType.getString(c, "m"), null, KILL_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §f" + CONFIG.killMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, KILL_MODES))
                        .executes(c -> { CONFIG.killMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), KILL_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §f" + CONFIG.killMode)); return 1; })))));
            d.register(ClientCommands.literal("eateffect")
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.eatEnabled = !CONFIG.eatEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat] §f" + CONFIG.eatEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.eatSound = !CONFIG.eatSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Sound] §f" + CONFIG.eatSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.eatMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { EAT_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { CONFIG.eatMode = buildMode(StringArgumentType.getString(c, "m"), null, EAT_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §f" + CONFIG.eatMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, EAT_MODES))
                        .executes(c -> { CONFIG.eatMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), EAT_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §f" + CONFIG.eatMode)); return 1; })))));
            d.register(ClientCommands.literal("popeffect")
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.popEnabled = !CONFIG.popEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop] §f" + CONFIG.popEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.popSound = !CONFIG.popSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Sound] §f" + CONFIG.popSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.popMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { POP_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { CONFIG.popMode = buildMode(StringArgumentType.getString(c, "m"), null, POP_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §f" + CONFIG.popMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, POP_MODES))
                        .executes(c -> { CONFIG.popMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), POP_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §f" + CONFIG.popMode)); return 1; })))));
        });
    }

    private static String buildMode(String m, String list, List<String> all) {
        m = m.toLowerCase();
        if (!m.equals("random") || list == null) return m;
        List<String> ok = new java.util.ArrayList<>();
        for (String s : list.toLowerCase().split("[\\s,]+")) {
            if (!s.isEmpty() && !s.equals("random") && all.contains(s) && !ok.contains(s)) ok.add(s);
        }
        return ok.isEmpty() ? "random" : "random:" + String.join(",", ok);
    }

    private static String pick(String cfg, List<String> all) {
        if (!cfg.startsWith("random")) return cfg;
        if (cfg.startsWith("random:")) {
            List<String> ok = new java.util.ArrayList<>();
            for (String s : cfg.substring(7).split(",")) {
                if (all.contains(s) && !s.equals("random")) ok.add(s);
            }
            if (!ok.isEmpty()) return ok.get((int) (Math.random() * ok.size()));
        }
        return all.get(1 + (int) (Math.random() * (all.size() - 1)));
    }

    private static java.util.concurrent.CompletableFuture<com.mojang.brigadier.suggestion.Suggestions> suggestList(com.mojang.brigadier.suggestion.SuggestionsBuilder b, List<String> all) {
        String rem = b.getRemaining();
        int idx = rem.lastIndexOf(' ');
        var nb = b.createOffset(b.getStart() + idx + 1);
        for (String s : all) {
            if (!s.equals("random")) nb.suggest(s);
        }
        return nb.buildFuture();
    }

    private void onKill(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        double x = t.getX(), y = t.getY(), z = t.getZ();
        String mode = pick(CONFIG.killMode, KILL_MODES);
        switch (mode) {
            case "meteor" -> NewEffects.meteor(mc, lvl, x, y, z, CONFIG.killSound);
            case "nether" -> NewEffects.nether(mc, lvl, x, y, z, CONFIG.killSound);
            case "cage" -> NewEffects.cage(mc, lvl, x, y, z, CONFIG.killSound);
            case "tornado" -> NewEffects.tornado(mc, lvl, x, y, z, CONFIG.killSound);
            case "angel_wings" -> NewEffects.angelWings(mc, lvl, x, y, z, CONFIG.killSound);
            case "blackhole" -> NewEffects.blackhole(mc, lvl, x, y, z, CONFIG.killSound);
            case "fireworks" -> NewEffects.fireworks(mc, lvl, x, y, z, CONFIG.killSound);
            case "dna" -> NewEffects.dna(mc, lvl, x, y, z, CONFIG.killSound);
            case "ascend" -> NewEffects.ascend(mc, lvl, x, y, z, CONFIG.killSound);
            case "saturn" -> NewEffects.saturn(mc, lvl, x, y, z, CONFIG.killSound);
            case "lovestruck" -> NewEffects.lovestruck(mc, lvl, x, y, z, CONFIG.killSound);
            case "star" -> NewEffects.star(mc, lvl, x, y, z, CONFIG.killSound);
            case "volcano" -> NewEffects.volcano(mc, lvl, x, y, z, CONFIG.killSound);
            case "lightning" -> { LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl); b.setPos(x, y, z); b.setVisualOnly(true); lvl.addEntity(b); if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.5f)); }
            case "blood" -> { var p = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) lvl.addAlwaysVisibleParticle(p, x, y + 1, z, (Math.random() - 0.5) * 0.8, Math.random() * 1.5, (Math.random() - 0.5) * 0.8); if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.STONE_BREAK, 0.8f, 1.0f)); }
            case "explosion" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 1.2, dy = Math.random() * 1.2, dz = (Math.random() - 0.5) * 1.2; lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 1, z, dx, dy, dz); if (i % 4 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.HEART, x, y + 1.2, z, dx * 0.5, dy * 0.5, dz * 0.5); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIREWORK_ROCKET_BLAST, 1.1f, 0.9f)); }
            case "soul" -> { for (int i = 0; i < 30; i++) { double dx = (Math.random() - 0.5) * 0.6, dy = 0.05 + Math.random() * 0.15, dz = (Math.random() - 0.5) * 0.6; lvl.addAlwaysVisibleParticle(ParticleTypes.SOUL, x, y + 0.5, z, dx, dy, dz); lvl.addAlwaysVisibleParticle(ParticleTypes.SOUL_FIRE_FLAME, x, y + 0.5, z, dx * 1.2, dy * 1.5, dz * 1.2); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.SOUL_SAND_BREAK, 1.2f, 1.0f)); }
            case "wither" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 0.9, dy = Math.random() * 1.8, dz = (Math.random() - 0.5) * 0.9; lvl.addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, dx * 0.4, dy * 0.2, dz * 0.4); lvl.addAlwaysVisibleParticle(ParticleTypes.WITCH, x, y + 1.0, z, dx, dy * 0.5, dz); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.WITHER_SPAWN, 1.4f, 0.35f)); }
            case "sword" -> { for (int i = -5; i <= 5; i++) { double off = i * 0.22; lvl.addAlwaysVisibleParticle(ParticleTypes.CRIT, x + off, y + 1.0 + off, z + off, 0, 0.1, 0); lvl.addAlwaysVisibleParticle(ParticleTypes.ENCHANTED_HIT, x - off, y + 1.0 + off, z + off, 0, 0.1, 0); } lvl.addAlwaysVisibleParticle(ParticleTypes.SWEEP_ATTACK, x, y + 1.1, z, 0, 0, 0); if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.PLAYER_ATTACK_CRIT, 1.1f, 1.0f)); }
            case "mace" -> { lvl.addAlwaysVisibleParticle(ParticleTypes.GUST_EMITTER_LARGE, x, y + 0.3, z, 0, 0, 0); var dust = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBBLESTONE.defaultBlockState()); for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; lvl.addAlwaysVisibleParticle(dust, x + Math.cos(a) * 0.5, y + 0.2, z + Math.sin(a) * 0.5, Math.cos(a) * 0.7, 0.35, Math.sin(a) * 0.7); lvl.addAlwaysVisibleParticle(ParticleTypes.CRIT, x, y + 0.5, z, Math.cos(a) * 0.5, 0.6, Math.sin(a) * 0.5); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.9f)); }
            case "christmas" -> { var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 20.0, r = 0.7 - (i * 0.015); lvl.addAlwaysVisibleParticle(ParticleTypes.SNOWFLAKE, x + Math.cos(a) * r, y + (i * 0.06), z + Math.sin(a) * r, 0, 0.05, 0); if (i % 3 == 0) { lvl.addAlwaysVisibleParticle(ParticleTypes.HAPPY_VILLAGER, x + (Math.random() - 0.5) * 1.2, y + 1.2 + Math.random(), z + (Math.random() - 0.5) * 1.2, 0, 0.1, 0); lvl.addAlwaysVisibleParticle(red, x, y + 1.5, z, (Math.random() - 0.5) * 0.5, 0.3, (Math.random() - 0.5) * 0.5); } } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BELL_BLOCK, 1.4f, 1.0f)); }
            case "santa" -> { var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); var snow = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SNOW_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) { double dx = (Math.random() - 0.5) * 0.9, dy = 0.4 + Math.random() * 1.2, dz = (Math.random() - 0.5) * 0.9; lvl.addAlwaysVisibleParticle(i % 2 == 0 ? red : snow, x, y + 1.0, z, dx, dy, dz); if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.2, z, dx * 1.2, dy, dz * 1.2); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 1.0f)); }
            case "moon" -> { for (int i = -12; i <= 12; i++) { double a = i * 0.15; double px = x + Math.cos(a) * 0.85, py = y + 2.2 + Math.sin(a) * 0.85; lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, px, py, z, 0, 0.03, 0); if (i % 2 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.SNOWFLAKE, px, py, z, (Math.random() - 0.5) * 0.1, -0.05, (Math.random() - 0.5) * 0.1); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BEACON_ACTIVATE, 1.5f, 0.7f)); }
            case "sun" -> { for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; lvl.addAlwaysVisibleParticle(ParticleTypes.FLAME, x, y + 1.5, z, Math.cos(a) * 0.45, Math.sin(a) * 0.45, Math.sin(a) * 0.45); lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.5, z, Math.cos(a) * 0.6, 0.25, Math.sin(a) * 0.6); if (i % 4 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.LAVA, x, y + 1.5, z, 0, 0.3, 0); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIRECHARGE_USE, 1.2f, 0.9f)); }
            case "universe" -> { for (int i = 0; i < 50; i++) { double a = (Math.PI * 2 * i) / 25.0, vy = ((i % 10) - 4.5) * 0.12; lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x, y + 1.3, z, Math.cos(a) * 0.65, vy, Math.sin(a) * 0.65); lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, x + Math.cos(a) * 0.8, y + 1.3 + vy, z + Math.sin(a) * 0.8, Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3); if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.WITCH, x, y + 1.4, z, (Math.random() - 0.5) * 1.1, Math.random() * 0.7, (Math.random() - 0.5) * 1.1); } if (CONFIG.killSound) { mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BEACON_ACTIVATE, 1.8f, 0.7f)); mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.8f)); } }
        }
    }

    private void onPop(Minecraft mc, ClientLevel lvl, Player p) {
        double x = p.getX(), y = p.getY() + 1.0, z = p.getZ();
        String mode = pick(CONFIG.popMode, POP_MODES);
        switch (mode) {
            case "crystal" -> NewEffects.crystal(mc, lvl, x, y, z, CONFIG.popSound);
            case "shield" -> NewEffects.shield(mc, lvl, x, y, z, CONFIG.popSound);
            case "thunder" -> NewEffects.thunder(mc, lvl, x, y, z, CONFIG.popSound);
            case "ghost" -> NewEffects.ghost(mc, lvl, x, y, z, CONFIG.popSound);
            case "supernova" -> NewEffects.supernova(mc, lvl, x, y, z, CONFIG.popSound);
            case "aurora" -> NewEffects.aurora(mc, lvl, x, y, z, CONFIG.popSound);
            case "blizzard" -> NewEffects.blizzard(mc, lvl, x, y, z, CONFIG.popSound);
            case "inferno" -> NewEffects.inferno(mc, lvl, x, y, z, CONFIG.popSound);
            case "starfall" -> NewEffects.starfall(mc, lvl, x, y, z, CONFIG.popSound);
            case "lotus" -> NewEffects.lotus(mc, lvl, x, y, z, CONFIG.popSound);
            case "runes" -> NewEffects.runes(mc, lvl, x, y, z, CONFIG.popSound);
            case "phoenix" -> { for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 20.0; lvl.addAlwaysVisibleParticle(ParticleTypes.FLAME, x + Math.cos(a) * 0.6, y, z + Math.sin(a) * 0.6, Math.cos(a) * 0.35, 0.35, Math.sin(a) * 0.35); lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.5, z, Math.cos(a) * 0.5, 0.4, Math.sin(a) * 0.5); } if (CONFIG.popSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BEACON_POWER_SELECT, 1.4f, 0.9f)); }
            case "angel" -> { for (int i = 0; i < 24; i++) { double a = (Math.PI * 2 * i) / 24.0; lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x + Math.cos(a) * 0.65, y + 1.35, z + Math.sin(a) * 0.65, 0, 0.04, 0); if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.HEART, x + Math.cos(a) * 0.8, y + 0.4, z + Math.sin(a) * 0.8, 0, 0.08, 0); } if (CONFIG.popSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BEACON_ACTIVATE, 1.6f, 0.8f)); }
            case "void" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 1.4, dy = (Math.random() - 0.5) * 1.4, dz = (Math.random() - 0.5) * 1.4; lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, x, y + 0.5, z, dx, dy, dz); lvl.addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, dx * 0.3, 0.15, dz * 0.3); } if (CONFIG.popSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.ENDER_EYE_DEATH, 1.1f, 0.9f)); }
            case "winter" -> { for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; lvl.addAlwaysVisibleParticle(ParticleTypes.SNOWFLAKE, x, y + 0.5, z, Math.cos(a) * 0.55, 0.25, Math.sin(a) * 0.55); lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, x, y + 0.5, z, Math.cos(a) * 0.4, 0.35, Math.sin(a) * 0.4); } if (CONFIG.popSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 0.9f)); }
            case "shockwave" -> { for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 40.0; lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x, y + 0.3, z, Math.cos(a) * 0.75, 0.08, Math.sin(a) * 0.75); lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.8, z, Math.cos(a) * 0.5, 0.45, Math.sin(a) * 0.5); } if (CONFIG.popSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIREWORK_ROCKET_BLAST, 1.2f, 0.9f)); }
        }
    }

    private void onEat(Minecraft mc, ClientLevel lvl, LocalPlayer p) {
        double x = p.getX(), y = p.getY() + 1.0, z = p.getZ();
        String mode = pick(CONFIG.eatMode, EAT_MODES);
        switch (mode) {
            case "gold_rush" -> NewEffects.goldRush(mc, lvl, x, y, z, CONFIG.eatSound);
            case "music" -> NewEffects.music(mc, lvl, x, y, z, CONFIG.eatSound);
            case "rainbow" -> NewEffects.rainbow(mc, lvl, x, y, z, CONFIG.eatSound);
            case "candy" -> NewEffects.candy(mc, lvl, x, y, z, CONFIG.eatSound);
            case "aura" -> NewEffects.aura(mc, lvl, x, y, z, CONFIG.eatSound);
            case "sakura" -> NewEffects.sakura(mc, lvl, x, y, z, CONFIG.eatSound);
            case "fireflies" -> NewEffects.fireflies(mc, lvl, x, y, z, CONFIG.eatSound);
            case "ocean" -> NewEffects.ocean(mc, lvl, x, y, z, CONFIG.eatSound);
            case "wizard" -> NewEffects.wizard(mc, lvl, x, y, z, CONFIG.eatSound);
            case "confetti" -> NewEffects.confetti(mc, lvl, x, y, z, CONFIG.eatSound);
            case "diamond" -> NewEffects.diamond(mc, lvl, x, y, z, CONFIG.eatSound);
            case "storm" -> NewEffects.storm(mc, lvl, x, y, z, CONFIG.eatSound);
            case "golden" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0, dx = Math.cos(a) * 0.35, dz = Math.sin(a) * 0.35; lvl.addAlwaysVisibleParticle(ParticleTypes.TOTEM_OF_UNDYING, x + dx, y, z + dz, dx * 0.4, 0.25, dz * 0.4); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.3f, 0.8f)); }
            case "heart" -> { for (int i = 0; i < 12; i++) { double a = (Math.PI * 2 * i) / 12.0; lvl.addAlwaysVisibleParticle(ParticleTypes.HEART, x + Math.cos(a) * 0.7, y + 0.3, z + Math.sin(a) * 0.7, 0, 0.08, 0); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f)); }
            case "sparkle" -> { for (int i = 0; i < 30; i++) lvl.addAlwaysVisibleParticle(ParticleTypes.ENCHANT, x, y + 0.5, z, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2); if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BELL_BLOCK, 1.5f, 0.0f + 1.0f)); }
            case "flame" -> { for (int i = 0; i < 20; i++) { double a = (Math.PI * 2 * i) / 20.0; lvl.addAlwaysVisibleParticle(ParticleTypes.FLAME, x + Math.cos(a) * 0.5, y, z + Math.sin(a) * 0.5, 0, 0.12, 0); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIRECHARGE_USE, 1.0f, 1.2f)); }
            case "dragon" -> { for (int i = 0; i < 28; i++) { double a = (Math.PI * 2 * i) / 28.0; lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, x + Math.cos(a) * 0.5, y + 0.3, z + Math.sin(a) * 0.5, Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.2f)); }
            case "emerald" -> { for (int i = 0; i < 24; i++) { double a = (Math.PI * 2 * i) / 24.0; lvl.addAlwaysVisibleParticle(ParticleTypes.HAPPY_VILLAGER, x + Math.cos(a) * 0.6, y + 0.3, z + Math.sin(a) * 0.6, 0, 0.1, 0); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.3f)); }
            case "frost" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0; lvl.addAlwaysVisibleParticle(ParticleTypes.SNOWFLAKE, x + Math.cos(a) * 0.5, y + 0.5, z + Math.sin(a) * 0.5, Math.cos(a) * 0.1, 0.05, Math.sin(a) * 0.1); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 1.2f)); }
            case "gift" -> { var gift = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE); for (int i = 0; i < 24; i++) { lvl.addAlwaysVisibleParticle(gift, x, y + 0.5, z, (Math.random() - 0.5) * 0.6, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.6); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BELL_BLOCK, 1.2f, 1.3f)); }
            case "cookie" -> { var crumb = new ItemParticleOption(ParticleTypes.ITEM, Items.COOKIE); for (int i = 0; i < 20; i++) { lvl.addAlwaysVisibleParticle(crumb, x, y + 0.6, z, (Math.random() - 0.5) * 0.4, 0.1 + Math.random() * 0.2, (Math.random() - 0.5) * 0.4); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.4f)); }
            case "galaxy" -> { for (int i = 0; i < 30; i++) { double a = (Math.PI * 2 * i) / 15.0; lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x + Math.cos(a) * 0.6, y + (i * 0.03), z + Math.sin(a) * 0.6, 0, 0.03, 0); if (i % 3 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.PORTAL, x, y + 0.5, z, Math.cos(a) * 0.4, 0.2, Math.sin(a) * 0.4); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BEACON_ACTIVATE, 1.0f, 1.5f)); }
            case "neon" -> { for (int i = 0; i < 28; i++) { double a = (Math.PI * 2 * i) / 28.0; lvl.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 0.6, y + 0.5, z + Math.sin(a) * 0.6, Math.cos(a) * 0.2, 0.1, Math.sin(a) * 0.2); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f)); }
            case "nebula" -> { for (int i = 0; i < 32; i++) { double a = (Math.PI * 2 * i) / 16.0; lvl.addAlwaysVisibleParticle(ParticleTypes.WITCH, x + Math.cos(a) * 0.5, y + (i * 0.025), z + Math.sin(a) * 0.5, 0, 0.04, 0); if (i % 2 == 0) lvl.addAlwaysVisibleParticle(ParticleTypes.END_ROD, x, y + 0.5, z, Math.cos(a) * 0.3, 0.15, Math.sin(a) * 0.3); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.4f)); }
        }
    }
}
