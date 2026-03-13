package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1901h0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f20650b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f20651c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f20652d = "androidx.datastore.preferences.protobuf.Extension";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile Q f20654f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, AbstractC1901h0.h<?, ?>> f20656a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Class<?> f20653e = h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Q f20655g = new Q(true);

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f20657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20658b;

        a(Object obj, int i7) {
            this.f20657a = obj;
            this.f20658b = i7;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20657a == aVar.f20657a && this.f20658b == aVar.f20658b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f20657a) * 65535) + this.f20658b;
        }
    }

    Q() {
        this.f20656a = new HashMap();
    }

    public static Q d() {
        Q qB = f20654f;
        if (qB == null) {
            synchronized (Q.class) {
                try {
                    qB = f20654f;
                    if (qB == null) {
                        qB = f20651c ? P.b() : f20655g;
                        f20654f = qB;
                    }
                } finally {
                }
            }
        }
        return qB;
    }

    public static boolean f() {
        return f20650b;
    }

    public static Q g() {
        return f20651c ? P.a() : new Q();
    }

    static Class<?> h() {
        try {
            return Class.forName(f20652d);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void i(boolean z7) {
        f20650b = z7;
    }

    public final void a(O<?, ?> o7) {
        if (AbstractC1901h0.h.class.isAssignableFrom(o7.getClass())) {
            b((AbstractC1901h0.h) o7);
        }
        if (f20651c && P.d(this)) {
            try {
                getClass().getMethod("add", f20653e).invoke(this, o7);
            } catch (Exception e7) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", o7), e7);
            }
        }
    }

    public final void b(AbstractC1901h0.h<?, ?> hVar) {
        this.f20656a.put(new a(hVar.h(), hVar.d()), hVar);
    }

    public <ContainingType extends G0> AbstractC1901h0.h<ContainingType, ?> c(ContainingType containingtype, int i7) {
        return (AbstractC1901h0.h) this.f20656a.get(new a(containingtype, i7));
    }

    public Q e() {
        return new Q(this);
    }

    Q(Q q7) {
        if (q7 == f20655g) {
            this.f20656a = Collections.emptyMap();
        } else {
            this.f20656a = Collections.unmodifiableMap(q7.f20656a);
        }
    }

    Q(boolean z7) {
        this.f20656a = Collections.emptyMap();
    }
}
