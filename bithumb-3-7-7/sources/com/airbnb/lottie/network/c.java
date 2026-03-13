package com.airbnb.lottie.network;

import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public enum c {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36164a;

    c(String str) {
        this.f36164a = str;
    }

    public String a() {
        return ".temp" + this.f36164a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f36164a;
    }
}
