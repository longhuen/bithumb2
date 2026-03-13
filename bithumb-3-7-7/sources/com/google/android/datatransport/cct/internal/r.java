package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.android.datatransport.cct.internal.h;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class r {

    @AutoValue.Builder
    public static abstract class a {
        @NonNull
        public abstract r a();

        @NonNull
        public abstract a b(@P Integer num);
    }

    @NonNull
    public static a a() {
        return new h.b();
    }

    @P
    public abstract Integer b();
}
