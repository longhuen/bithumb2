package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.c;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class q {

    @AutoValue.Builder
    public static abstract class a {
        public abstract q a();

        abstract a b(com.google.android.datatransport.e eVar);

        abstract a c(com.google.android.datatransport.f<?> fVar);

        public <T> a d(com.google.android.datatransport.f<T> fVar, com.google.android.datatransport.e eVar, com.google.android.datatransport.k<T, byte[]> kVar) {
            c(fVar);
            b(eVar);
            e(kVar);
            return this;
        }

        abstract a e(com.google.android.datatransport.k<?, byte[]> kVar);

        public abstract a f(r rVar);

        public abstract a g(String str);
    }

    q() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract com.google.android.datatransport.e b();

    abstract com.google.android.datatransport.f<?> c();

    public byte[] d() {
        return e().a(c().c());
    }

    abstract com.google.android.datatransport.k<?, byte[]> e();

    public abstract r f();

    public abstract String g();
}
