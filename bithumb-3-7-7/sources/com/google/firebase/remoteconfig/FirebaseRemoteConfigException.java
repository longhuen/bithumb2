package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigException extends FirebaseException {
    public FirebaseRemoteConfigException(@NonNull String str) {
        super(str);
    }

    public FirebaseRemoteConfigException(@NonNull String str, @P Throwable th) {
        super(str, th);
    }
}
