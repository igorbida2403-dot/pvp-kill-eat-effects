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

public class KillDispatch {
    public static void fxKill(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        switch (mode) {
            case "meteor" -> KillFxA.meteor(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "nether" -> KillFxA.nether(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "cage" -> KillFxA.cage(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "tornado" -> KillFxA.tornado(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "angel_wings" -> KillFxA.angelWings(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "blackhole" -> KillFxA.blackhole(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "fireworks" -> KillFxA.fireworks(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "dna" -> KillFxA.dna(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "ascend" -> KillFxA.ascend(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "saturn" -> KillFxA.saturn(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "lovestruck" -> KillFxA.lovestruck(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "star" -> KillFxB.star(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "volcano" -> KillFxB.volcano(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "shatter" -> KillFxB.shatter(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "thunderstorm" -> KillFxB.thunderstorm(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "crown" -> KillFxB.crown(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "tsunami" -> KillFxB.tsunami(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "reaper" -> KillFxB.reaper(mc, lvl, x, y, z, KillEffectsMod.CONFIG.killSound);
            case "lightning" -> { LightningBolt b = new LightningBolt(EntityType.LIGHTNING_BOLT, lvl); b.setPos(x, y, z); b.setVisualOnly(true); lvl.addEntity(b); if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.LIGHTNING_BOLT_THUNDER, 1.2f, 0.5f); }
            case "blood" -> { var p = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) NewEffects.emit(lvl, x, y, z, p, x, y + 1, z, (Math.random() - 0.5) * 0.8, Math.random() * 1.5, (Math.random() - 0.5) * 0.8); if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.STONE_BREAK, 0.8f, 1.0f); }
            case "explosion" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 1.2, dy = Math.random() * 1.2, dz = (Math.random() - 0.5) * 1.2; NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1, z, dx, dy, dz); if (i % 4 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.HEART, x, y + 1.2, z, dx * 0.5, dy * 0.5, dz * 0.5); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.1f, 0.9f); }
            case "soul" -> { for (int i = 0; i < 30; i++) { double dx = (Math.random() - 0.5) * 0.6, dy = 0.05 + Math.random() * 0.15, dz = (Math.random() - 0.5) * 0.6; NewEffects.emit(lvl, x, y, z, ParticleTypes.SOUL, x, y + 0.5, z, dx, dy, dz); NewEffects.emit(lvl, x, y, z, ParticleTypes.SOUL_FIRE_FLAME, x, y + 0.5, z, dx * 1.2, dy * 1.5, dz * 1.2); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.SOUL_SAND_BREAK, 1.2f, 1.0f); }
            case "wither" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 0.9, dy = Math.random() * 1.8, dz = (Math.random() - 0.5) * 0.9; NewEffects.emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, dx * 0.4, dy * 0.2, dz * 0.4); NewEffects.emit(lvl, x, y, z, ParticleTypes.WITCH, x, y + 1.0, z, dx, dy * 0.5, dz); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.WITHER_SPAWN, 1.4f, 0.35f); }
            case "sword" -> { for (int i = -5; i <= 5; i++) { double off = i * 0.22; NewEffects.emit(lvl, x, y, z, ParticleTypes.CRIT, x + off, y + 1.0 + off, z + off, 0, 0.1, 0); NewEffects.emit(lvl, x, y, z, ParticleTypes.ENCHANTED_HIT, x - off, y + 1.0 + off, z + off, 0, 0.1, 0); } NewEffects.emit(lvl, x, y, z, ParticleTypes.SWEEP_ATTACK, x, y + 1.1, z, 0, 0, 0); if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.PLAYER_ATTACK_CRIT, 1.1f, 1.0f); }
            case "mace" -> { NewEffects.emit(lvl, x, y, z, ParticleTypes.GUST_EMITTER_LARGE, x, y + 0.3, z, 0, 0, 0); var dust = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBBLESTONE.defaultBlockState()); for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; NewEffects.emit(lvl, x, y, z, dust, x + Math.cos(a) * 0.5, y + 0.2, z + Math.sin(a) * 0.5, Math.cos(a) * 0.7, 0.35, Math.sin(a) * 0.7); NewEffects.emit(lvl, x, y, z, ParticleTypes.CRIT, x, y + 0.5, z, Math.cos(a) * 0.5, 0.6, Math.sin(a) * 0.5); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.MACE_SMASH_GROUND_HEAVY, 1.0f, 0.9f); }
            case "christmas" -> { var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 20.0, r = 0.7 - (i * 0.015); NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * r, y + (i * 0.06), z + Math.sin(a) * r, 0, 0.05, 0); if (i % 3 == 0) { NewEffects.emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + (Math.random() - 0.5) * 1.2, y + 1.2 + Math.random(), z + (Math.random() - 0.5) * 1.2, 0, 0.1, 0); NewEffects.emit(lvl, x, y, z, red, x, y + 1.5, z, (Math.random() - 0.5) * 0.5, 0.3, (Math.random() - 0.5) * 0.5); } } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.BELL_BLOCK, 1.4f, 1.0f); }
            case "santa" -> { var red = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()); var snow = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SNOW_BLOCK.defaultBlockState()); for (int i = 0; i < 45; i++) { double dx = (Math.random() - 0.5) * 0.9, dy = 0.4 + Math.random() * 1.2, dz = (Math.random() - 0.5) * 0.9; NewEffects.emit(lvl, x, y, z, i % 2 == 0 ? red : snow, x, y + 1.0, z, dx, dy, dz); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.2, z, dx * 1.2, dy, dz * 1.2); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.6f, 1.0f); }
            case "moon" -> { for (int i = -12; i <= 12; i++) { double a = i * 0.15; double px = x + Math.cos(a) * 0.85, py = y + 2.2 + Math.sin(a) * 0.85; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, px, py, z, 0, 0.03, 0); if (i % 2 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, px, py, z, (Math.random() - 0.5) * 0.1, -0.05, (Math.random() - 0.5) * 0.1); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.5f, 0.7f); }
            case "sun" -> { for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.FLAME, x, y + 1.5, z, Math.cos(a) * 0.45, Math.sin(a) * 0.45, Math.sin(a) * 0.45); NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 1.5, z, Math.cos(a) * 0.6, 0.25, Math.sin(a) * 0.6); if (i % 4 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.LAVA, x, y + 1.5, z, 0, 0.3, 0); } if (KillEffectsMod.CONFIG.killSound) NewEffects.play(mc, SoundEvents.FIRECHARGE_USE, 1.2f, 0.9f); }
            case "universe" -> { for (int i = 0; i < 50; i++) { double a = (Math.PI * 2 * i) / 25.0, vy = ((i % 10) - 4.5) * 0.12; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 1.3, z, Math.cos(a) * 0.65, vy, Math.sin(a) * 0.65); NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.8, y + 1.3 + vy, z + Math.sin(a) * 0.8, Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.WITCH, x, y + 1.4, z, (Math.random() - 0.5) * 1.1, Math.random() * 0.7, (Math.random() - 0.5) * 1.1); } if (KillEffectsMod.CONFIG.killSound) { NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.8f, 0.7f); NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 1.2f, 0.8f); } }
        }
    }
}
