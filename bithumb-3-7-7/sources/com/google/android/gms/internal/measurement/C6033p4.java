package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C6033p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f96198a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f96199b = 0;

    /* synthetic */ C6033p4(C6024o4 c6024o4) {
    }

    public static int a(int i7) {
        return (i7 >>> 1) ^ (-(i7 & 1));
    }

    public static long b(long j7) {
        return (j7 >>> 1) ^ (-(1 & j7));
    }
}
