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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class KillEffectsMod implements ClientModInitializer {
    public static KillEffectsConfig CONFIG;
    private static final Map<Integer, Long> RECENT_TARGETS = new HashMap<>();

    private boolean wasEating = false;
    private int lastUseRemaining = 0;

    @Override
    public void onInitializeClient() {
        CONFIG = KillEffectsConfig.load();

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClientSide() && CONFIG.killEnabled && entity instanceof LivingEntity) {
                if (!CONFIG.playersOnly || entity instanceof Player) {
                    RECENT_TARGETS.put(entity.getId(), System.currentTimeMillis());
                }
            }
            return InteractionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.level == null || client.player == null) return;

            if (CONFIG.killEnabled) {
                long now = System.currentTimeMillis();
                Iterator<Map.Entry<Integer, Long>> it = RECENT_TARGETS.entrySet().iterator();

                while (it.hasNext()) {
                    Map.Entry<Integer, Long> entry = it.next();
                    if (now - entry.getValue() > 5000) {
                        it.remove();
                        continue;
                    }

                    Entity entity = client.level.getEntity(entry.getKey());
                    if (entity instanceof LivingEntity living && (living.isDeadOrDying() || living.getHealth() <= 0)) {
                        spawnKillEffect(client, client.level, living);
                        it.remove();
                    }
                }
            }

            LocalPlayer player = client.player;
            if (CONFIG.eatEnabled) {
                ItemStack activeItem = player.getUseItem();
                boolean isEatingNow = player.isUsingItem() && activeItem.has(DataComponents.FOOD);

                if (isEatingNow) {
                    wasEating = true;
                    lastUseRemaining = player.getUseItemRemainingTicks();
                } else if (wasEating) {
                    if (lastUseRemaining <= 2) {
                        spawnEatEffect(client, client.level, player);
                    }
                    wasEating = false;
                    lastUseRemaining = 0;
                }
            }
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("killeffect")
                .then(ClientCommandManager.literal("toggle").executes(ctx -> {
                    CONFIG.killEnabled = !CONFIG.killEnabled;
                    CONFIG.save();
                    ctx.getSource().sendFeedback(Component.literal("§d[KillEffects] §fКіли: " + (CONFIG.killEnabled ? "§aУвімкнено" : "§cВимкнено")));
                    return 1;
                }))
                .then(ClientCommandManager.literal("mode")
                    .then(ClientCommandManager.argument("type", StringArgumentType.word()).executes(ctx -> {
                        String type = StringArgumentType.getString(ctx, "type").toLowerCase();
                        if (type.equals("lightning") || type.equals("blood") || type.equals("explosion") || type.equals("soul")) {
                            CONFIG.killMode = type;
                            CONFIG.save();
                            ctx.getSource().sendFeedback(Component.literal("§d[KillEffects] §fРежим кілу: §b" + type));
                        } else {
                            ctx.getSource().sendFeedback(Component.literal("§cДоступні: lightning, blood, explosion, soul"));
                        }
                        return 1;
                    })))
                .then(ClientCommandManager.literal("playersonly").executes(ctx -> {
                    CONFIG.playersOnly = !CONFIG.playersOnly;
                    CONFIG.save();
                    ctx.getSource().sendFeedback(Component.literal("§d[KillEffects] §fТільки гравці: " + (CONFIG.playersOnly ? "§aТак" : "§cНі")));
                    return 1;
                }))
                .then(ClientCommandManager.literal("sound").executes(ctx -> {
                    CONFIG.killSound = !CONFIG.killSound;
                    CONFIG.save();
                    ctx.getSource().sendFeedback(Component.literal("§d[KillEffects] §fЗвук кілу: " + (CONFIG.killSound ? "§aУвімкнено" : "§cВимкнено")));
                    return 1;
                }))
            );

            dispatcher.register(ClientCommandManager.literal("eateffect")
                .then(ClientCommandManager.literal("toggle").executes(ctx -> {
                    CONFIG.eatEnabled = !CONFIG.eatEnabled;
                    CONFIG.save();
                    ctx.getSource().sendFeedback(Component.literal("§6[EatEffects] §fЇжа: " + (CONFIG.eatEnabled ? "§aУвімкнено" : "§cВимкнено")));
                    return 1;
                }))
                .then(ClientCommandManager.literal("mode")
                    .then(ClientCommandManager.argument("type", StringArgumentType.word()).executes(ctx -> {
                        String type = StringArgumentType.getString(ctx, "type").toLowerCase();
                        if (type.equals("golden") || type.equals("heart") || type.equals("sparkle") || type.equals("flame")) {
                            CONFIG.eatMode = type;
                            CONFIG.save();
                            ctx.getSource().sendFeedback(Component.literal("§6[EatEffects] §fРежим їжі: §b" + type));
                        } else {
                            ctx.getSource().sendFeedback(Component.literal("§cДоступні: golden, heart, sparkle, flame"));
                        }
                        return 1;
                    })))
                .then(ClientCommandManager.literal("sound").executes(ctx -> {
                    CONFIG.eatSound = !CONFIG.eatSound;
                    CONFIG.save();
                    ctx.getSource().sendFeedback(Component.literal("§6[EatEffects] §fЗвук їжі: " + (CONFIG.eatSound ? "§aУвімкнено" : "§cВимкнено")));
                    return 1;
                }))
            );
        });
    }

    private void spawnKillEffect(Minecraft mc, ClientLevel level, LivingEntity target) {
        double x = target.getX();
        double y = target.getY();
        double z = target.getZ();

        switch (CONFIG.killMode) {
            case "lightning" -> {
                LightningBolt bolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
                bolt.setPos(x, y, z);
                bolt.setVisualOnly(true);
                level.addEntity(bolt);
                if (CONFIG.killSound) {
                    mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.TRIDENT_THUNDER.value(), 1.2f, 0.7f));
                }
            }
            case "blood" -> {
                BlockParticleOption bloodParticle = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState());
                for (int i = 0; i < 45; i++) {
                    double dx = (level.random.nextDouble() - 0.5) * 0.8;
                    double dy = level.random.nextDouble() * 1.5;
                    double dz = (level.random.nextDouble() - 0.5) * 0.8;
                    level.addParticle(bloodParticle, x, y + 1.0, z, dx, dy, dz);
                }
                if (CONFIG.killSound) {
                    mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.STONE_BREAK, 0.8f, 1.0f));
                }
            }
            case "explosion" -> {
                for (int i = 0; i < 40; i++) {
                    double dx = (level.random.nextDouble() - 0.5) * 1.2;
                    double dy = level.random.nextDouble() * 1.2;
                    double dz = (level.random.nextDouble() - 0.5) * 1.2;
                    level.addParticle(ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.0, z, dx, dy, dz);
                    if (i % 4 == 0) {
                        level.addParticle(ParticleTypes.HEART, x, y + 1.2, z, dx * 0.5, dy * 0.5, dz * 0.5);
                    }
                }
                if (CONFIG.killSound) {
                    mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIREWORK_ROCKET_BLAST, 1.1f, 0.9f));
                }
            }
            case "soul" -> {
                for (int i = 0; i < 30; i++) {
                    double dx = (level.random.nextDouble() - 0.5) * 0.6;
                    double dy = 0.05 + level.random.nextDouble() * 0.15;
