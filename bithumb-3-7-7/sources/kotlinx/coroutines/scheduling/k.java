package kotlinx.coroutines.scheduling;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @I5.f
    public long f146643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @I5.f
    @NotNull
    public l f146644b;

    public k(long j7, @NotNull l lVar) {
        this.f146643a = j7;
        this.f146644b = lVar;
    }

    public final int b() {
        return this.f146644b.x();
    }

    public k() {
        this(0L, o.f146655i);
    }
}
