package com.scichart.core.utility;

import com.btckorea.bithumb.native_.presentation.wallet.fragment.W1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f125543a = 365.2425d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f125544b = 30.436875d;

    public static long a(double d7) {
        return h(d7, W1.f84198V4);
    }

    public static long b(double d7) {
        return h(d7, 3600000);
    }

    public static long c(double d7) {
        return h(d7, 60000);
    }

    public static long d(double d7) {
        return a(d7 * 30.436875d);
    }

    public static long e(double d7) {
        return h(d7, 1000);
    }

    public static long f(double d7) {
        return a(d7 * 7.0d);
    }

    public static long g(double d7) {
        return a(d7 * 365.2425d);
    }

    private static long h(double d7, int i7) {
        if (Double.isNaN(d7)) {
            throw new IllegalArgumentException("value can't be NULL");
        }
        return (long) ((((double) i7) * d7) + (d7 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.5d : -0.5d));
    }
}
