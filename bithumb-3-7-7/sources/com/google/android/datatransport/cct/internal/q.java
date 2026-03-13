package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.android.datatransport.cct.internal.g;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class q {

    @AutoValue.Builder
    public static abstract class a {
        @NonNull
        public abstract q a();

        @NonNull
        public abstract a b(@P byte[] bArr);

        @NonNull
        public abstract a c(@P byte[] bArr);
    }

    @NonNull
    public static a a() {
        return new g.b();
    }

    @P
    public abstract byte[] b();

    @P
    public abstract byte[] c();
}
