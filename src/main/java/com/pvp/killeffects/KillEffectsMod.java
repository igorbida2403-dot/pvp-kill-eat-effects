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

public class KillEffectsMod implements ClientModInitializer {
    public static KillEffectsConfig CONFIG;
    public static ExtraSettings EXTRA = new ExtraSettings();
    private static final Map<Integer, Long> TARGETS = new HashMap<>();
    private static final Map<Integer, Integer> TOTEMS = new HashMap<>();
    private boolean wasEating = false;
    private int lastCount = 0;
    private InteractionHand eatHand = InteractionHand.MAIN_HAND;
    private int eatTicks = 0;

    @Override
    public void onInitializeClient() {
        CONFIG = KillEffectsConfig.load();
        EXTRA = ExtraSettings.load();
        Cfg.CONFIG = CONFIG;
        Cfg.EXTRA = EXTRA;

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClientSide() && CONFIG.killEnabled && entity instanceof LivingEntity && (!CONFIG.playersOnly || entity instanceof Player)) {
                TARGETS.put(entity.getId(), System.currentTimeMillis());
                if (Cfg.WEAPONS.size() > 200) Cfg.WEAPONS.clear();
                Cfg.WEAPONS.put(entity.getId(), Watchers.category(player.getMainHandItem()));
            }
            if (world.isClientSide() && EXTRA.hitEnabled && entity instanceof LivingEntity hitTarget && (!CONFIG.playersOnly || entity instanceof Player)) {
                Minecraft hm = Minecraft.getInstance();
                if (hm.level != null) Runner.onHit(hm, hm.level, hitTarget);
            }
            return InteractionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.level == null || mc.player == null) return;
            Watchers.blockTick(mc);
            Timeline.tick(mc);
            EventWatch.tick(mc);
            if (CONFIG.killEnabled) {
                long now = System.currentTimeMillis();
                Iterator<Map.Entry<Integer, Long>> it = TARGETS.entrySet().iterator();
                while (it.hasNext()) {
                    var e = it.next();
                    if (now - e.getValue() > 5000) { it.remove(); continue; }
                    Entity ent = mc.level.getEntity(e.getKey());
                    if (ent instanceof LivingEntity living && (living.isDeadOrDying() || living.getHealth() <= 0)) {
                        Runner.onKill(mc, mc.level, living);
                        it.remove();
                    }
                }
            }
            if (CONFIG.popEnabled) {
                for (Player pl : mc.level.players()) {
                    int cur = (pl.getMainHandItem().is(Items.TOTEM_OF_UNDYING) ? pl.getMainHandItem().getCount() : 0)
                            + (pl.getOffhandItem().is(Items.TOTEM_OF_UNDYING) ? pl.getOffhandItem().getCount() : 0);
                    Integer prev = TOTEMS.put(pl.getId(), cur);
                    if (prev != null && cur < prev && ((pl == mc.player && pl.hasEffect(MobEffects.ABSORPTION)) || (pl != mc.player && pl.hurtTime > 0))) {
                        Runner.onPop(mc, mc.level, pl);
                    }
                }
            }
            LocalPlayer p = mc.player;
            if (CONFIG.eatEnabled) {
                ItemStack active = p.getUseItem();
                if (p.isUsingItem() && active.has(DataComponents.FOOD)) {
                    if (!wasEating) {
                        wasEating = true;
                        Cfg.FOOD = Resolve.foodKey(active);
                        eatHand = p.getUsedItemHand();
                        lastCount = p.getItemInHand(eatHand).getCount();
                        eatTicks = 0;
                    }
                    eatTicks++;
                } else if (wasEating) {
                    int nowCount = p.getItemInHand(eatHand).getCount();
                    if (nowCount < lastCount || eatTicks >= 28) Runner.onEat(mc, mc.level, p);
                    wasEating = false;
                    eatTicks = 0;
                }
            }
        });

        CmdsA.init();
        CmdsB.init();
        CmdsC.init();
        CmdsD.init();
        CmdsE.init();
        CmdsF.init();
    }

}
