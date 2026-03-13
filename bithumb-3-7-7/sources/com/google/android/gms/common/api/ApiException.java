package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes4.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @Deprecated
    protected final Status f94315a;

    public ApiException(@NonNull Status status) {
        super(status.y() + ": " + (status.F() != null ? status.F() : ""));
        this.f94315a = status;
    }

    @NonNull
    public Status a() {
        return this.f94315a;
    }

    public int b() {
        return this.f94315a.y();
    }

    @P
    @Deprecated
    public String c() {
        return this.f94315a.F();
    }
}
