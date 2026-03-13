package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import androidx.annotation.b0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
abstract class d<Params, Progress, Result> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f22689f = "AsyncTask";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f22690g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f22691h = 128;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f22692i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadFactory f22693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final BlockingQueue<Runnable> f22694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Executor f22695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f22696m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f22697n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static f f22698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile Executor f22699p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<Params, Result> f22700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FutureTask<Result> f22701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile g f22702c = g.PENDING;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicBoolean f22703d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f22704e = new AtomicBoolean();

    static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f22705a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f22705a.getAndIncrement());
        }
    }

    class b extends h<Params, Result> {
        b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            d.this.f22704e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) d.this.b(this.f22715a);
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    class c extends FutureTask<Result> {
        c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                d.this.r(get());
            } catch (InterruptedException e7) {
                Log.w(d.f22689f, e7);
            } catch (CancellationException unused) {
                d.this.r(null);
            } catch (ExecutionException e8) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e8.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.loader.content.d$d, reason: collision with other inner class name */
    static /* synthetic */ class C0195d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22708a;

        static {
            int[] iArr = new int[g.values().length];
            f22708a = iArr;
            try {
                iArr[g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22708a[g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class e<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f22709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Data[] f22710b;

        e(d dVar, Data... dataArr) {
            this.f22709a = dVar;
            this.f22710b = dataArr;
        }
    }

    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i7 = message.what;
            if (i7 == 1) {
                eVar.f22709a.f(eVar.f22710b[0]);
            } else {
                if (i7 != 2) {
                    return;
                }
                eVar.f22709a.p(eVar.f22710b);
            }
        }
    }

    public enum g {
        PENDING,
        RUNNING,
        FINISHED
    }

    private static abstract class h<Params, Result> implements Callable<Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Params[] f22715a;

        h() {
        }
    }

    static {
        a aVar = new a();
        f22693j = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f22694k = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        f22695l = threadPoolExecutor;
        f22699p = threadPoolExecutor;
    }

    d() {
        b bVar = new b();
        this.f22700a = bVar;
        this.f22701b = new c(bVar);
    }

    public static void d(Runnable runnable) {
        f22699p.execute(runnable);
    }

    private static Handler i() {
        f fVar;
        synchronized (d.class) {
            try {
                if (f22698o == null) {
                    f22698o = new f();
                }
                fVar = f22698o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @b0({b0.a.LIBRARY_GROUP})
    public static void t(Executor executor) {
        f22699p = executor;
    }

    public final boolean a(boolean z7) {
        this.f22703d.set(true);
        return this.f22701b.cancel(z7);
    }

    protected abstract Result b(Params... paramsArr);

    public final d<Params, Progress, Result> c(Params... paramsArr) {
        return e(f22699p, paramsArr);
    }

    public final d<Params, Progress, Result> e(Executor executor, Params... paramsArr) {
        if (this.f22702c == g.PENDING) {
            this.f22702c = g.RUNNING;
            o();
            this.f22700a.f22715a = paramsArr;
            executor.execute(this.f22701b);
            return this;
        }
        int i7 = C0195d.f22708a[this.f22702c.ordinal()];
        if (i7 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i7 != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    void f(Result result) {
        if (k()) {
            m(result);
        } else {
            n(result);
        }
        this.f22702c = g.FINISHED;
    }

    public final Result g() throws ExecutionException, InterruptedException {
        return this.f22701b.get();
    }

    public final Result h(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f22701b.get(j7, timeUnit);
    }

    public final g j() {
        return this.f22702c;
    }

    public final boolean k() {
        return this.f22703d.get();
    }

    protected void l() {
    }

    protected void m(Result result) {
        l();
    }

    protected void n(Result result) {
    }

    protected void o() {
    }

    protected void p(Progress... progressArr) {
    }

    Result q(Result result) {
        i().obtainMessage(1, new e(this, result)).sendToTarget();
        return result;
    }

    void r(Result result) {
        if (this.f22704e.get()) {
            return;
        }
        q(result);
    }

    protected final void s(Progress... progressArr) {
        if (k()) {
            return;
        }
        i().obtainMessage(2, new e(this, progressArr)).sendToTarget();
    }
}
