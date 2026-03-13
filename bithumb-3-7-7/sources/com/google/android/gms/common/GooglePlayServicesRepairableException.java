package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f94266b;

    public GooglePlayServicesRepairableException(int i7, @NonNull String str, @NonNull Intent intent) {
        super(str, intent);
        this.f94266b = i7;
    }

    public int b() {
        return this.f94266b;
    }
}
