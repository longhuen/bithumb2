package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC6008m6 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(AbstractC5997l4.f96142b),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f96180a;

    EnumC6008m6(Object obj) {
        this.f96180a = obj;
    }
}
