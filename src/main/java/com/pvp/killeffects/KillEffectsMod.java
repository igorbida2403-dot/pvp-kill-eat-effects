package com.pvp.killeffects;

import com.mojang.brigadier.arguments.DoubleArgumentType;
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
    public static ExtraSettings EXTRA = new ExtraSettings();
    private static final Map<Integer, Long> TARGETS = new HashMap<>();
    private static final Map<Integer, Integer> TOTEMS = new HashMap<>();
    private static final List<String> KILL_MODES = List.of("random", "lightning", "blood", "explosion", "soul", "wither", "sword", "mace", "christmas", "santa", "moon", "sun", "universe", "meteor", "nether", "cage", "tornado", "angel_wings", "blackhole", "fireworks", "dna", "ascend", "saturn", "lovestruck", "star", "volcano", "shatter", "thunderstorm", "crown", "tsunami", "reaper");
    private static final List<String> EAT_MODES = List.of("random", "golden", "heart", "sparkle", "flame", "dragon", "emerald", "frost", "gift", "cookie", "galaxy", "neon", "nebula", "gold_rush", "music", "rainbow", "candy", "aura", "sakura", "fireflies", "ocean", "wizard", "confetti", "diamond", "storm", "snowfall", "powerup", "lanterns", "bubblegum", "comet");
    private static final List<String> POP_MODES = List.of("random", "phoenix", "angel", "void", "winter", "shockwave", "crystal", "shield", "thunder", "ghost", "supernova", "aurora", "blizzard", "inferno", "starfall", "lotus", "runes", "rebirth", "soulfire", "dragon_wings", "clockwork", "crossflare");
    private static final List<String> HIT_MODES = List.of("random", "slash", "sparks", "fireburst", "frostbite", "zap", "ripple", "shadow", "stardust", "hearts", "coins", "bloodsplat", "venom", "crescent", "shockring", "embers", "confettihit", "runehit", "blossom", "gust", "crystalshard");
    private boolean wasEating = false;
    private int lastCount = 0;
    private InteractionHand eatHand = InteractionHand.MAIN_HAND;
    private int eatTicks = 0;

    @Override
    public void onInitializeClient() {
        CONFIG = KillEffectsConfig.load();
        EXTRA = ExtraSettings.load();

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClientSide() && CONFIG.killEnabled && entity instanceof LivingEntity && (!CONFIG.playersOnly || entity instanceof Player)) {
                TARGETS.put(entity.getId(), System.currentTimeMillis());
            }
            if (world.isClientSide() && EXTRA.hitEnabled && entity instanceof LivingEntity hitTarget && (!CONFIG.playersOnly || entity instanceof Player)) {
                Minecraft hm = Minecraft.getInstance();
                if (hm.level != null) onHit(hm, hm.level, hitTarget);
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
                .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { EXTRA.killScale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Scale] §f" + EXTRA.killScale)); return 1; })))
                .then(ClientCommands.literal("volume").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 2.0)).executes(c -> { EXTRA.killVolume = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Volume] §f" + EXTRA.killVolume)); return 1; })))
                .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", KILL_MODES))); return 1; }))
                .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { if (!previewKill(StringArgumentType.getString(c, "m").toLowerCase())) c.getSource().sendFeedback(Component.literal("§cUnknown mode")); return 1; })))
                .then(ClientCommands.literal("info").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[v7] §dKill: §f" + CONFIG.killMode + " §6Eat: §f" + CONFIG.eatMode + " §ePop: §f" + CONFIG.popMode)); return 1; }))
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.killEnabled = !CONFIG.killEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill] §f" + CONFIG.killEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.killSound = !CONFIG.killSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Sound] §f" + CONFIG.killSound)); return 1; }))
                .then(ClientCommands.literal("playersonly").executes(c -> { CONFIG.playersOnly = !CONFIG.playersOnly; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[PlayersOnly] §f" + CONFIG.playersOnly)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.killMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                    .executes(c -> { CONFIG.killMode = buildMode(StringArgumentType.getString(c, "m"), null, KILL_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §f" + CONFIG.killMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, KILL_MODES))
                        .executes(c -> { CONFIG.killMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), KILL_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §f" + CONFIG.killMode)); return 1; })))));
            d.register(ClientCommands.literal("eateffect")
                .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { EXTRA.eatScale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Scale] §f" + EXTRA.eatScale)); return 1; })))
                .then(ClientCommands.literal("volume").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 2.0)).executes(c -> { EXTRA.eatVolume = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Volume] §f" + EXTRA.eatVolume)); return 1; })))
                .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", EAT_MODES))); return 1; }))
                .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { EAT_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { if (!previewEat(StringArgumentType.getString(c, "m").toLowerCase())) c.getSource().sendFeedback(Component.literal("§cUnknown mode")); return 1; })))
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.eatEnabled = !CONFIG.eatEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat] §f" + CONFIG.eatEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.eatSound = !CONFIG.eatSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Sound] §f" + CONFIG.eatSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.eatMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { EAT_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                    .executes(c -> { CONFIG.eatMode = buildMode(StringArgumentType.getString(c, "m"), null, EAT_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §f" + CONFIG.eatMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, EAT_MODES))
                        .executes(c -> { CONFIG.eatMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), EAT_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §f" + CONFIG.eatMode)); return 1; })))));
            d.register(ClientCommands.literal("hiteffect")
                .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.hitEnabled = !EXTRA.hitEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit] §f" + EXTRA.hitEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { EXTRA.hitSound = !EXTRA.hitSound; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit Sound] §f" + EXTRA.hitSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { EXTRA.hitMode = "random"; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { EXTRA.hitScale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit Scale] §f" + EXTRA.hitScale)); return 1; })))
                .then(ClientCommands.literal("volume").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 2.0)).executes(c -> { EXTRA.hitVolume = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit Volume] §f" + EXTRA.hitVolume)); return 1; })))
                .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", HIT_MODES))); return 1; }))
                .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { HIT_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { if (!previewHit(StringArgumentType.getString(c, "m").toLowerCase())) c.getSource().sendFeedback(Component.literal("§cUnknown mode")); return 1; })))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { HIT_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                    .executes(c -> { EXTRA.hitMode = buildMode(StringArgumentType.getString(c, "m"), null, HIT_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit Mode] §f" + EXTRA.hitMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, HIT_MODES))
                        .executes(c -> { EXTRA.hitMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), HIT_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Hit Mode] §f" + EXTRA.hitMode)); return 1; })))));
            d.register(ClientCommands.literal("popeffect")
                .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { EXTRA.popScale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Scale] §f" + EXTRA.popScale)); return 1; })))
                .then(ClientCommands.literal("volume").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 2.0)).executes(c -> { EXTRA.popVolume = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Volume] §f" + EXTRA.popVolume)); return 1; })))
                .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", POP_MODES))); return 1; }))
                .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { POP_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { if (!previewPop(StringArgumentType.getString(c, "m").toLowerCase())) c.getSource().sendFeedback(Component.literal("§cUnknown mode")); return 1; })))
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.popEnabled = !CONFIG.popEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop] §f" + CONFIG.popEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.popSound = !CONFIG.popSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Sound] §f" + CONFIG.popSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.popMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { POP_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                    .executes(c -> { CONFIG.popMode = buildMode(StringArgumentType.getString(c, "m"), null, POP_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §f" + CONFIG.popMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, POP_MODES))
                        .executes(c -> { CONFIG.popMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), POP_MODES); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §f" + CONFIG.popMode)); return 1; })))));
        });
    }

    private static String buildMode(String m, String list, List<String> all) {
        m = m.toLowerCase();
        boolean combo = m.equals("combo");
        if ((!m.equals("random") && !combo) || list == null) return m;
        List<String> ok = new java.util.ArrayList<>();
        for (String s : list.toLowerCase().split("[\\s,]+")) {
            if (!s.isEmpty() && !s.equals("random") && all.contains(s) && !ok.contains(s)) ok.add(s);
        }
        return ok.isEmpty() ? "random" : (combo ? "combo:" : "random:") + String.join(",", ok);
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
        applyKill();
        for (String m : modes(CONFIG.killMode, KILL_MODES)) fxKill(mc, lvl, t.getX(), t.getY(), t.getZ(), m);
    }

    private void fxKill(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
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
            case "shatter" -> NewEffects.shatter(mc, lvl, x, y, z, CONFIG.killSound);
            case "thunderstorm" -> NewEffects.thunderstorm(mc, lvl, x, y, z, CONFIG.killSound);
            case "crown" -> NewEffects.crown(mc, lvl, x, y, z, CONFIG.killSound);
            case "tsunami" -> NewEffects.tsunami(mc, lvl, x, y, z, CONFIG.killSound);
            case "reaper" -> NewEffects.reaper(mc, lvl, x, y, z, CONFIG.killSound);
            case "lightning" -> { LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl); b.setPos(x, y, z); b.setVisualOnly(true); lvl.addEntity(b); if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.5f); }
            case "blood" -> { var p = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) NewEffects.emit(lvl, x, y, z, p, x, y + 1, z, (Math.random() - 0.5) * 0.8, Math.random() * 1.5, (Math.random() - 0.5) * 0.8); if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.STONE_BREAK, 0.8f, 1.0f); }
            case "explosion" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 1.2, dy = Math.random() * 1.2, dz = (Math.random() - 0.5) * 1.2; NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1, z, dx, dy, dz); if (i % 4 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.HEART, x, y + 1.2, z, dx * 0.5, dy * 0.5, dz * 0.5); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.1f, 0.9f); }
            case "soul" -> { for (int i = 0; i < 30; i++) { double dx = (Math.random() - 0.5) * 0.6, dy = 0.05 + Math.random() * 0.15, dz = (Math.random() - 0.5) * 0.6; NewEffects.emit(lvl, x, y, z, ParticleTypes.SOUL, x, y + 0.5, z, dx, dy, dz); NewEffects.emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y + 0.5, z, dx * 1.2, dy * 1.5, dz * 1.2); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 1.0f); }
            case "wither" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 0.9, dy = Math.random() * 1.8, dz = (Math.random() - 0.5) * 0.9; NewEffects.emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, dx * 0.4, dy * 0.2, dz * 0.4); NewEffects.emit(lvl, x, y, z, ParticleTypes.WITCH, x, y + 1.0, z, dx, dy * 0.5, dz); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.WITHER_SPAWN, 1.4f, 0.35f); }
            case "sword" -> { for (int i = -5; i <= 5; i++) { double off = i * 0.22; NewEffects.emit(lvl, x, y, z, ParticleTypes.CRIT, x + off, y + 1.0 + off, z + off, 0, 0.1, 0); NewEffects.emit(lvl, x, y, z, ParticleTypes.ENCHANTED_HIT, x - off, y + 1.0 + off, z + off, 0, 0.1, 0); } NewEffects.emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y + 1.1, z, 0, 0, 0); if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.1f, 1.0f); }
            case "mace" -> { NewEffects.emit(lvl, x, y, z, ParticleTypes.GUST_EMITTER_LARGE, x, y + 0.3, z, 0, 0, 0); var dust = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBBLESTONE.defaultBlockState()); for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; NewEffects.emit(lvl, x, y, z, dust, x + Math.cos(a) * 0.5, y + 0.2, z + Math.sin(a) * 0.5, Math.cos(a) * 0.7, 0.35, Math.sin(a) * 0.7); NewEffects.emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 0.5, z, Math.cos(a) * 0.5, 0.6, Math.sin(a) * 0.5); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.9f); }
            case "christmas" -> { var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 20.0, r = 0.7 - (i * 0.015); NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * r, y + (i * 0.06), z + Math.sin(a) * r, 0, 0.05, 0); if (i % 3 == 0) { NewEffects.emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + (Math.random() - 0.5) * 1.2, y + 1.2 + Math.random(), z + (Math.random() - 0.5) * 1.2, 0, 0.1, 0); NewEffects.emit(lvl, x, y, z, red, x, y + 1.5, z, (Math.random() - 0.5) * 0.5, 0.3, (Math.random() - 0.5) * 0.5); } } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.BELL_BLOCK, 1.4f, 1.0f); }
            case "santa" -> { var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); var snow = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SNOW_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) { double dx = (Math.random() - 0.5) * 0.9, dy = 0.4 + Math.random() * 1.2, dz = (Math.random() - 0.5) * 0.9; NewEffects.emit(lvl, x, y, z, i % 2 == 0 ? red : snow, x, y + 1.0, z, dx, dy, dz); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.2, z, dx * 1.2, dy, dz * 1.2); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 1.0f); }
            case "moon" -> { for (int i = -12; i <= 12; i++) { double a = i * 0.15; double px = x + Math.cos(a) * 0.85, py = y + 2.2 + Math.sin(a) * 0.85; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, z, 0, 0.03, 0); if (i % 2 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, px, py, z, (Math.random() - 0.5) * 0.1, -0.05, (Math.random() - 0.5) * 0.1); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.5f, 0.7f); }
            case "sun" -> { for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.FLAME, x, y + 1.5, z, Math.cos(a) * 0.45, Math.sin(a) * 0.45, Math.sin(a) * 0.45); NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.5, z, Math.cos(a) * 0.6, 0.25, Math.sin(a) * 0.6); if (i % 4 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.LAVA, x, y + 1.5, z, 0, 0.3, 0); } if (CONFIG.killSound) NewEffects.play(mc, SoundEvents.FIRECHARGE_USE, 1.2f, 0.9f); }
            case "universe" -> { for (int i = 0; i < 50; i++) { double a = (Math.PI * 2 * i) / 25.0, vy = ((i % 10) - 4.5) * 0.12; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 1.3, z, Math.cos(a) * 0.65, vy, Math.sin(a) * 0.65); NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.8, y + 1.3 + vy, z + Math.sin(a) * 0.8, Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.WITCH, x, y + 1.4, z, (Math.random() - 0.5) * 1.1, Math.random() * 0.7, (Math.random() - 0.5) * 1.1); } if (CONFIG.killSound) { NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.8f, 0.7f); NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.8f); } }
        }
    }

    private void onPop(Minecraft mc, ClientLevel lvl, Player p) {
        applyPop();
        for (String m : modes(CONFIG.popMode, POP_MODES)) fxPop(mc, lvl, p.getX(), p.getY() + 1.0, p.getZ(), m);
    }

    private void fxPop(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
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
            case "rebirth" -> NewEffects.rebirth(mc, lvl, x, y, z, CONFIG.popSound);
            case "soulfire" -> NewEffects.soulfire(mc, lvl, x, y, z, CONFIG.popSound);
            case "dragon_wings" -> NewEffects.dragonWings(mc, lvl, x, y, z, CONFIG.popSound);
            case "clockwork" -> NewEffects.clockwork(mc, lvl, x, y, z, CONFIG.popSound);
            case "crossflare" -> NewEffects.crossflare(mc, lvl, x, y, z, CONFIG.popSound);
            case "phoenix" -> { for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 20.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 0.6, y, z + Math.sin(a) * 0.6, Math.cos(a) * 0.35, 0.35, Math.sin(a) * 0.35); NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.5, z, Math.cos(a) * 0.5, 0.4, Math.sin(a) * 0.5); } if (CONFIG.popSound) NewEffects.play(mc, SoundEvents.BEACON_POWER_SELECT, 1.4f, 0.9f); }
            case "angel" -> { for (int i = 0; i < 24; i++) { double a = (Math.PI * 2 * i) / 24.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.65, y + 1.35, z + Math.sin(a) * 0.65, 0, 0.04, 0); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.HEART, x + Math.cos(a) * 0.8, y + 0.4, z + Math.sin(a) * 0.8, 0, 0.08, 0); } if (CONFIG.popSound) NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.6f, 0.8f); }
            case "void" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 1.4, dy = (Math.random() - 0.5) * 1.4, dz = (Math.random() - 0.5) * 1.4; NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y + 0.5, z, dx, dy, dz); NewEffects.emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, dx * 0.3, 0.15, dz * 0.3); } if (CONFIG.popSound) NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 1.1f, 0.9f); }
            case "winter" -> { for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x, y + 0.5, z, Math.cos(a) * 0.55, 0.25, Math.sin(a) * 0.55); NewEffects.emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y + 0.5, z, Math.cos(a) * 0.4, 0.35, Math.sin(a) * 0.4); } if (CONFIG.popSound) NewEffects.play(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 0.9f); }
            case "shockwave" -> { for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 40.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 0.3, z, Math.cos(a) * 0.75, 0.08, Math.sin(a) * 0.75); NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.8, z, Math.cos(a) * 0.5, 0.45, Math.sin(a) * 0.5); } if (CONFIG.popSound) NewEffects.play(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.2f, 0.9f); }
        }
    }

    private void onEat(Minecraft mc, ClientLevel lvl, LocalPlayer p) {
        applyEat();
        for (String m : modes(CONFIG.eatMode, EAT_MODES)) fxEat(mc, lvl, p.getX(), p.getY() + 1.0, p.getZ(), m);
    }

    private void fxEat(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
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
            case "snowfall" -> NewEffects.snowfall(mc, lvl, x, y, z, CONFIG.eatSound);
            case "powerup" -> NewEffects.powerup(mc, lvl, x, y, z, CONFIG.eatSound);
            case "lanterns" -> NewEffects.lanterns(mc, lvl, x, y, z, CONFIG.eatSound);
            case "bubblegum" -> NewEffects.bubblegum(mc, lvl, x, y, z, CONFIG.eatSound);
            case "comet" -> NewEffects.comet(mc, lvl, x, y, z, CONFIG.eatSound);
            case "golden" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0, dx = Math.cos(a) * 0.35, dz = Math.sin(a) * 0.35; NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + dx, y, z + dz, dx * 0.4, 0.25, dz * 0.4); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.3f, 0.8f); }
            case "heart" -> { for (int i = 0; i < 12; i++) { double a = (Math.PI * 2 * i) / 12.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.HEART, x + Math.cos(a) * 0.7, y + 0.3, z + Math.sin(a) * 0.7, 0, 0.08, 0); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f); }
            case "sparkle" -> { for (int i = 0; i < 30; i++) NewEffects.emit(lvl, x, y, z, ParticleTypes.ENCHANT, x, y + 0.5, z, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2); if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.BELL_BLOCK, 1.5f, 0.0f + 1.0f); }
            case "flame" -> { for (int i = 0; i < 20; i++) { double a = (Math.PI * 2 * i) / 20.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 0.5, y, z + Math.sin(a) * 0.5, 0, 0.12, 0); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 1.2f); }
            case "dragon" -> { for (int i = 0; i < 28; i++) { double a = (Math.PI * 2 * i) / 28.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.5, y + 0.3, z + Math.sin(a) * 0.5, Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.2f); }
            case "emerald" -> { for (int i = 0; i < 24; i++) { double a = (Math.PI * 2 * i) / 24.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + Math.cos(a) * 0.6, y + 0.3, z + Math.sin(a) * 0.6, 0, 0.1, 0); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.3f); }
            case "frost" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * 0.5, y + 0.5, z + Math.sin(a) * 0.5, Math.cos(a) * 0.1, 0.05, Math.sin(a) * 0.1); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 1.2f); }
            case "gift" -> { var gift = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE); for (int i = 0; i < 24; i++) { NewEffects.emit(lvl, x, y, z, gift, x, y + 0.5, z, (Math.random() - 0.5) * 0.6, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.6); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.3f); }
            case "cookie" -> { var crumb = new ItemParticleOption(ParticleTypes.ITEM, Items.COOKIE); for (int i = 0; i < 20; i++) { NewEffects.emit(lvl, x, y, z, crumb, x, y + 0.6, z, (Math.random() - 0.5) * 0.4, 0.1 + Math.random() * 0.2, (Math.random() - 0.5) * 0.4); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.4f); }
            case "galaxy" -> { for (int i = 0; i < 30; i++) { double a = (Math.PI * 2 * i) / 15.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.6, y + (i * 0.03), z + Math.sin(a) * 0.6, 0, 0.03, 0); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y + 0.5, z, Math.cos(a) * 0.4, 0.2, Math.sin(a) * 0.4); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 1.5f); }
            case "neon" -> { for (int i = 0; i < 28; i++) { double a = (Math.PI * 2 * i) / 28.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 0.6, y + 0.5, z + Math.sin(a) * 0.6, Math.cos(a) * 0.2, 0.1, Math.sin(a) * 0.2); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f); }
            case "nebula" -> { for (int i = 0; i < 32; i++) { double a = (Math.PI * 2 * i) / 16.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.WITCH, x + Math.cos(a) * 0.5, y + (i * 0.025), z + Math.sin(a) * 0.5, 0, 0.04, 0); if (i % 2 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 0.5, z, Math.cos(a) * 0.3, 0.15, Math.sin(a) * 0.3); } if (CONFIG.eatSound) NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.4f); }
        }
    }

    private static List<String> modes(String cfg, List<String> all) {
        if (cfg.startsWith("combo:")) {
            List<String> ok = new java.util.ArrayList<>();
            for (String s : cfg.substring(6).split(",")) {
                if (all.contains(s) && !s.equals("random")) ok.add(s);
            }
            if (!ok.isEmpty()) return ok;
        }
        boolean combo = cfg.equals("combo") || cfg.startsWith("combo:");
        return List.of(pick(combo ? "random" : cfg, all));
    }

    private void applyKill() { NewEffects.SCALE = EXTRA.killScale; NewEffects.VOLUME = (float) EXTRA.killVolume; }
    private void applyEat() { NewEffects.SCALE = EXTRA.eatScale; NewEffects.VOLUME = (float) EXTRA.eatVolume; }
    private void applyPop() { NewEffects.SCALE = EXTRA.popScale; NewEffects.VOLUME = (float) EXTRA.popVolume; }
    private void applyHit() { NewEffects.SCALE = EXTRA.hitScale; NewEffects.VOLUME = (float) EXTRA.hitVolume; }

    private boolean previewKill(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", KILL_MODES);
        if (!KILL_MODES.contains(mode)) return false;
        applyKill();
        double yaw = Math.toRadians(mc.player.getYRot());
        fxKill(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 3, mc.player.getY(), mc.player.getZ() + Math.cos(yaw) * 3, mode);
        return true;
    }

    private boolean previewPop(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", POP_MODES);
        if (!POP_MODES.contains(mode)) return false;
        applyPop();
        fxPop(mc, mc.level, mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ(), mode);
        return true;
    }

    private boolean previewEat(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", EAT_MODES);
        if (!EAT_MODES.contains(mode)) return false;
        applyEat();
        fxEat(mc, mc.level, mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ(), mode);
        return true;
    }

    private boolean previewHit(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", HIT_MODES);
        if (!HIT_MODES.contains(mode)) return false;
        applyHit();
        double yaw = Math.toRadians(mc.player.getYRot());
        fxHit(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 2.5, mc.player.getY() + 1.0, mc.player.getZ() + Math.cos(yaw) * 2.5, mode);
        return true;
    }

    private void onHit(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        applyHit();
        for (String m : modes(EXTRA.hitMode, HIT_MODES)) fxHit(mc, lvl, t.getX(), t.getY() + t.getBbHeight() * 0.6, t.getZ(), m);
    }

    private void fxHit(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = EXTRA.hitSound;
        switch (mode) {
            case "slash" -> NewEffects.slash(mc, lvl, x, y, z, s);
            case "sparks" -> NewEffects.sparks(mc, lvl, x, y, z, s);
            case "fireburst" -> NewEffects.fireburst(mc, lvl, x, y, z, s);
            case "frostbite" -> NewEffects.frostbite(mc, lvl, x, y, z, s);
            case "zap" -> NewEffects.zap(mc, lvl, x, y, z, s);
            case "ripple" -> NewEffects.ripple(mc, lvl, x, y, z, s);
            case "shadow" -> NewEffects.shadow(mc, lvl, x, y, z, s);
            case "stardust" -> NewEffects.stardust(mc, lvl, x, y, z, s);
            case "hearts" -> NewEffects.hearts(mc, lvl, x, y, z, s);
            case "coins" -> NewEffects.coins(mc, lvl, x, y, z, s);
            case "bloodsplat" -> NewEffects.bloodsplat(mc, lvl, x, y, z, s);
            case "venom" -> NewEffects.venom(mc, lvl, x, y, z, s);
            case "crescent" -> NewEffects.crescent(mc, lvl, x, y, z, s);
            case "shockring" -> NewEffects.shockring(mc, lvl, x, y, z, s);
            case "embers" -> NewEffects.embers(mc, lvl, x, y, z, s);
            case "confettihit" -> NewEffects.confettihit(mc, lvl, x, y, z, s);
            case "runehit" -> NewEffects.runehit(mc, lvl, x, y, z, s);
            case "blossom" -> NewEffects.blossom(mc, lvl, x, y, z, s);
            case "gust" -> NewEffects.gust(mc, lvl, x, y, z, s);
            case "crystalshard" -> NewEffects.crystalshard(mc, lvl, x, y, z, s);
        }
    }
}
