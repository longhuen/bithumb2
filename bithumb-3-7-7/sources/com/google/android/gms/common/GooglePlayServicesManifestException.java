package com.google.android.gms.common;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f94264a;

    public GooglePlayServicesManifestException(int i7, @NonNull String str) {
        super(str);
        this.f94264a = i7;
    }

    public int a() {
        return this.f94264a;
    }

    public int b() {
        return C5858j.f95107a;
    }
}
