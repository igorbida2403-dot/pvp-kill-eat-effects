package com.pvp.killeffects;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;

public class Canvas {
    private final ClientLevel lvl;
    private final double ox, oy, oz;
    public double cx, cy, cz;
    public double minY = -1.0e9;
    public double w0 = 0;
    private final double rx, rz, nx, nz;

    public Canvas(ClientLevel lvl, double ox, double oy, double oz, double cx, double cy, double cz, double faceYaw) {
        this.lvl = lvl;
        this.ox = ox;
        this.oy = oy;
        this.oz = oz;
        this.cx = cx;
        this.cy = cy;
        this.cz = cz;
        this.nx = Math.cos(faceYaw);
        this.nz = Math.sin(faceYaw);
        this.rx = nz;
        this.rz = -nx;
    }

    public static double faceYaw(double x, double z) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return Math.PI / 2;
        double dx = mc.player.getX() - x, dz = mc.player.getZ() - z;
        if (dx * dx + dz * dz < 0.25) {
            double yaw = Math.toRadians(mc.player.getYRot());
            return Math.atan2(-Math.cos(yaw), Math.sin(yaw));
        }
        return Math.atan2(dz, dx);
    }

    public static Canvas at(ClientLevel lvl, double ox, double oy, double oz, double cx, double cy, double cz) {
        return new Canvas(lvl, ox, oy, oz, cx, cy, cz, faceYaw(cx, cz));
    }

    public static Canvas toward(ClientLevel lvl, double ox, double oy, double oz, double cx, double cy, double cz, double tx, double tz) {
        return new Canvas(lvl, ox, oy, oz, cx, cy, cz, Math.atan2(tz - cz, tx - cx));
    }

    public void p(ParticleOptions t, double u, double v, double w) {
        pv(t, u, v, w, 0, 0, 0);
    }

    public void pv(ParticleOptions t, double u, double v, double w, double vu, double vv, double vw) {
        if (cy + v < minY) return;
        double ww = w + w0;
        NewEffects.emit(lvl, ox, oy, oz, t, cx + rx * u + nx * ww, cy + v, cz + rz * u + nz * ww, rx * vu + nx * vw, vv, rz * vu + nz * vw);
    }

    public void line(ParticleOptions t, double u1, double v1, double u2, double v2, int n, double w) {
        for (int i = 0; i <= n; i++) {
            double f = i / (double) n;
            p(t, u1 + (u2 - u1) * f, v1 + (v2 - v1) * f, w);
        }
    }

    public void circle(ParticleOptions t, double u, double v, double r, int n, double w) {
        for (int i = 0; i < n; i++) {
            double a = Math.PI * 2 * i / n;
            p(t, u + Math.cos(a) * r, v + Math.sin(a) * r, w);
        }
    }

    public void disc(ParticleOptions t, double u, double v, double r, int n, double w) {
        for (int i = 0; i < n; i++) {
            double a = Math.random() * Math.PI * 2, d = Math.sqrt(Math.random()) * r;
            p(t, u + Math.cos(a) * d, v + Math.sin(a) * d, w);
        }
    }
}
