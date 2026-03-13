package com.google.firebase.appcheck;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AppCheckTokenResult {
    @P
    public abstract FirebaseException getError();

    @NonNull
    public abstract String getToken();
}
