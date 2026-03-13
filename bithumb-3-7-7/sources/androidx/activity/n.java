package androidx.activity;

import androidx.annotation.B;
import androidx.annotation.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@q0({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,192:1\n1#2:193\n1855#3,2:194\n*S KotlinDebug\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n*L\n157#1:194,2\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Executor f7977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Function0<Unit> f7978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Object f7979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @B("lock")
    private int f7980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @B("lock")
    private boolean f7981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @B("lock")
    private boolean f7982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @B("lock")
    @NotNull
    private final List<Function0<Unit>> f7983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Runnable f7984h;

    public n(@NotNull Executor executor, @NotNull Function0<Unit> reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f7977a = executor;
        this.f7978b = reportFullyDrawn;
        this.f7979c = new Object();
        this.f7983g = new ArrayList();
        this.f7984h = new Runnable() { // from class: androidx.activity.m
            @Override // java.lang.Runnable
            public final void run() {
                n.i(this.f7976a);
            }
        };
    }

    private final void f() {
        if (this.f7981e || this.f7980d != 0) {
            return;
        }
        this.f7981e = true;
        this.f7977a.execute(this.f7984h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(n this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f7979c) {
            try {
                this$0.f7981e = false;
                if (this$0.f7980d == 0 && !this$0.f7982f) {
                    this$0.f7978b.invoke();
                    this$0.d();
                }
                Unit unit = Unit.f139888a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@NotNull Function0<Unit> callback) {
        boolean z7;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.f7979c) {
            if (this.f7982f) {
                z7 = true;
            } else {
                this.f7983g.add(callback);
                z7 = false;
            }
        }
        if (z7) {
            callback.invoke();
        }
    }

    public final void c() {
        synchronized (this.f7979c) {
            try {
                if (!this.f7982f) {
                    this.f7980d++;
                }
                Unit unit = Unit.f139888a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @b0({b0.a.LIBRARY_GROUP})
    public final void d() {
        synchronized (this.f7979c) {
            try {
                this.f7982f = true;
                Iterator<T> it = this.f7983g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f7983g.clear();
                Unit unit = Unit.f139888a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        boolean z7;
        synchronized (this.f7979c) {
            z7 = this.f7982f;
        }
        return z7;
    }

    public final void g(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.f7979c) {
            this.f7983g.remove(callback);
            Unit unit = Unit.f139888a;
        }
    }

    public final void h() {
        synchronized (this.f7979c) {
            try {
                if (!this.f7982f) {
                    int i7 = this.f7980d;
                    if (i7 <= 0) {
                        throw new IllegalStateException("removeReporter() called when all reporters have already been removed.".toString());
                    }
                    this.f7980d = i7 - 1;
                    f();
                }
                Unit unit = Unit.f139888a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
