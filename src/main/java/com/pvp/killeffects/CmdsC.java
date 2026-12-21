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
import static com.pvp.killeffects.Runner.*;

public class CmdsC {
    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((d, reg) -> {
            d.register(ClientCommands.literal("pvpfx")
                .then(ClientCommands.literal("preset").then(ClientCommands.argument("n", StringArgumentType.word())
                    .suggests((c, b) -> { Presets.NAMES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { String n = StringArgumentType.getString(c, "n").toLowerCase(); c.getSource().sendFeedback(Component.literal(Presets.apply(n) ? "§a[PvPFX] preset: §f" + n : "§cUnknown preset. Available: §f" + String.join(", ", Presets.NAMES))); return 1; })))
                .then(ClientCommands.literal("presets").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[PvPFX] §f" + String.join(", ", Presets.NAMES))); return 1; }))
                .then(ClientCommands.literal("on").executes(c -> { Presets.setAll(true); c.getSource().sendFeedback(Component.literal("§a[PvPFX] all effects ON")); return 1; }))
                .then(ClientCommands.literal("off").executes(c -> { Presets.setAll(false); c.getSource().sendFeedback(Component.literal("§c[PvPFX] all effects OFF")); return 1; }))
                .then(ClientCommands.literal("duration").then(ClientCommands.argument("g", StringArgumentType.word())
                    .suggests((c, b) -> { b.suggest("kill"); b.suggest("eat"); b.suggest("pop"); b.suggest("hit"); b.suggest("block"); b.suggest("all"); return b.buildFuture(); })
                    .then(ClientCommands.argument("s", DoubleArgumentType.doubleArg(0.0, 5.0)).executes(c -> { String g = StringArgumentType.getString(c, "g").toLowerCase(); double s = DoubleArgumentType.getDouble(c, "s"); boolean all = g.equals("all"); if (all || g.equals("kill")) EXTRA.killDur = s; if (all || g.equals("eat")) EXTRA.eatDur = s; if (all || g.equals("pop")) EXTRA.popDur = s; if (all || g.equals("hit")) EXTRA.hitDur = s; if (all || g.equals("block")) EXTRA.blockDur = s; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[PvPFX] duration " + g + " = §f" + s + "s")); return 1; }))))
                .then(ClientCommands.literal("weapon")
                    .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.weaponEnabled = !EXTRA.weaponEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Weapon binding] §f" + EXTRA.weaponEnabled)); return 1; }))
                    .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§a[Weapon binding] §f" + EXTRA.weaponEnabled + " §7" + EXTRA.weaponModes)); return 1; }))
                    .then(ClientCommands.literal("clear").executes(c -> { EXTRA.weaponModes.clear(); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Weapon binding] cleared")); return 1; }))
                    .then(ClientCommands.literal("set").then(ClientCommands.argument("cat", StringArgumentType.word())
                        .suggests((c, b) -> { Watchers.CATEGORIES.forEach(b::suggest); return b.buildFuture(); })
                        .then(ClientCommands.argument("m", StringArgumentType.word())
                            .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                            .executes(c -> { String cat = StringArgumentType.getString(c, "cat").toLowerCase(); if (!Watchers.CATEGORIES.contains(cat)) { c.getSource().sendFeedback(Component.literal("§cUnknown weapon: " + String.join(", ", Watchers.CATEGORIES))); return 1; } EXTRA.weaponModes.put(cat, buildMode(StringArgumentType.getString(c, "m"), null, KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Weapon] " + cat + " = §f" + EXTRA.weaponModes.get(cat))); return 1; })
                            .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                                .suggests((c, b) -> suggestList(b, KILL_MODES))
                                .executes(c -> { String cat = StringArgumentType.getString(c, "cat").toLowerCase(); if (!Watchers.CATEGORIES.contains(cat)) { c.getSource().sendFeedback(Component.literal("§cUnknown weapon: " + String.join(", ", Watchers.CATEGORIES))); return 1; } EXTRA.weaponModes.put(cat, buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§a[Weapon] " + cat + " = §f" + EXTRA.weaponModes.get(cat))); return 1; })))))));
            d.register(ClientCommands.literal("blockeffect")
                .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.blockEnabled = !EXTRA.blockEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block] §f" + EXTRA.blockEnabled)); return 1; }))
                .then(ClientCommands.literal("sound").executes(c -> { EXTRA.blockSound = !EXTRA.blockSound; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block Sound] §f" + EXTRA.blockSound)); return 1; }))
                .then(ClientCommands.literal("own").executes(c -> { EXTRA.blockOwnOnly = !EXTRA.blockOwnOnly; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block own shield only] §f" + EXTRA.blockOwnOnly)); return 1; }))
                .then(ClientCommands.literal("random").executes(c -> { EXTRA.blockMode = "random"; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block Mode] §brandom")); return 1; }))
                .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { EXTRA.blockScale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block Scale] §f" + EXTRA.blockScale)); return 1; })))
                .then(ClientCommands.literal("volume").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 2.0)).executes(c -> { EXTRA.blockVolume = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block Volume] §f" + EXTRA.blockVolume)); return 1; })))
                .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", BLOCK_MODES))); return 1; }))
                .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { BLOCK_MODES.forEach(b::suggest); return b.buildFuture(); })
                    .executes(c -> { if (!previewBlock(StringArgumentType.getString(c, "m").toLowerCase())) c.getSource().sendFeedback(Component.literal("§cUnknown mode")); return 1; })))
                .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                    .suggests((c, b) -> { BLOCK_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                    .executes(c -> { EXTRA.blockMode = buildMode(StringArgumentType.getString(c, "m"), null, BLOCK_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block Mode] §f" + EXTRA.blockMode)); return 1; })
                    .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                        .suggests((c, b) -> suggestList(b, BLOCK_MODES))
                        .executes(c -> { EXTRA.blockMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), BLOCK_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§9[Block Mode] §f" + EXTRA.blockMode)); return 1; })))));
        });
    }
}
