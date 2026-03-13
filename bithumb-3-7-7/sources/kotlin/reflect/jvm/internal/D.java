package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class D {

    public static class a<T> extends c<T> implements Function0<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function0<T> f140659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile SoftReference<Object> f140660c;

        public a(@Nullable T t7, @NotNull Function0<T> function0) {
            if (function0 == null) {
                e(0);
            }
            this.f140660c = null;
            this.f140659b = function0;
            if (t7 != null) {
                this.f140660c = new SoftReference<>(a(t7));
            }
        }

        private static /* synthetic */ void e(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.D.c, kotlin.jvm.functions.Function0
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f140660c;
            if (softReference != null && (obj = softReference.get()) != null) {
                return c(obj);
            }
            T tInvoke = this.f140659b.invoke();
            this.f140660c = new SoftReference<>(a(tInvoke));
            return tInvoke;
        }
    }

    public static class b<T> extends c<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function0<T> f140661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Object f140662c;

        public b(@NotNull Function0<T> function0) {
            if (function0 == null) {
                e(0);
            }
            this.f140662c = null;
            this.f140661b = function0;
        }

        private static /* synthetic */ void e(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.D.c, kotlin.jvm.functions.Function0
        public T invoke() {
            Object obj = this.f140662c;
            if (obj != null) {
                return c(obj);
            }
            T tInvoke = this.f140661b.invoke();
            this.f140662c = a(tInvoke);
            return tInvoke;
        }
    }

    public static abstract class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Object f140663a = new a();

        static class a {
            a() {
            }
        }

        protected Object a(T t7) {
            return t7 == null ? f140663a : t7;
        }

        public final T b(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected T c(Object obj) {
            if (obj == f140663a) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    private static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[3];
        objArr[0] = "initializer";
        objArr[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (i7 == 1 || i7 == 2) {
            objArr[2] = "lazySoft";
        } else {
            objArr[2] = "lazy";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @NotNull
    public static <T> b<T> b(@NotNull Function0<T> function0) {
        if (function0 == null) {
            a(0);
        }
        return new b<>(function0);
    }

    @NotNull
    public static <T> a<T> c(@Nullable T t7, @NotNull Function0<T> function0) {
        if (function0 == null) {
            a(1);
        }
        return new a<>(t7, function0);
    }

    @NotNull
    public static <T> a<T> d(@NotNull Function0<T> function0) {
        if (function0 == null) {
            a(2);
        }
        return c(null, function0);
    }
}
