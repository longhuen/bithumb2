package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.android.datatransport.b;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class g {

    @AutoValue.Builder
    public static abstract class a {
        @NonNull
        public abstract g a();

        @NonNull
        public abstract a b(byte[] bArr);

        @NonNull
        public abstract a c(byte[] bArr);

        @NonNull
        public abstract a d(String str);
    }

    public static a a() {
        return new b.C0840b();
    }

    @P
    public abstract byte[] b();

    @P
    public abstract byte[] c();

    @P
    public abstract String d();
}
