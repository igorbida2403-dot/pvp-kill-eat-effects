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

public class Runner {
    public static void applyKill() { NewEffects.SCALE = EXTRA.killScale; NewEffects.VOLUME = (float) EXTRA.killVolume; NewEffects.KILL_SOUND = CONFIG.killSound; NewEffects.DURATION = (int) Math.round(EXTRA.killDur * 20); }

    public static void applyEat() { NewEffects.SCALE = EXTRA.eatScale; NewEffects.VOLUME = (float) EXTRA.eatVolume; NewEffects.EAT_SOUND = CONFIG.eatSound; NewEffects.DURATION = (int) Math.round(EXTRA.eatDur * 20); }

    public static void applyPop() { NewEffects.SCALE = EXTRA.popScale; NewEffects.VOLUME = (float) EXTRA.popVolume; NewEffects.POP_SOUND = CONFIG.popSound; NewEffects.DURATION = (int) Math.round(EXTRA.popDur * 20); }

    public static void applyHit() { NewEffects.SCALE = EXTRA.hitScale; NewEffects.VOLUME = (float) EXTRA.hitVolume; NewEffects.HIT_SOUND = EXTRA.hitSound; NewEffects.DURATION = (int) Math.round(EXTRA.hitDur * 20); }

    public static void onKill(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        applyKill();
        String cfg = CONFIG.killMode;
        String cat = Cfg.WEAPONS.remove(t.getId());
        if (EXTRA.weaponEnabled && cat != null) {
            String w = EXTRA.weaponModes.get(cat);
            if (w != null) cfg = w;
        }
        for (String m : modes(cfg, KILL_MODES)) MoreDispatch.kill(mc, lvl, t.getX(), t.getY(), t.getZ(), m);
    }

    public static void onPop(Minecraft mc, ClientLevel lvl, Player p) {
        applyPop();
        for (String m : modes(CONFIG.popMode, POP_MODES)) MoreDispatch.pop(mc, lvl, p.getX(), p.getY() + 1.0, p.getZ(), m);
    }

    public static void onEat(Minecraft mc, ClientLevel lvl, LocalPlayer p) {
        applyEat();
        for (String m : modes(CONFIG.eatMode, EAT_MODES)) MoreDispatch.eat(mc, lvl, p.getX(), p.getY() + 1.0, p.getZ(), m);
    }

    public static boolean previewKill(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", KILL_MODES);
        if (!KILL_MODES.contains(mode)) return false;
        applyKill();
        double yaw = Math.toRadians(mc.player.getYRot());
        MoreDispatch.kill(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 3, mc.player.getY(), mc.player.getZ() + Math.cos(yaw) * 3, mode);
        return true;
    }

    public static boolean previewPop(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", POP_MODES);
        if (!POP_MODES.contains(mode)) return false;
        applyPop();
        MoreDispatch.pop(mc, mc.level, mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ(), mode);
        return true;
    }

    public static boolean previewEat(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", EAT_MODES);
        if (!EAT_MODES.contains(mode)) return false;
        applyEat();
        MoreDispatch.eat(mc, mc.level, mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ(), mode);
        return true;
    }

    public static boolean previewHit(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", HIT_MODES);
        if (!HIT_MODES.contains(mode)) return false;
        applyHit();
        double yaw = Math.toRadians(mc.player.getYRot());
        MoreDispatch.hit(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 2.5, mc.player.getY() + 1.0, mc.player.getZ() + Math.cos(yaw) * 2.5, mode);
        return true;
    }

    public static void onHit(Minecraft mc, ClientLevel lvl, LivingEntity t) {
        applyHit();
        for (String m : modes(EXTRA.hitMode, HIT_MODES)) MoreDispatch.hit(mc, lvl, t.getX(), t.getY() + t.getBbHeight() * 0.6, t.getZ(), m);
    }

    public static void applyBlock() { NewEffects.SCALE = EXTRA.blockScale; NewEffects.VOLUME = (float) EXTRA.blockVolume; NewEffects.BLOCK_SOUND = EXTRA.blockSound; NewEffects.DURATION = (int) Math.round(EXTRA.blockDur * 20); }

    public static void onBlock(Minecraft mc, ClientLevel lvl, Player pl) {
        if (EXTRA.blockOwnOnly && pl != mc.player) return;
        applyBlock();
        double yaw = Math.toRadians(pl.getYRot());
        NewEffects.YAW = yaw;
        double bx = pl.getX() - Math.sin(yaw) * 0.8, by = pl.getY() + 1.1, bz = pl.getZ() + Math.cos(yaw) * 0.8;
        for (String m : modes(EXTRA.blockMode, BLOCK_MODES)) BlockFx.fxBlock(mc, lvl, bx, by, bz, m);
    }

    public static boolean previewBlock(String mode) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return true;
        if (mode.equals("random")) mode = pick("random", BLOCK_MODES);
        if (!BLOCK_MODES.contains(mode)) return false;
        applyBlock();
        double yaw = Math.toRadians(mc.player.getYRot());
        NewEffects.YAW = yaw;
        BlockFx.fxBlock(mc, mc.level, mc.player.getX() - Math.sin(yaw) * 1.5, mc.player.getY() + 1.1, mc.player.getZ() + Math.cos(yaw) * 1.5, mode);
        return true;
    }
}
