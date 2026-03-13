package com.google.android.play.core.assetpacks;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f100464a = new HashMap();

    A0() {
    }

    final synchronized double a(String str) {
        Double d7 = (Double) this.f100464a.get(str);
        if (d7 == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        return d7.doubleValue();
    }

    final synchronized double b(String str, T0 t02) {
        double d7;
        d7 = (((double) ((C6354q0) t02).f100839h) + 1.0d) / ((double) ((C6354q0) t02).f100840i);
        this.f100464a.put(str, Double.valueOf(d7));
        return d7;
    }

    final synchronized void c(String str) {
        this.f100464a.put(str, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
    }
}
