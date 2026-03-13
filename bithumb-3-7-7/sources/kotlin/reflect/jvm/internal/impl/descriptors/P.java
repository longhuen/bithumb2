package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f141103a = new a();

    static class a implements P {
        a() {
        }

        private static /* synthetic */ void d(int i7) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.P
        @NotNull
        public Q b() {
            Q q7 = Q.f141104a;
            if (q7 == null) {
                d(0);
            }
            return q7;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    @NotNull
    Q b();
}
