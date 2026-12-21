package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Timeline {
    public static class Item {
        final ParticleOptions type;
        final double x, y, z, vx, vy, vz;
        SoundEvent snd;
        Minecraft mc;
        float a, b;
        int delay;
        ClientLevel lvl;

        Item(ParticleOptions type, double x, double y, double z, double vx, double vy, double vz) {
            this.type = type;
            this.x = x;
            this.y = y;
            this.z = z;
            this.vx = vx;
            this.vy = vy;
            this.vz = vz;
        }
    }

    public static List<Item> capture = null;
    private static int minTicks = 0;
    private static final LinkedList<Item> PENDING = new LinkedList<>();

    public static void begin() {
        capture = new ArrayList<>();
        minTicks = 0;
    }

    public static void need(int ticks) {
        if (capture != null && ticks > minTicks) minTicks = ticks;
    }

    public static void sound(Minecraft mc, SoundEvent s, float a, float b) {
        if (capture == null) {
            NewEffects.play(mc, s, a, b);
            return;
        }
        Item it = new Item(null, 0, 0, 0, 0, 0, 0);
        it.snd = s;
        it.mc = mc;
        it.a = a;
        it.b = b * NewEffects.VOLUME;
        capture.add(it);
    }

    public static void end(ClientLevel lvl, int ticks) {
        List<Item> items = capture;
        capture = null;
        if (items == null || items.isEmpty()) return;
        int total = Math.max(ticks, minTicks);
        int n = items.size();
        for (int i = 0; i < n; i++) {
            Item it = items.get(i);
            int d = total <= 1 ? 0 : (int) ((long) i * total / n);
            if (d <= 0) {
                spawn(lvl, it);
            } else {
                it.delay = d;
                it.lvl = lvl;
                PENDING.add(it);
            }
        }
    }

    private static void spawn(ClientLevel lvl, Item it) {
        if (it.snd != null) {
            if (it.b > 0f) it.mc.getSoundManager().play(SimpleSoundInstance.forUI(it.snd, it.a, it.b));
            return;
        }
        lvl.addAlwaysVisibleParticle(it.type, it.x, it.y, it.z, it.vx, it.vy, it.vz);
    }

    public static void tick(Minecraft mc) {
        if (PENDING.isEmpty()) return;
        Iterator<Item> iter = PENDING.iterator();
        while (iter.hasNext()) {
            Item it = iter.next();
            if (mc.level != it.lvl) {
                iter.remove();
                continue;
            }
            if (--it.delay <= 0) {
                spawn(it.lvl, it);
                iter.remove();
            }
        }
    }
}
