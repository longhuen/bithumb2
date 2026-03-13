package com.scichart.drawing.utility;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f125998A = -8388864;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f125999B = -5383962;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int f126000C = -663885;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f126001D = -5952982;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f126002E = -14774017;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f126003F = -5374161;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f126004G = -10510688;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int f126005H = -40121;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int f126006I = -3318692;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final int f126007J = -7650029;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final int f126008K = -29696;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int f126009L = -1468806;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final int f126010M = -2180985;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final int f126011N = -4343957;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final int f126012O = -16694239;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final int f126013P = -16711681;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final int f126014Q = -11179217;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final int f126015R = -3730043;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final int f126016S = -7077677;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final int f126017T = -5103070;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int f126018U = -7553322;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int f126019V = -2396013;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int f126020W = -657956;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final int f126021X = -2354116;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f126022a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f126023b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f126024c = -16777216;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f126025d = -65536;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f126026e = -16744448;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f126027f = -16776961;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f126028g = -16711681;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f126029h = -256;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f126030i = -65281;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f126031j = -16711936;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f126032k = -8388608;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f126033l = -8355712;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f126034m = -8388480;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f126035n = -8355840;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f126036o = -16744320;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f126037p = -16777088;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f126038q = -16777077;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f126039r = -23296;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f126040s = -12156236;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f126041t = -5192482;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f126042u = -1644806;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f126043v = -10496;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f126044w = -16751616;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f126045x = -7667712;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f126046y = -13447886;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f126047z = -10185235;

    public static int a(int i7) {
        return (i7 >> 24) & 255;
    }

    public static int b(int i7, float f7) {
        return (i7 & 16777215) | (((int) (a(i7) * f7)) << 24);
    }

    public static int c(int i7, int i8, int i9, int i10) {
        return (i7 << 24) | (i8 << 16) | (i9 << 8) | i10;
    }

    public static int d(int i7, int i8, int i9, int i10, float f7) {
        return b(c(i7, i8, i9, i10), f7);
    }

    public static int e(int i7) {
        return i7 & 255;
    }

    public static int f(float f7) {
        return (int) (f7 * 255.0f);
    }

    public static int g(int i7) {
        return ((((float) j(i7)) * 0.299f) + (((float) h(i7)) * 0.587f)) + (((float) e(i7)) * 0.114f) > 128.0f ? -16777216 : -1;
    }

    public static int h(int i7) {
        return (i7 >> 8) & 255;
    }

    public static boolean i(int i7) {
        return a(i7) < 255;
    }

    public static int j(int i7) {
        return (i7 >> 16) & 255;
    }

    public static int k(int i7, int i8, int i9) {
        return c(255, i7, i8, i9);
    }
}
