package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlinx.coroutines.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7566c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static AbstractC7563b f145035a;

    @kotlin.internal.f
    private static final long a() {
        AbstractC7563b abstractC7563bB = b();
        return abstractC7563bB != null ? abstractC7563bB.a() : System.currentTimeMillis();
    }

    @Nullable
    public static final AbstractC7563b b() {
        return f145035a;
    }

    @kotlin.internal.f
    private static final long c() {
        AbstractC7563b abstractC7563bB = b();
        return abstractC7563bB != null ? abstractC7563bB.b() : System.nanoTime();
    }

    @kotlin.internal.f
    private static final void d(Object obj, long j7) {
        Unit unit;
        AbstractC7563b abstractC7563bB = b();
        if (abstractC7563bB != null) {
            abstractC7563bB.c(obj, j7);
            unit = Unit.f139888a;
        } else {
            unit = null;
        }
        if (unit == null) {
            LockSupport.parkNanos(obj, j7);
        }
    }

    @kotlin.internal.f
    private static final void e() {
        AbstractC7563b abstractC7563bB = b();
        if (abstractC7563bB != null) {
            abstractC7563bB.d();
        }
    }

    public static final void f(@Nullable AbstractC7563b abstractC7563b) {
        f145035a = abstractC7563b;
    }

    @kotlin.internal.f
    private static final void g() {
        AbstractC7563b abstractC7563bB = b();
        if (abstractC7563bB != null) {
            abstractC7563bB.e();
        }
    }

    @kotlin.internal.f
    private static final void h() {
        AbstractC7563b abstractC7563bB = b();
        if (abstractC7563bB != null) {
            abstractC7563bB.f();
        }
    }

    @kotlin.internal.f
    private static final void i(Thread thread) {
        Unit unit;
        AbstractC7563b abstractC7563bB = b();
        if (abstractC7563bB != null) {
            abstractC7563bB.g(thread);
            unit = Unit.f139888a;
        } else {
            unit = null;
        }
        if (unit == null) {
            LockSupport.unpark(thread);
        }
    }

    @kotlin.internal.f
    private static final void j() {
        AbstractC7563b abstractC7563bB = b();
        if (abstractC7563bB != null) {
            abstractC7563bB.h();
        }
    }

    @kotlin.internal.f
    private static final Runnable k(Runnable runnable) {
        Runnable runnableI;
        AbstractC7563b abstractC7563bB = b();
        return (abstractC7563bB == null || (runnableI = abstractC7563bB.i(runnable)) == null) ? runnable : runnableI;
    }
}
