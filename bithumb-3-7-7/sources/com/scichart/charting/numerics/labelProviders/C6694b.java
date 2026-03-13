package com.scichart.charting.numerics.labelProviders;

/* JADX INFO: renamed from: com.scichart.charting.numerics.labelProviders.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6694b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f123975a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f123976b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f123977c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f123978d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f123979e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f123980f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f123981g = 64;

    public static int a(int i7) {
        if (i7 == 1) {
            return 0;
        }
        if (i7 == 2) {
            return 1;
        }
        if (i7 == 4) {
            return 2;
        }
        if (i7 == 16) {
            return 11;
        }
        if (i7 != 32) {
            return i7 != 64 ? 5 : 13;
        }
        return 12;
    }
}
