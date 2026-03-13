package com.google.firebase.perf.config;

import androidx.annotation.P;

/* JADX INFO: loaded from: classes4.dex */
abstract class ConfigurationFlag<T> {
    ConfigurationFlag() {
    }

    protected abstract T getDefault();

    @P
    String getDeviceCacheFlag() {
        return null;
    }

    @P
    String getMetadataFlag() {
        return null;
    }

    @P
    String getRemoteConfigFlag() {
        return null;
    }
}
