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
import static com.pvp.killeffects.Cfg.CONFIG;
import static com.pvp.killeffects.Cfg.EXTRA;
import static com.pvp.killeffects.Modes.*;

public class CmdsE {
    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((d, reg) -> {
            d.register(ClientCommands.literal("pvpfx")
                .then(ClientCommands.literal("nick")
                    .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.nickEnabled = !EXTRA.nickEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Nick binding] §f" + EXTRA.nickEnabled)); return 1; }))
                    .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[Nick binding] §f" + EXTRA.nickEnabled + " §7" + EXTRA.nickModes)); return 1; }))
                    .then(ClientCommands.literal("clear").executes(c -> { EXTRA.nickModes.clear(); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Nick binding] cleared")); return 1; }))
                    .then(ClientCommands.literal("remove").then(ClientCommands.argument("k", StringArgumentType.word())
                        .suggests((c, b) -> { EXTRA.nickModes.keySet().forEach(b::suggest); return b.buildFuture(); })
                        .executes(c -> { EXTRA.nickModes.remove(StringArgumentType.getString(c, "k").toLowerCase()); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Nick binding] removed")); return 1; })))
                    .then(ClientCommands.literal("set").then(ClientCommands.argument("k", StringArgumentType.word())
                        .suggests((c, b) -> { EXTRA.nickModes.keySet().forEach(b::suggest); return b.buildFuture(); })
                        .then(ClientCommands.argument("m", StringArgumentType.word())
                            .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                            .executes(c -> { String k = StringArgumentType.getString(c, "k").toLowerCase(); EXTRA.nickModes.put(k, buildMode(StringArgumentType.getString(c, "m"), null, KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Nick binding] " + k + " = §f" + EXTRA.nickModes.get(k))); return 1; })
                            .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                                .suggests((c, b) -> suggestList(b, KILL_MODES))
                                .executes(c -> { String k = StringArgumentType.getString(c, "k").toLowerCase(); EXTRA.nickModes.put(k, buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Nick binding] " + k + " = §f" + EXTRA.nickModes.get(k))); return 1; }))))))
                .then(ClientCommands.literal("mob")
                    .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.mobEnabled = !EXTRA.mobEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Mob binding] §f" + EXTRA.mobEnabled)); return 1; }))
                    .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[Mob binding] §f" + EXTRA.mobEnabled + " §7" + EXTRA.mobModes)); return 1; }))
                    .then(ClientCommands.literal("clear").executes(c -> { EXTRA.mobModes.clear(); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Mob binding] cleared")); return 1; }))
                    .then(ClientCommands.literal("remove").then(ClientCommands.argument("k", StringArgumentType.word())
                        .suggests((c, b) -> { EXTRA.mobModes.keySet().forEach(b::suggest); return b.buildFuture(); })
                        .executes(c -> { EXTRA.mobModes.remove(StringArgumentType.getString(c, "k").toLowerCase()); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Mob binding] removed")); return 1; })))
                    .then(ClientCommands.literal("set").then(ClientCommands.argument("k", StringArgumentType.word())
                        .suggests((c, b) -> { Resolve.MOB_CATS.forEach(b::suggest); return b.buildFuture(); })
                        .then(ClientCommands.argument("m", StringArgumentType.word())
                            .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                            .executes(c -> { String k = StringArgumentType.getString(c, "k").toLowerCase(); if (!Resolve.MOB_CATS.contains(k)) { c.getSource().sendFeedback(Component.literal("§cUnknown key. Available: §f" + String.join(", ", Resolve.MOB_CATS))); return 1; } EXTRA.mobModes.put(k, buildMode(StringArgumentType.getString(c, "m"), null, KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Mob binding] " + k + " = §f" + EXTRA.mobModes.get(k))); return 1; })
                            .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                                .suggests((c, b) -> suggestList(b, KILL_MODES))
                                .executes(c -> { String k = StringArgumentType.getString(c, "k").toLowerCase(); if (!Resolve.MOB_CATS.contains(k)) { c.getSource().sendFeedback(Component.literal("§cUnknown key. Available: §f" + String.join(", ", Resolve.MOB_CATS))); return 1; } EXTRA.mobModes.put(k, buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Mob binding] " + k + " = §f" + EXTRA.mobModes.get(k))); return 1; }))))))
                .then(ClientCommands.literal("food")
                    .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.foodEnabled = !EXTRA.foodEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Food binding] §f" + EXTRA.foodEnabled)); return 1; }))
                    .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[Food binding] §f" + EXTRA.foodEnabled + " §7" + EXTRA.foodModes)); return 1; }))
                    .then(ClientCommands.literal("clear").executes(c -> { EXTRA.foodModes.clear(); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Food binding] cleared")); return 1; }))
                    .then(ClientCommands.literal("remove").then(ClientCommands.argument("k", StringArgumentType.word())
                        .suggests((c, b) -> { EXTRA.foodModes.keySet().forEach(b::suggest); return b.buildFuture(); })
                        .executes(c -> { EXTRA.foodModes.remove(StringArgumentType.getString(c, "k").toLowerCase()); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Food binding] removed")); return 1; })))
                    .then(ClientCommands.literal("set").then(ClientCommands.argument("k", StringArgumentType.word())
                        .suggests((c, b) -> { Resolve.FOODS.forEach(b::suggest); return b.buildFuture(); })
                        .then(ClientCommands.argument("m", StringArgumentType.word())
                            .suggests((c, b) -> { EAT_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                            .executes(c -> { String k = StringArgumentType.getString(c, "k").toLowerCase(); if (!Resolve.FOODS.contains(k)) { c.getSource().sendFeedback(Component.literal("§cUnknown key. Available: §f" + String.join(", ", Resolve.FOODS))); return 1; } EXTRA.foodModes.put(k, buildMode(StringArgumentType.getString(c, "m"), null, EAT_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Food binding] " + k + " = §f" + EXTRA.foodModes.get(k))); return 1; })
                            .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                                .suggests((c, b) -> suggestList(b, EAT_MODES))
                                .executes(c -> { String k = StringArgumentType.getString(c, "k").toLowerCase(); if (!Resolve.FOODS.contains(k)) { c.getSource().sendFeedback(Component.literal("§cUnknown key. Available: §f" + String.join(", ", Resolve.FOODS))); return 1; } EXTRA.foodModes.put(k, buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), EAT_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Food binding] " + k + " = §f" + EXTRA.foodModes.get(k))); return 1; })))))));
        });
    }
}
