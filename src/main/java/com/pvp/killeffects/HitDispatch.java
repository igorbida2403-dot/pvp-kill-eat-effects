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

public class HitDispatch {
    public static void fxHit(Minecraft mc, ClientLevel lvl, double x, double y, double z, String mode) {
        boolean s = KillEffectsMod.EXTRA.hitSound;
        switch (mode) {
            case "slash" -> HitFxA.slash(mc, lvl, x, y, z, s);
            case "sparks" -> HitFxA.sparks(mc, lvl, x, y, z, s);
            case "fireburst" -> HitFxA.fireburst(mc, lvl, x, y, z, s);
            case "frostbite" -> HitFxA.frostbite(mc, lvl, x, y, z, s);
            case "zap" -> HitFxA.zap(mc, lvl, x, y, z, s);
            case "ripple" -> HitFxA.ripple(mc, lvl, x, y, z, s);
            case "shadow" -> HitFxA.shadow(mc, lvl, x, y, z, s);
            case "stardust" -> HitFxA.stardust(mc, lvl, x, y, z, s);
            case "hearts" -> HitFxA.hearts(mc, lvl, x, y, z, s);
            case "coins" -> HitFxA.coins(mc, lvl, x, y, z, s);
            case "bloodsplat" -> HitFxA.bloodsplat(mc, lvl, x, y, z, s);
            case "venom" -> HitFxA.venom(mc, lvl, x, y, z, s);
            case "crescent" -> HitFxA.crescent(mc, lvl, x, y, z, s);
            case "shockring" -> HitFxA.shockring(mc, lvl, x, y, z, s);
            case "embers" -> HitFxA.embers(mc, lvl, x, y, z, s);
            case "confettihit" -> HitFxA.confettihit(mc, lvl, x, y, z, s);
            case "runehit" -> HitFxA.runehit(mc, lvl, x, y, z, s);
            case "blossom" -> HitFxA.blossom(mc, lvl, x, y, z, s);
            case "gust" -> HitFxB.gust(mc, lvl, x, y, z, s);
            case "crystalshard" -> HitFxB.crystalshard(mc, lvl, x, y, z, s);
        }
    }
}
