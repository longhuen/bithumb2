package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class UserRecoverableException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f94282a;

    public UserRecoverableException(@NonNull String str, @NonNull Intent intent) {
        super(str);
        this.f94282a = intent;
    }

    @NonNull
    public Intent a() {
        return new Intent(this.f94282a);
    }
}
