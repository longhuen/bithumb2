package com.tictactec.ta.lib.test;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xshield.dc;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final double[][] f127519g = (double[][]) Array.newInstance((Class<?>) Double.TYPE, 10, 2000);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[][] f127520h = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 2000);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final double f127521i = 2.220446049250313E-16d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final double f127522j = 1.192092896E-7d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f127523k = -2147483647;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f127524l = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final double f127525m = -3.0E37d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final double f127526n = 3.0E37d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final double f127527o = -2.147483648E9d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final double f127528p = -4.0E37d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<d> f127529a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f127530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f127531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f127532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f127533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f127534f;

    i() {
        d dVar = new d(dc.m996(-61707214), 100);
        this.f127530b = dVar;
        this.f127529a.add(dVar);
        d dVar2 = new d(dc.m986(1246919016), 100);
        this.f127531c = dVar2;
        this.f127529a.add(dVar2);
        d dVar3 = new d(dc.m992(-876564325), 100);
        this.f127532d = dVar3;
        this.f127529a.add(dVar3);
        d dVar4 = new d(dc.m998(2051951775), 100);
        this.f127533e = dVar4;
        this.f127529a.add(dVar4);
        d dVar5 = new d(dc.m998(2051951655), 2000);
        this.f127534f = dVar5;
        this.f127529a.add(dVar5);
        for (int i7 = 0; i7 < this.f127530b.f(); i7++) {
            this.f127530b.e(i7, -i7, -i7, -i7);
        }
        for (int i8 = 0; i8 < this.f127531c.f(); i8++) {
            this.f127531c.e(i8, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0.0f, 0);
        }
        for (int i9 = 0; i9 < this.f127534f.f(); i9++) {
            double dRandom = Math.random() / 97.234d;
            this.f127534f.e(i9, dRandom, (float) dRandom, (int) dRandom);
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f127532d.f()) {
                break;
            }
            int iRandom = ((int) Math.random()) % 2;
            double d7 = 1.192092896E-7d * (iRandom != 0 ? 1.0d : -1.0d);
            this.f127532d.e(i10, d7, (float) d7, iRandom != 0 ? f127523k : Integer.MAX_VALUE);
            i10++;
        }
        for (int i11 = 0; i11 < this.f127533e.f(); i11++) {
            int iRandom2 = ((int) Math.random()) % 2;
            double d8 = 2.220446049250313E-16d * (iRandom2 != 0 ? 1.0d : -1.0d);
            this.f127533e.e(i11, d8, (float) d8, iRandom2 != 0 ? 1 : -1);
        }
    }

    public List<d> a() {
        return this.f127529a;
    }
}
