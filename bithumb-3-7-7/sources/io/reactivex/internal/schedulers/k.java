package io.reactivex.internal.schedulers;

import com.xshield.dc;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f137400d = -7789753024099756196L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f137401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f137402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f137403c;

    static final class a extends Thread implements j {
        a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public k(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f137401a + '-' + incrementAndGet();
        Thread aVar = this.f137403c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f137402b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return dc.m986(1248625760) + this.f137401a + dc.m998(2052263175);
    }

    public k(String str, int i7) {
        this(str, i7, false);
    }

    public k(String str, int i7, boolean z7) {
        this.f137401a = str;
        this.f137402b = i7;
        this.f137403c = z7;
    }
}
