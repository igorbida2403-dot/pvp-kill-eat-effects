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
import com.mojang.brigadier.arguments.IntegerArgumentType;
import static com.pvp.killeffects.Cfg.CONFIG;
import static com.pvp.killeffects.Cfg.EXTRA;
import static com.pvp.killeffects.Modes.*;

public class CmdsF {
    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((d, reg) -> {
            d.register(ClientCommands.literal("pvpfx")
                .then(ClientCommands.literal("streak")
                    .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.streakEnabled = !EXTRA.streakEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Streak] §f" + EXTRA.streakEnabled)); return 1; }))
                    .then(ClientCommands.literal("text").executes(c -> { EXTRA.streakText = !EXTRA.streakText; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Streak text] §f" + EXTRA.streakText)); return 1; }))
                    .then(ClientCommands.literal("gap").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(2.0, 60.0)).executes(c -> { EXTRA.streakGapSec = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Streak gap sec] §f" + EXTRA.streakGapSec)); return 1; })))
                    .then(ClientCommands.literal("reset").executes(c -> { Streak.count = 0; c.getSource().sendFeedback(Component.literal("§6[Streak] reset")); return 1; }))
                    .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§6[Streak] §f" + EXTRA.streakModes)); return 1; }))
                    .then(ClientCommands.literal("remove").then(ClientCommands.argument("lv", IntegerArgumentType.integer(2, 100)).executes(c -> { EXTRA.streakModes.remove(String.valueOf(IntegerArgumentType.getInteger(c, "lv"))); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Streak] removed")); return 1; })))
                    .then(ClientCommands.literal("test").then(ClientCommands.argument("n", IntegerArgumentType.integer(1, 50)).executes(c -> { Streak.test(IntegerArgumentType.getInteger(c, "n")); return 1; })))
                    .then(ClientCommands.literal("set").then(ClientCommands.argument("lv", IntegerArgumentType.integer(2, 100))
                        .then(ClientCommands.argument("m", StringArgumentType.word())
                            .suggests((c, b) -> { KILL_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                            .executes(c -> { String lv = String.valueOf(IntegerArgumentType.getInteger(c, "lv")); EXTRA.streakModes.put(lv, buildMode(StringArgumentType.getString(c, "m"), null, KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Streak] level " + IntegerArgumentType.getInteger(c, "lv") + " = §f" + EXTRA.streakModes.get(String.valueOf(IntegerArgumentType.getInteger(c, "lv"))))); return 1; })
                            .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                                .suggests((c, b) -> suggestList(b, KILL_MODES))
                                .executes(c -> { String lv = String.valueOf(IntegerArgumentType.getInteger(c, "lv")); EXTRA.streakModes.put(lv, buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), KILL_MODES)); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§6[Streak] level " + IntegerArgumentType.getInteger(c, "lv") + " = §f" + EXTRA.streakModes.get(String.valueOf(IntegerArgumentType.getInteger(c, "lv"))))); return 1; }))))))
                .then(ClientCommands.literal("aura")
                    .then(ClientCommands.literal("toggle").executes(c -> { EXTRA.auraEnabled = !EXTRA.auraEnabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura] §f" + EXTRA.auraEnabled)); return 1; }))
                    .then(ClientCommands.literal("others").executes(c -> { EXTRA.auraOthers = !EXTRA.auraOthers; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura others] §f" + EXTRA.auraOthers)); return 1; }))
                    .then(ClientCommands.literal("own").executes(c -> { EXTRA.auraOwn = !EXTRA.auraOwn; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura own] §f" + EXTRA.auraOwn)); return 1; }))
                    .then(ClientCommands.literal("random").executes(c -> { EXTRA.auraMode = "random"; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura Mode] §brandom")); return 1; }))
                    .then(ClientCommands.literal("when").then(ClientCommands.argument("w", StringArgumentType.word())
                        .suggests((c, b) -> { AuraWatch.CONDITIONS.forEach(b::suggest); return b.buildFuture(); })
                        .executes(c -> { String w = StringArgumentType.getString(c, "w").toLowerCase(); if (!AuraWatch.CONDITIONS.contains(w)) { c.getSource().sendFeedback(Component.literal("§cUnknown. Available: §f" + String.join(", ", AuraWatch.CONDITIONS))); return 1; } EXTRA.auraWhen = w; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura When] §f" + w)); return 1; })))
                    .then(ClientCommands.literal("hp").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(1.0, 20.0)).executes(c -> { EXTRA.auraHp = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura HP] §f" + EXTRA.auraHp)); return 1; })))
                    .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { EXTRA.auraScale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura Scale] §f" + EXTRA.auraScale)); return 1; })))
                    .then(ClientCommands.literal("interval").then(ClientCommands.argument("v", IntegerArgumentType.integer(1, 20)).executes(c -> { EXTRA.auraInterval = IntegerArgumentType.getInteger(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura Interval] §f" + EXTRA.auraInterval)); return 1; })))
                    .then(ClientCommands.literal("list").executes(c -> { c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", AURA_MODES))); return 1; }))
                    .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                        .suggests((c, b) -> { AURA_MODES.forEach(b::suggest); return b.buildFuture(); })
                        .executes(c -> { String m = StringArgumentType.getString(c, "m").toLowerCase(); if (!AURA_MODES.contains(m)) { c.getSource().sendFeedback(Component.literal("§cUnknown mode")); return 1; } AuraWatch.preview(m, 4); return 1; })))
                    .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                        .suggests((c, b) -> { AURA_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                        .executes(c -> { EXTRA.auraMode = buildMode(StringArgumentType.getString(c, "m"), null, AURA_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura Mode] §f" + EXTRA.auraMode)); return 1; })
                        .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                            .suggests((c, b) -> suggestList(b, AURA_MODES))
                            .executes(c -> { EXTRA.auraMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), AURA_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§b[Aura Mode] §f" + EXTRA.auraMode)); return 1; }))))));
        });
    }
}
