package androidx.room;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class P implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f27093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<Runnable> f27094b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f27095c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f27096a;

        a(Runnable runnable) {
            this.f27096a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f27096a.run();
            } finally {
                P.this.a();
            }
        }
    }

    P(@NonNull Executor executor) {
        this.f27093a = executor;
    }

    synchronized void a() {
        Runnable runnablePoll = this.f27094b.poll();
        this.f27095c = runnablePoll;
        if (runnablePoll != null) {
            this.f27093a.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f27094b.offer(new a(runnable));
        if (this.f27095c == null) {
            a();
        }
    }
}
