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
    private static final List<String> KILL_MODES = List.of("random", "lightning", "blood", "explosion", "soul", "wither", "sword", "mace", "christmas", "santa", "moon", "sun", "universe");
    private static final List<String> EAT_MODES = List.of("random", "golden", "heart", "sparkle", "flame", "dragon", "emerald", "frost", "gift", "cookie", "galaxy", "neon", "nebula");
    private static final List<String> POP_MODES = List.of("random", "phoenix", "angel", "void", "winter", "shockwave");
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
                .then(ClientCommands.literal("info").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[v5] §dKill: §f" + CONFIG.killMode + " §6Eat: §f" + CONFIG.eatMode + " §ePop: §f" + CONFIG.popMode)); return 1; }))
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.killEnabled = !CONFIG.killEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill] §f" + CONFIG.killEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.killSound = !CONFIG.killSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Sound] §f" + CONFIG.killSound)); return 1; }))
                .then(ClientCommands.literal("playersonly").executes(c -> { CONFIG.playersOnly = !CONFIG.playersOnly; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[PlayersOnly] §f" + CONFIG.playersOnly)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.killMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { CONFIG.killMode = StringArgumentType.getString(c, "m").toLowerCase(); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §f" + CONFIG.killMode)); return 1; }))));
            d.register(ClientCommands.literal("eateffect")
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.eatEnabled = !CONFIG.eatEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat] §f" + CONFIG.eatEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.eatSound = !CONFIG.eatSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Sound] §f" + CONFIG.eatSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.eatMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { EAT_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { CONFIG.eatMode = StringArgumentType.getString(c, "m").toLowerCase(); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §f" + CONFIG.eatMode)); return 1; }))));
            d.register(ClientCommands.literal("popeffect")
                .then(ClientCommands.literal("toggle").executes(c -> { CONFIG.popEnabled = !CONFIG.popEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop] §f" + CONFIG.popEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { CONFIG.popSound = !CONFIG.popSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Sound] §f" + CONFIG.popSound)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { CONFIG.popMode = "random"; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { POP_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { CONFIG.popMode = StringArgumentType.getString(c, "m").toLowerCase(); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§e[Pop Mode] §f" + CONFIG.popMode)); return 1; }))));
        });
    }

    private void onKill(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        double x = t.getX(), y = t.getY(), z = t.getZ();
        String mode = CONFIG.killMode.equals("random") ? KILL_MODES.get(1 + (int)(Math.random() * (KILL_MODES.size() - 1))) : CONFIG.killMode;
        switch (mode) {
            case "lightning" -> { LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl); b.setPos(x, y, z); b.setVisualOnly(true); lvl.addEntity(b); if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.5f)); }
