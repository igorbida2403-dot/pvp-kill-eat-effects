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
import static com.pvp.killeffects.Cfg.CONFIG;
import static com.pvp.killeffects.Cfg.EXTRA;
import static com.pvp.killeffects.Modes.*;
import static com.pvp.killeffects.Runner.*;

public class CmdsA {
    public static void init() {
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
        });
    }
}
