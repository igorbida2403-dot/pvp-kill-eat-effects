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
        for (String m : modes(CONFIG.killMode, KILL_MODES)) KillDispatch.fxKill(mc, lvl, t.getX(), t.getY(), t.getZ(), m);
    }

    private void onPop(Minecraft mc, ClientLevel lvl, Player p) {
        applyPop();
        for (String m : modes(CONFIG.popMode, POP_MODES)) PopEatDispatch.fxPop(mc, lvl, p.getX(), p.getY() + 1.0, p.getZ(), m);
    }

    private void onEat(Minecraft mc, ClientLevel lvl, LocalPlayer p) {
        applyEat();
        for (String m : modes(CONFIG.eatMode, EAT_MODES)) PopEatDispatch.fxEat(mc, lvl, p.getX(), p.getY() + 1.0, p.getZ(), m);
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
        KillDispatch.fxKill(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 3, mc.player.getY(), mc.player.getZ() + Math.cos(yaw) * 3, mode);
        return true;
    }

    private boolean previewPop(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", POP_MODES);
        if (!POP_MODES.contains(mode)) return false;
        applyPop();
        PopEatDispatch.fxPop(mc, mc.level, mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ(), mode);
        return true;
    }

    private boolean previewEat(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", EAT_MODES);
        if (!EAT_MODES.contains(mode)) return false;
        applyEat();
        PopEatDispatch.fxEat(mc, mc.level, mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ(), mode);
        return true;
    }

    private boolean previewHit(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", HIT_MODES);
        if (!HIT_MODES.contains(mode)) return false;
        applyHit();
        double yaw = Math.toRadians(mc.player.getYRot());
        HitDispatch.fxHit(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 2.5, mc.player.getY() + 1.0, mc.player.getZ() + Math.cos(yaw) * 2.5, mode);
        return true;
    }

    private void onHit(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        applyHit();
        for (String m : modes(EXTRA.hitMode, HIT_MODES)) HitDispatch.fxHit(mc, lvl, t.getX(), t.getY() + t.getBbHeight() * 0.6, t.getZ(), m);
    }

}
