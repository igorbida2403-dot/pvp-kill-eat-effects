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

public class CmdsD {
    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((d, reg) -> {
            d.register(ClientCommands.literal("pvpfx")
                .then(ClientCommands.literal("event").then(ClientCommands.argument("e", StringArgumentType.word())
                    .suggests((c, b) -> { Events.NAMES.forEach(b::suggest); return b.buildFuture(); })
                    .then(ClientCommands.literal("toggle").executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.enabled = !ec.enabled; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event] §f" + ec.enabled)); return 1; }))
                    .then(ClientCommands.literal("sound").executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.sound = !ec.sound; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Sound] §f" + ec.sound)); return 1; }))
                    .then(ClientCommands.literal("random").executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.mode = "random"; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Mode] §brandom")); return 1; }))
                    .then(ClientCommands.literal("scale").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.3, 3.0)).executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.scale = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Scale] §f" + ec.scale)); return 1; })))
                    .then(ClientCommands.literal("volume").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 2.0)).executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.volume = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Volume] §f" + ec.volume)); return 1; })))
                    .then(ClientCommands.literal("duration").then(ClientCommands.argument("v", DoubleArgumentType.doubleArg(0.0, 5.0)).executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.dur = DoubleArgumentType.getDouble(c, "v"); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Duration] §f" + ec.dur)); return 1; })))
                    .then(ClientCommands.literal("list").executes(c -> { String en = StringArgumentType.getString(c, "e"); if (!Events.NAMES.contains(en)) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } c.getSource().sendFeedback(Component.literal("§7" + String.join(", ", Events.list(en)))); return 1; }))
                    .then(ClientCommands.literal("preview").then(ClientCommands.argument("m", StringArgumentType.word())
                        .suggests((c, b) -> { String en = StringArgumentType.getString(c, "e"); if (Events.NAMES.contains(en)) Events.list(en).forEach(b::suggest); return b.buildFuture(); })
                        .executes(c -> { if (!Events.preview(StringArgumentType.getString(c, "e"), StringArgumentType.getString(c, "m").toLowerCase())) c.getSource().sendFeedback(Component.literal("§cUnknown event or mode")); return 1; })))
                    .then(ClientCommands.literal("mode").then(ClientCommands.argument("m", StringArgumentType.word())
                        .suggests((c, b) -> { String en = StringArgumentType.getString(c, "e"); if (Events.NAMES.contains(en)) Events.list(en).forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                        .executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.mode = buildMode(StringArgumentType.getString(c, "m"), null, Events.list(StringArgumentType.getString(c, "e"))); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Mode] §f" + ec.mode)); return 1; })
                        .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                            .suggests((c, b) -> { String en = StringArgumentType.getString(c, "e"); return suggestList(b, Events.NAMES.contains(en) ? Events.list(en) : List.of()); })
                            .executes(c -> { ExtraSettings.EventCfg ec = Events.cfg(StringArgumentType.getString(c, "e")); if (ec == null) { c.getSource().sendFeedback(Component.literal(Events.UNKNOWN)); return 1; } ec.mode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), Events.list(StringArgumentType.getString(c, "e"))); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§d[Event Mode] §f" + ec.mode)); return 1; }))))))
                .then(ClientCommands.literal("totem")
                    .then(ClientCommands.literal("reset").executes(c -> { EXTRA.ownPopMode = ""; EXTRA.enemyPopMode = ""; EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Totem] own/enemy reset")); return 1; }))
                    .then(ClientCommands.literal("info").executes(c -> { c.getSource().sendFeedback(Component.literal("§e[Totem] own: §f" + (EXTRA.ownPopMode.isEmpty() ? "default" : EXTRA.ownPopMode) + " §eenemy: §f" + (EXTRA.enemyPopMode.isEmpty() ? "default" : EXTRA.enemyPopMode))); return 1; }))
                    .then(ClientCommands.literal("own").then(ClientCommands.argument("m", StringArgumentType.word())
                        .suggests((c, b) -> { POP_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                        .executes(c -> { EXTRA.ownPopMode = buildMode(StringArgumentType.getString(c, "m"), null, POP_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Totem own] §f" + EXTRA.ownPopMode)); return 1; })
                        .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                            .suggests((c, b) -> suggestList(b, POP_MODES))
                            .executes(c -> { EXTRA.ownPopMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), POP_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Totem own] §f" + EXTRA.ownPopMode)); return 1; }))))
                    .then(ClientCommands.literal("enemy").then(ClientCommands.argument("m", StringArgumentType.word())
                        .suggests((c, b) -> { POP_MODES.forEach(b::suggest); b.suggest("combo"); return b.buildFuture(); })
                        .executes(c -> { EXTRA.enemyPopMode = buildMode(StringArgumentType.getString(c, "m"), null, POP_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Totem enemy] §f" + EXTRA.enemyPopMode)); return 1; })
                        .then(ClientCommands.argument("list", StringArgumentType.greedyString())
                            .suggests((c, b) -> suggestList(b, POP_MODES))
                            .executes(c -> { EXTRA.enemyPopMode = buildMode(StringArgumentType.getString(c, "m"), StringArgumentType.getString(c, "list"), POP_MODES); EXTRA.save(); c.getSource().sendFeedback(Component.literal("§e[Totem enemy] §f" + EXTRA.enemyPopMode)); return 1; }))))));
        });
    }
}
