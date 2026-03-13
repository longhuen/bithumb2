package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.l0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class n implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f31162b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Runnable f31164d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<a> f31161a = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f31163c = new Object();

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n f31165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f31166b;

        a(@NonNull n serialExecutor, @NonNull Runnable runnable) {
            this.f31165a = serialExecutor;
            this.f31166b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f31166b.run();
            } finally {
                this.f31165a.c();
            }
        }
    }

    public n(@NonNull Executor executor) {
        this.f31162b = executor;
    }

    @NonNull
    @l0
    public Executor a() {
        return this.f31162b;
    }

    public boolean b() {
        boolean z7;
        synchronized (this.f31163c) {
            z7 = !this.f31161a.isEmpty();
        }
        return z7;
    }

    void c() {
        synchronized (this.f31163c) {
            try {
                a aVarPoll = this.f31161a.poll();
                this.f31164d = aVarPoll;
                if (aVarPoll != null) {
                    this.f31162b.execute(this.f31164d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable command) {
        synchronized (this.f31163c) {
            try {
                this.f31161a.add(new a(this, command));
                if (this.f31164d == null) {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
