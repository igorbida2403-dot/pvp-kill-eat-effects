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

public class PopEatDispatch {
    public static void fxPop(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        switch (mode) {
            case "crystal" -> PopFxA.crystal(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "shield" -> PopFxA.shield(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "thunder" -> PopFxA.thunder(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "ghost" -> PopFxA.ghost(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "supernova" -> PopFxA.supernova(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "aurora" -> PopFxA.aurora(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "blizzard" -> PopFxA.blizzard(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "inferno" -> PopFxA.inferno(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "starfall" -> PopFxA.starfall(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "lotus" -> PopFxA.lotus(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "runes" -> PopFxA.runes(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "rebirth" -> PopFxA.rebirth(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "soulfire" -> PopFxB.soulfire(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "dragon_wings" -> PopFxB.dragonWings(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "clockwork" -> PopFxB.clockwork(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "crossflare" -> PopFxB.crossflare(mc, lvl, x, y, z, NewEffects.POP_SOUND);
            case "phoenix" -> { for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 20.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 0.6, y, z + Math.sin(a) * 0.6, Math.cos(a) * 0.35, 0.35, Math.sin(a) * 0.35); NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.5, z, Math.cos(a) * 0.5, 0.4, Math.sin(a) * 0.5); } if (NewEffects.POP_SOUND) NewEffects.play(mc, SoundEvents.BEACON_POWER_SELECT, 1.4f, 0.9f); }
            case "angel" -> { for (int i = 0; i < 24; i++) { double a = (Math.PI * 2 * i) / 24.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.65, y + 1.35, z + Math.sin(a) * 0.65, 0, 0.04, 0); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.HEART, x + Math.cos(a) * 0.8, y + 0.4, z + Math.sin(a) * 0.8, 0, 0.08, 0); } if (NewEffects.POP_SOUND) NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.6f, 0.8f); }
            case "void" -> { for (int i = 0; i < 40; i++) { double dx = (Math.random() - 0.5) * 1.4, dy = (Math.random() - 0.5) * 1.4, dz = (Math.random() - 0.5) * 1.4; NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y + 0.5, z, dx, dy, dz); NewEffects.emit(lvl, x, y, z, ParticleTypes.LARGE_SMOKE, x, y + 0.5, z, dx * 0.3, 0.15, dz * 0.3); } if (NewEffects.POP_SOUND) NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 1.1f, 0.9f); }
            case "winter" -> { for (int i = 0; i < 36; i++) { double a = (Math.PI * 2 * i) / 36.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x, y + 0.5, z, Math.cos(a) * 0.55, 0.25, Math.sin(a) * 0.55); NewEffects.emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x, y + 0.5, z, Math.cos(a) * 0.4, 0.35, Math.sin(a) * 0.4); } if (NewEffects.POP_SOUND) NewEffects.play(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.4f, 0.9f); }
            case "shockwave" -> { for (int i = 0; i < 40; i++) { double a = (Math.PI * 2 * i) / 40.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 0.3, z, Math.cos(a) * 0.75, 0.08, Math.sin(a) * 0.75); NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x, y + 0.8, z, Math.cos(a) * 0.5, 0.45, Math.sin(a) * 0.5); } if (NewEffects.POP_SOUND) NewEffects.play(mc, SoundEvents.FIREWORK_ROCKET_BLAST, 1.2f, 0.9f); }
        }
    }

    public static void fxEat(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        switch (mode) {
            case "gold_rush" -> EatFxA.goldRush(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "music" -> EatFxA.music(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "rainbow" -> EatFxA.rainbow(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "candy" -> EatFxA.candy(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "aura" -> EatFxA.aura(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "sakura" -> EatFxA.sakura(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "fireflies" -> EatFxA.fireflies(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "ocean" -> EatFxA.ocean(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "wizard" -> EatFxA.wizard(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "confetti" -> EatFxA.confetti(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "diamond" -> EatFxA.diamond(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "storm" -> EatFxA.storm(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "snowfall" -> EatFxA.snowfall(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "powerup" -> EatFxA.powerup(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "lanterns" -> EatFxB.lanterns(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "bubblegum" -> EatFxB.bubblegum(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "comet" -> EatFxB.comet(mc, lvl, x, y, z, NewEffects.EAT_SOUND);
            case "golden" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0, dx = Math.cos(a) * 0.35, dz = Math.sin(a) * 0.35; NewEffects.emit(lvl, x, y, z, ParticleTypes.TOTEM_OF_UNDYING, x + dx, y, z + dz, dx * 0.4, 0.25, dz * 0.4); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.3f, 0.8f); }
            case "heart" -> { for (int i = 0; i < 12; i++) { double a = (Math.PI * 2 * i) / 12.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.HEART, x + Math.cos(a) * 0.7, y + 0.3, z + Math.sin(a) * 0.7, 0, 0.08, 0); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.4f, 1.0f); }
            case "sparkle" -> { for (int i = 0; i < 30; i++) NewEffects.emit(lvl, x, y, z, ParticleTypes.ENCHANT, x, y + 0.5, z, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2, (Math.random() - 0.5) * 1.2); if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.BELL_BLOCK, 1.5f, 0.0f + 1.0f); }
            case "flame" -> { for (int i = 0; i < 20; i++) { double a = (Math.PI * 2 * i) / 20.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.FLAME, x + Math.cos(a) * 0.5, y, z + Math.sin(a) * 0.5, 0, 0.12, 0); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.FIRECHARGE_USE, 1.0f, 1.2f); }
            case "dragon" -> { for (int i = 0; i < 28; i++) { double a = (Math.PI * 2 * i) / 28.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x + Math.cos(a) * 0.5, y + 0.3, z + Math.sin(a) * 0.5, Math.cos(a) * 0.3, 0.2, Math.sin(a) * 0.3); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 1.0f, 1.2f); }
            case "emerald" -> { for (int i = 0; i < 24; i++) { double a = (Math.PI * 2 * i) / 24.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.HAPPY_VILLAGER, x + Math.cos(a) * 0.6, y + 0.3, z + Math.sin(a) * 0.6, 0, 0.1, 0); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 1.3f); }
            case "frost" -> { for (int i = 0; i < 25; i++) { double a = (Math.PI * 2 * i) / 25.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.SNOWFLAKE, x + Math.cos(a) * 0.5, y + 0.5, z + Math.sin(a) * 0.5, Math.cos(a) * 0.1, 0.05, Math.sin(a) * 0.1); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.AMETHYST_CLUSTER_BREAK, 1.2f, 1.2f); }
            case "gift" -> { var gift = new ItemParticleOption(ParticleTypes.ITEM, Items.RED_DYE); for (int i = 0; i < 24; i++) { NewEffects.emit(lvl, x, y, z, gift, x, y + 0.5, z, (Math.random() - 0.5) * 0.6, 0.2 + Math.random() * 0.3, (Math.random() - 0.5) * 0.6); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.BELL_BLOCK, 1.2f, 1.3f); }
            case "cookie" -> { var crumb = new ItemParticleOption(ParticleTypes.ITEM, Items.COOKIE); for (int i = 0; i < 20; i++) { NewEffects.emit(lvl, x, y, z, crumb, x, y + 0.6, z, (Math.random() - 0.5) * 0.4, 0.1 + Math.random() * 0.2, (Math.random() - 0.5) * 0.4); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.4f); }
            case "galaxy" -> { for (int i = 0; i < 30; i++) { double a = (Math.PI * 2 * i) / 15.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x + Math.cos(a) * 0.6, y + (i * 0.03), z + Math.sin(a) * 0.6, 0, 0.03, 0); if (i % 3 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.PORTAL, x, y + 0.5, z, Math.cos(a) * 0.4, 0.2, Math.sin(a) * 0.4); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.BEACON_ACTIVATE, 1.0f, 1.5f); }
            case "neon" -> { for (int i = 0; i < 28; i++) { double a = (Math.PI * 2 * i) / 28.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.ELECTRIC_SPARK, x + Math.cos(a) * 0.6, y + 0.5, z + Math.sin(a) * 0.6, Math.cos(a) * 0.2, 0.1, Math.sin(a) * 0.2); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 1.6f); }
            case "nebula" -> { for (int i = 0; i < 32; i++) { double a = (Math.PI * 2 * i) / 16.0; NewEffects.emit(lvl, x, y, z, ParticleTypes.WITCH, x + Math.cos(a) * 0.5, y + (i * 0.025), z + Math.sin(a) * 0.5, 0, 0.04, 0); if (i % 2 == 0) NewEffects.emit(lvl, x, y, z, ParticleTypes.END_ROD, x, y + 0.5, z, Math.cos(a) * 0.3, 0.15, Math.sin(a) * 0.3); } if (NewEffects.EAT_SOUND) NewEffects.play(mc, SoundEvents.ENDER_EYE_DEATH, 0.9f, 1.4f); }
        }
    }
}
