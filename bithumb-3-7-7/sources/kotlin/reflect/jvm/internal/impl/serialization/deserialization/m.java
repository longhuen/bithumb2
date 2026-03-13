package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface m {

    public static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f143833a = new a();

        private a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.m
        public boolean a() {
            return b.e(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.m
        public boolean b() {
            return b.b(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.m
        public boolean c() {
            return b.f(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.m
        public boolean d() {
            return b.d(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.m
        public boolean e() {
            return b.c(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.m
        public boolean f() {
            return b.a(this);
        }
    }

    public static final class b {
        public static boolean a(@NotNull m mVar) {
            return false;
        }

        public static boolean b(@NotNull m mVar) {
            return false;
        }

        public static boolean c(@NotNull m mVar) {
            return false;
        }

        public static boolean d(@NotNull m mVar) {
            return false;
        }

        public static boolean e(@NotNull m mVar) {
            return false;
        }

        public static boolean f(@NotNull m mVar) {
            return true;
        }
    }

    boolean a();

    boolean b();

    boolean c();

    boolean d();

    boolean e();

    boolean f();
}
