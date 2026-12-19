package com.pvp.killeffects;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class KillEffectsMod implements ClientModInitializer {
    public static KillEffectsConfig CONFIG;
    private static final Map<Integer, Long> TARGETS = new HashMap<>();
    private boolean wasEating = false;
    private int lastTicks = 0;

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
            LocalPlayer p = mc.player;
            if (CONFIG.eatEnabled) {
                if (p.isUsingItem() && p.getUseItem().has(DataComponents.FOOD)) {
                    wasEating = true;
                    lastTicks = p.getUseItemRemainingTicks();
                } else if (wasEating) {
                    if (lastTicks <= 2) onEat(mc, mc.level, p);
                    wasEating = false;
                    lastTicks = 0;
                }
            }
        });

        ClientCommandRegistrationCallback.EVENT.register((d, reg) -> {
            d.register(ClientCommandManager.literal("killeffect")
                .then(ClientCommandManager.literal("toggle").executes(c -> { CONFIG.killEnabled = !CONFIG.killEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill] §f" + CONFIG.killEnabled)); return 1; }))
                .then(ClientCommandManager.literal("sound").executes(c -> { CONFIG.killSound = !CONFIG.killSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Sound] §f" + CONFIG.killSound)); return 1; }))
                .then(ClientCommandManager.literal("playersonly").executes(c -> { CONFIG.playersOnly = !CONFIG.playersOnly; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[PlayersOnly] §f" + CONFIG.playersOnly)); return 1; }))
                .then(ClientCommandManager.literal("mode").then(ClientCommandManager.argument("m", StringArgumentType.word()).executes(c -> { CONFIG.killMode = StringArgumentType.getString(c, "m").toLowerCase(); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§d[Kill Mode] §f" + CONFIG.killMode)); return 1; }))));
            d.register(ClientCommandManager.literal("eateffect")
                .then(ClientCommandManager.literal("toggle").executes(c -> { CONFIG.eatEnabled = !CONFIG.eatEnabled; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat] §f" + CONFIG.eatEnabled)); return 1; }))
                .then(ClientCommandManager.literal("sound").executes(c -> { CONFIG.eatSound = !CONFIG.eatSound; CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Sound] §f" + CONFIG.eatSound)); return 1; }))
                .then(ClientCommandManager.literal("mode").then(ClientCommandManager.argument("m", StringArgumentType.word()).executes(c -> { CONFIG.eatMode = StringArgumentType.getString(c, "m").toLowerCase(); CONFIG.save(); c.getSource().sendFeedback(Component.literal("§6[Eat Mode] §f" + CONFIG.eatMode)); return 1; }))));
        });
    }

    private void onKill(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        double x = t.getX(), y = t.getY(), z = t.getZ();
        switch (CONFIG.killMode) {
            case "lightning" -> { LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl); b.setPos(x, y, z); b.setVisualOnly(true); lvl.addEntity(b); if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.TRIDENT_THUNDER.value(), 1.2f, 0.7f)); }
            case "blood" -> { var p = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) lvl.addParticle(p, x, y + 1, z, (lvl.random.nextDouble() - 0.5) * 0.8, lvl.random.nextDouble() * 1.5, (lvl.random.nextDouble() - 0.5) * 0.8); if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.STONE_BREAK, 0.8f, 1.0f)); }
            case "explosion" -> { for (int i = 0; i < 40; i++) { double dx = (lvl.random.nextDouble() - 0.5) * 1.2, dy = lvl.random.nextDouble() * 1.2, dz = (lvl.random.nextDouble() - 0.5) * 1.2; lvl.addParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 1, z, dx, dy, dz); if (i % 4 == 0) lvl.addParticle(ParticleTypes.HEART, x, y + 1.2, z, dx * 0.5, dy * 0.5, dz * 0.5); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIREWORK_ROCKET_BLAST, 1.1f, 0.9f)); }
            case "soul" -> { for (int i = 0; i < 30; i++) { double dx = (lvl.random.nextDouble() - 0.5) * 0.6, dy = 0.05 + lvl.random.nextDouble() * 0.15, dz = (lvl.random.nextDouble() - 0.5) * 0.6; lvl.addParticle(ParticleTypes.SOUL, x, y + 0.5, z, dx, dy, dz); lvl.addParticle(ParticleTypes.SOUL_FIRE_FLAME, x, y + 0.5, z, dx * 1.2, dy * 1.5, dz * 1.2); } if (CONFIG.killSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.SOUL_ESCAPE.value(), 1.2f, 1.0f)); }
        }
    }

    private void onEat(Minecraft mc, ClientLevel lvl, LocalPlayer p) {
        double x = p.getX(), y = p.getY() + 1.0, z = p.getZ();
        switch (CONFIG.eatMode) {
            case "golden" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0, dx = Math.cos(a) * 0.35, dz = Math.sin(a) * 0.35; lvl.addParticle(ParticleTypes.TOTEM_OF_UNDYING, x + dx, y, z + dz, dx * 0.4, 0.25, dz * 0.4); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.3f, 0.8f)); }
            case "heart" -> { for (int i = 0; i < 12; i++) { double a = (Math.PI * 2 * i) / 12.0; lvl.addParticle(ParticleTypes.HEART, x + Math.cos(a) * 0.7, y + 0.3, z + Math.sin(a) * 0.7, 0, 0.08, 0); } if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f)); }
            case "sparkle" -> { for (int i = 0; i < 30; i++) lvl.addParticle(ParticleTypes.ENCHANT, x, y + 0.5, z, (lvl.random.nextDouble() - 0.5) * 1.2, (lvl.random.nextDouble() - 0.5) * 1.2, (lvl.random.nextDouble() - 0.5) * 1.2); if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_BELL.value(), 1.5f, 0.8f)); }
            case "flame" -> { for (int i = 0; i < 20; i++) lvl.addParticle(ParticleTypes.FLAME, x, y - 0.2, z, (lvl.random.nextDouble() - 0.5) * 0.6, lvl.random.nextDouble() * 0.4, (lvl.random.nextDouble() - 0.5) * 0.6); if (CONFIG.eatSound) mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIRECHARGE_USE, 1.4f, 0.5f)); }
        }
    }
}
