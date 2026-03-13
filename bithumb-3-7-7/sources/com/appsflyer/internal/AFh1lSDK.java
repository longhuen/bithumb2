package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFh1lSDK extends AFh1mSDK {
    private final boolean equals;
    private final boolean toString;

    AFh1lSDK() {
        this(null, null, null);
    }

    protected AFh1lSDK(@androidx.annotation.P String str, @androidx.annotation.P Boolean bool, @androidx.annotation.P Boolean bool2) {
        super(str, null, Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false));
        this.toString = bool != null ? bool.booleanValue() : true;
        this.equals = true;
    }
}
