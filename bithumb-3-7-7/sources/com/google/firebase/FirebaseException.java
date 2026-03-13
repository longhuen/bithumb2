package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C5853v;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseException(@NonNull String str) {
        super(str);
        C5853v.m(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseException(@NonNull String str, @NonNull Throwable th) {
        super(str, th);
        C5853v.m(str, "Detail message must not be empty");
    }
}
