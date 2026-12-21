package com.pvp.killeffects;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class Shapes {
    public static ItemParticleOption it(Item i) {
        return new ItemParticleOption(ParticleTypes.ITEM, i);
    }

    public static BlockParticleOption blk(Block b) {
        return new BlockParticleOption(ParticleTypes.BLOCK, b.defaultBlockState());
    }

    public static void figure(Canvas c, double u, double v, double s, double arms, double swing, ParticleOptions p) {
        c.circle(p, u, v + 1.7 * s, 0.13 * s, 8, 0);
        c.line(p, u, v + 1.55 * s, u, v + 0.85 * s, 7, 0);
        for (int side = -1; side <= 1; side += 2) {
            c.line(p, u + side * 0.18 * s, v + 1.45 * s, u + side * (0.28 + 0.02 * arms) * s, v + (0.85 + 1.15 * arms) * s, 5, 0);
            c.line(p, u, v + 0.85 * s, u + side * (0.15 + swing * 0.1) * s, v, 7, 0);
        }
    }

    private static void seg(Canvas c, ParticleOptions p, double u0, double v0, double ca, double sa, double a1, double b1, double a2, double b2, int n) {
        c.line(p, u0 + a1 * ca - b1 * sa, v0 + a1 * sa + b1 * ca, u0 + a2 * ca - b2 * sa, v0 + a2 * sa + b2 * ca, n, 0);
    }

    public static void hand(Canvas c, double u0, double v0, double s, double ang, double open, double curl, ParticleOptions p, ParticleOptions claw) {
        double ca = Math.cos(ang), sa = Math.sin(ang);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                double lu = (-0.25 + i * 0.1667) * s, lv = (-0.25 + j * 0.1667) * s;
                c.p(p, u0 + lu * ca - lv * sa, v0 + lu * sa + lv * ca, 0);
            }
        }
        double[] len = {0.5, 0.62, 0.56, 0.44};
        for (int k = 0; k < 4; k++) {
            double lu = (-0.19 + k * 0.127) * s, lv = 0.25 * s;
            double dir = (k - 1.5) * 0.22 * open, bend = curl * 0.95 * ((k - 1.5) >= 0 ? -1 : 1), segLen = len[k] * s / 3.0, a = dir;
            for (int j = 0; j < 3; j++) {
                a = dir + bend * j;
                double nu = lu + Math.sin(a) * segLen, nv = lv + Math.cos(a) * segLen;
                seg(c, p, u0, v0, ca, sa, lu, lv, nu, nv, 3);
                lu = nu;
                lv = nv;
            }
            seg(c, claw, u0, v0, ca, sa, lu, lv, lu + Math.sin(a) * 0.14 * s, lv + Math.cos(a) * 0.14 * s, 2);
        }
        double tu = -0.25 * s, tv = -0.05 * s, tb = 1.0 - curl * 0.7;
        seg(c, p, u0, v0, ca, sa, tu, tv, tu - 0.3 * s * tb, tv + 0.25 * s, 3);
        seg(c, claw, u0, v0, ca, sa, tu - 0.3 * s * tb, tv + 0.25 * s, tu - 0.38 * s * tb, tv + 0.34 * s, 1);
    }

    public static void fist(Canvas c, double u0, double v0, double s, double armAng, ParticleOptions p, ParticleOptions claw) {
        double ax = Math.sin(armAng), ay = Math.cos(armAng);
        double qx = Math.cos(armAng), qy = -Math.sin(armAng);
        c.disc(p, u0, v0, 0.34 * s, 14, 0);
        for (int i = 0; i < 4; i++) {
            double k = (i - 1.5) * 0.18 * s;
            c.circle(claw, u0 - ax * 0.3 * s + qx * k, v0 - ay * 0.3 * s + qy * k, 0.09 * s, 6, 0);
        }
        for (int side = -1; side <= 1; side += 2) {
            c.line(p, u0 + ax * 0.3 * s + qx * side * 0.2 * s, v0 + ay * 0.3 * s + qy * side * 0.2 * s, u0 + ax * 1.2 * s + qx * side * 0.22 * s, v0 + ay * 1.2 * s + qy * side * 0.22 * s, 5, 0);
        }
    }

    public static void skull(Canvas c, double u0, double v0, double s, double jaw, ParticleOptions p, ParticleOptions eye) {
        c.circle(p, u0, v0 + 0.12 * s, 0.52 * s, 24, 0);
        c.disc(eye, u0 - 0.22 * s, v0 + 0.15 * s, 0.13 * s, 8, 0.02);
        c.disc(eye, u0 + 0.22 * s, v0 + 0.15 * s, 0.13 * s, 8, 0.02);
        c.line(p, u0, v0 - 0.02 * s, u0 - 0.05 * s, v0 - 0.12 * s, 2, 0);
        c.line(p, u0, v0 - 0.02 * s, u0 + 0.05 * s, v0 - 0.12 * s, 2, 0);
        double jv = v0 - 0.3 * s, drop = (0.12 + 0.5 * jaw) * s;
        for (int i = -4; i <= 4; i++) {
            c.line(p, u0 + i * 0.065 * s, jv, u0 + i * 0.065 * s, jv - 0.08 * s, 1, 0);
            double f = i / 4.0, ju = u0 + f * 0.3 * s, jb = jv - drop * (1 - f * f * 0.5);
            c.p(p, ju, jb, 0);
            if (i % 2 == 0) c.line(p, ju, jb, ju, jb + 0.08 * s, 1, 0);
        }
        c.line(p, u0 - 0.3 * s, jv, u0 - 0.3 * s, jv - drop * 0.5, 4, 0);
        c.line(p, u0 + 0.3 * s, jv, u0 + 0.3 * s, jv - drop * 0.5, 4, 0);
        c.line(p, u0 - 0.35 * s, v0 - 0.05 * s, u0 - 0.3 * s, jv, 3, 0);
        c.line(p, u0 + 0.35 * s, v0 - 0.05 * s, u0 + 0.3 * s, jv, 3, 0);
    }

    public static void wings(Canvas c, double u0, double v0, double s, double flap, ParticleOptions p, ParticleOptions m) {
        double[] fx = {2.0, 1.45, 0.95}, fy = {0.6, 0.35, 0.3}, fk = {0.7, 0.45, 0.2};
        for (int side = -1; side <= 1; side += 2) {
            double sx = u0 + side * 0.15 * s, sy = v0 + 1.4 * s;
            double ex = u0 + side * 0.8 * s, ey = v0 + (1.55 + 0.5 * flap) * s;
            double wx = u0 + side * 1.7 * s, wy = v0 + (1.5 + 1.1 * flap) * s;
            double hx = u0 + side * 0.15 * s, hy = v0 + 0.7 * s, px = 0, py = 0;
            c.line(p, sx, sy, ex, ey, 5, 0);
            c.line(p, ex, ey, wx, wy, 6, 0);
            for (int k = 0; k < 3; k++) {
                double qx = u0 + side * fx[k] * s, qy = v0 + (fy[k] + fk[k] * flap) * s;
                c.line(p, wx, wy, qx, qy, 6, 0);
                c.line(m, hx, hy, qx, qy, 7, 0);
                if (k > 0) c.line(m, px, py, qx, qy, 4, 0);
                px = qx;
                py = qy;
            }
        }
    }

    public static void demon(Canvas c, double u0, double v0, double s, double flap, ParticleOptions body, ParticleOptions bone, ParticleOptions mem, ParticleOptions eye) {
        wings(c, u0, v0 - 0.55 * s, s, flap, bone, mem);
        c.circle(body, u0, v0 + 1.05 * s, 0.17 * s, 10, 0);
        c.p(eye, u0 - 0.07 * s, v0 + 1.08 * s, 0.05);
        c.p(eye, u0 + 0.07 * s, v0 + 1.08 * s, 0.05);
        for (int side = -1; side <= 1; side += 2) {
            c.line(bone, u0 + side * 0.1 * s, v0 + 1.2 * s, u0 + side * 0.24 * s, v0 + 1.5 * s, 4, 0);
            c.line(body, u0 + side * 0.12 * s, v0 + 0.8 * s, u0 + side * 0.4 * s, v0 + 0.35 * s, 5, 0);
            c.p(bone, u0 + side * 0.42 * s, v0 + 0.3 * s, 0);
            c.line(body, u0 + side * 0.06 * s, v0 + 0.2 * s, u0 + side * 0.2 * s, v0 - 0.4 * s, 5, 0);
            c.line(body, u0 + side * 0.06 * s, v0 + 0.85 * s, u0 + side * 0.06 * s, v0 + 0.2 * s, 7, 0);
        }
        for (int i = 0; i < 8; i++) c.p(body, u0 + 0.05 * s * i, v0 + 0.15 * s - 0.04 * s * i + Math.sin(i) * 0.04 * s, 0);
    }

    public static void angel(Canvas c, double u0, double v0, double s, double flap, ParticleOptions body, ParticleOptions wing, ParticleOptions mem, ParticleOptions halo) {
        figure(c, u0, v0, s, 0.3, 0, body);
        wings(c, u0, v0, s, flap, wing, mem);
        c.circle(halo, u0, v0 + 2.05 * s, 0.22 * s, 10, 0);
    }

    public static void star5(Canvas c, double u0, double v0, double r, double rot, ParticleOptions p, int n) {
        for (int k = 0; k < 5; k++) {
            double a1 = Math.PI / 2 + rot + k * 4 * Math.PI / 5, a2 = Math.PI / 2 + rot + (k + 1) * 4 * Math.PI / 5;
            c.line(p, u0 + Math.cos(a1) * r, v0 + Math.sin(a1) * r, u0 + Math.cos(a2) * r, v0 + Math.sin(a2) * r, n, 0);
        }
    }

    public static void heart(Canvas c, double u0, double v0, double s, ParticleOptions p, int n) {
        for (int i = 0; i < n; i++) {
            double t = Math.PI * 2 * i / n;
            double hx = 16 * Math.pow(Math.sin(t), 3);
            double hy = 13 * Math.cos(t) - 5 * Math.cos(2 * t) - 2 * Math.cos(3 * t) - Math.cos(4 * t);
            c.p(p, u0 + hx * s, v0 + hy * s, 0);
        }
    }
}
