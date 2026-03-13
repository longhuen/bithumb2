package com.google.android.datatransport.runtime;

import android.util.Base64;
import androidx.annotation.P;
import androidx.annotation.b0;
import com.google.android.datatransport.runtime.d;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class r {

    @AutoValue.Builder
    public static abstract class a {
        public abstract r a();

        public abstract a b(String str);

        public abstract a c(@P byte[] bArr);

        @b0({b0.a.LIBRARY_GROUP})
        public abstract a d(com.google.android.datatransport.h hVar);
    }

    public static a a() {
        return new d.b().d(com.google.android.datatransport.h.DEFAULT);
    }

    public abstract String b();

    @P
    public abstract byte[] c();

    @b0({b0.a.LIBRARY_GROUP})
    public abstract com.google.android.datatransport.h d();

    public boolean e() {
        return c() != null;
    }

    @b0({b0.a.LIBRARY_GROUP})
    public r f(com.google.android.datatransport.h hVar) {
        return a().b(b()).d(hVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
