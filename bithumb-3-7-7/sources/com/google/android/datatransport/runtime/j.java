package com.google.android.datatransport.runtime;

import androidx.annotation.P;
import com.google.android.datatransport.runtime.b;
import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class j {

    @AutoValue.Builder
    public static abstract class a {
        public final a a(String str, int i7) {
            e().put(str, String.valueOf(i7));
            return this;
        }

        public final a b(String str, long j7) {
            e().put(str, String.valueOf(j7));
            return this;
        }

        public final a c(String str, String str2) {
            e().put(str, str2);
            return this;
        }

        public abstract j d();

        protected abstract Map<String, String> e();

        protected abstract a f(Map<String, String> map);

        public abstract a g(Integer num);

        public abstract a h(i iVar);

        public abstract a i(long j7);

        public abstract a j(byte[] bArr);

        public abstract a k(byte[] bArr);

        public abstract a l(Integer num);

        public abstract a m(String str);

        public abstract a n(String str);

        public abstract a o(long j7);
    }

    public static a a() {
        return new b.C0844b().f(new HashMap());
    }

    public final String b(String str) {
        String str2 = c().get(str);
        return str2 == null ? "" : str2;
    }

    protected abstract Map<String, String> c();

    @P
    public abstract Integer d();

    public abstract i e();

    public abstract long f();

    @P
    public abstract byte[] g();

    @P
    public abstract byte[] h();

    public final int i(String str) {
        String str2 = c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final long j(String str) {
        String str2 = c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    public final Map<String, String> k() {
        return Collections.unmodifiableMap(c());
    }

    public final String l(String str, String str2) {
        String str3 = c().get(str);
        return str3 == null ? str2 : str3;
    }

    @Deprecated
    public byte[] m() {
        return e().a();
    }

    @P
    public abstract Integer n();

    @P
    public abstract String o();

    public abstract String p();

    public abstract long q();

    public a r() {
        return new b.C0844b().n(p()).g(d()).l(n()).m(o()).j(g()).k(h()).h(e()).i(f()).o(q()).f(new HashMap(c()));
    }
}
