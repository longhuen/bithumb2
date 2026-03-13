package com.google.protobuf;

import com.google.protobuf.AbstractC6601i0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f102769b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f102770c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f102771d = "com.google.protobuf.Extension";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile S f102772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final S f102773f = new S(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<b, AbstractC6601i0.h<?, ?>> f102774a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Class<?> f102775a = a();

        private a() {
        }

        static Class<?> a() {
            try {
                return Class.forName(S.f102771d);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f102776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f102777b;

        b(Object obj, int i7) {
            this.f102776a = obj;
            this.f102777b = i7;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f102776a == bVar.f102776a && this.f102777b == bVar.f102777b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f102776a) * 65535) + this.f102777b;
        }
    }

    S() {
        this.f102774a = new HashMap();
    }

    public static S d() {
        S sB = f102772e;
        if (sB == null) {
            synchronized (S.class) {
                try {
                    sB = f102772e;
                    if (sB == null) {
                        sB = f102770c ? Q.b() : f102773f;
                        f102772e = sB;
                    }
                } finally {
                }
            }
        }
        return sB;
    }

    public static boolean f() {
        return f102769b;
    }

    public static S g() {
        return f102770c ? Q.a() : new S();
    }

    public static void h(boolean z7) {
        f102769b = z7;
    }

    public final void a(P<?, ?> p7) {
        if (AbstractC6601i0.h.class.isAssignableFrom(p7.getClass())) {
            b((AbstractC6601i0.h) p7);
        }
        if (f102770c && Q.d(this)) {
            try {
                getClass().getMethod("add", a.f102775a).invoke(this, p7);
            } catch (Exception e7) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", p7), e7);
            }
        }
    }

    public final void b(AbstractC6601i0.h<?, ?> hVar) {
        this.f102774a.put(new b(hVar.h(), hVar.d()), hVar);
    }

    public <ContainingType extends H0> AbstractC6601i0.h<ContainingType, ?> c(ContainingType containingtype, int i7) {
        return (AbstractC6601i0.h) this.f102774a.get(new b(containingtype, i7));
    }

    public S e() {
        return new S(this);
    }

    S(S s7) {
        if (s7 == f102773f) {
            this.f102774a = Collections.emptyMap();
        } else {
            this.f102774a = Collections.unmodifiableMap(s7.f102774a);
        }
    }

    S(boolean z7) {
        this.f102774a = Collections.emptyMap();
    }
}
