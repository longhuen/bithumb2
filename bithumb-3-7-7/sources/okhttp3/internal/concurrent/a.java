package okhttp3.internal.concurrent;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f149802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f149803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private c f149804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f149805d;

    public a(@NotNull String name, boolean z7) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f149802a = name;
        this.f149803b = z7;
        this.f149805d = -1L;
    }

    public final boolean a() {
        return this.f149803b;
    }

    @NotNull
    public final String b() {
        return this.f149802a;
    }

    public final long c() {
        return this.f149805d;
    }

    @Nullable
    public final c d() {
        return this.f149804c;
    }

    public final void e(@NotNull c queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        c cVar = this.f149804c;
        if (cVar == queue) {
            return;
        }
        if (cVar != null) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f149804c = queue;
    }

    public abstract long f();

    public final void g(long j7) {
        this.f149805d = j7;
    }

    public final void h(@Nullable c cVar) {
        this.f149804c = cVar;
    }

    @NotNull
    public String toString() {
        return this.f149802a;
    }

    public /* synthetic */ a(String str, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? true : z7);
    }
}
