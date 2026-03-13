package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.I;
import androidx.recyclerview.widget.J;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class w<T> implements I<T> {

    class a implements I.b<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f26934f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f26935g = 2;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f26936h = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f26937a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f26938b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f26939c = new RunnableC0222a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ I.b f26940d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.w$a$a, reason: collision with other inner class name */
        class RunnableC0222a implements Runnable {
            RunnableC0222a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVarA = a.this.f26937a.a();
                while (dVarA != null) {
                    int i7 = dVarA.f26958b;
                    if (i7 == 1) {
                        a.this.f26940d.c(dVarA.f26959c, dVarA.f26960d);
                    } else if (i7 == 2) {
                        a.this.f26940d.b(dVarA.f26959c, (J.a) dVarA.f26964h);
                    } else if (i7 != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + dVarA.f26958b);
                    } else {
                        a.this.f26940d.a(dVarA.f26959c, dVarA.f26960d);
                    }
                    dVarA = a.this.f26937a.a();
                }
            }
        }

        a(I.b bVar) {
            this.f26940d = bVar;
        }

        private void d(d dVar) {
            this.f26937a.c(dVar);
            this.f26938b.post(this.f26939c);
        }

        @Override // androidx.recyclerview.widget.I.b
        public void a(int i7, int i8) {
            d(d.a(3, i7, i8));
        }

        @Override // androidx.recyclerview.widget.I.b
        public void b(int i7, J.a<T> aVar) {
            d(d.c(2, i7, aVar));
        }

        @Override // androidx.recyclerview.widget.I.b
        public void c(int i7, int i8) {
            d(d.a(1, i7, i8));
        }
    }

    class b implements I.a<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f26943g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f26944h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f26945i = 3;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f26946j = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f26947a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f26948b = AsyncTask.THREAD_POOL_EXECUTOR;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AtomicBoolean f26949c = new AtomicBoolean(false);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Runnable f26950d = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ I.a f26951e;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    d dVarA = b.this.f26947a.a();
                    if (dVarA == null) {
                        b.this.f26949c.set(false);
                        return;
                    }
                    int i7 = dVarA.f26958b;
                    if (i7 == 1) {
                        b.this.f26947a.b(1);
                        b.this.f26951e.c(dVarA.f26959c);
                    } else if (i7 == 2) {
                        b.this.f26947a.b(2);
                        b.this.f26947a.b(3);
                        b.this.f26951e.a(dVarA.f26959c, dVarA.f26960d, dVarA.f26961e, dVarA.f26962f, dVarA.f26963g);
                    } else if (i7 == 3) {
                        b.this.f26951e.b(dVarA.f26959c, dVarA.f26960d);
                    } else if (i7 != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + dVarA.f26958b);
                    } else {
                        b.this.f26951e.d((J.a) dVarA.f26964h);
                    }
                }
            }
        }

        b(I.a aVar) {
            this.f26951e = aVar;
        }

        private void e() {
            if (this.f26949c.compareAndSet(false, true)) {
                this.f26948b.execute(this.f26950d);
            }
        }

        private void f(d dVar) {
            this.f26947a.c(dVar);
            e();
        }

        private void g(d dVar) {
            this.f26947a.d(dVar);
            e();
        }

        @Override // androidx.recyclerview.widget.I.a
        public void a(int i7, int i8, int i9, int i10, int i11) {
            g(d.b(2, i7, i8, i9, i10, i11, null));
        }

        @Override // androidx.recyclerview.widget.I.a
        public void b(int i7, int i8) {
            f(d.a(3, i7, i8));
        }

        @Override // androidx.recyclerview.widget.I.a
        public void c(int i7) {
            g(d.c(1, i7, null));
        }

        @Override // androidx.recyclerview.widget.I.a
        public void d(J.a<T> aVar) {
            f(d.c(4, 0, aVar));
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f26954a;

        c() {
        }

        synchronized d a() {
            d dVar = this.f26954a;
            if (dVar == null) {
                return null;
            }
            this.f26954a = dVar.f26957a;
            return dVar;
        }

        synchronized void b(int i7) {
            d dVar;
            while (true) {
                try {
                    dVar = this.f26954a;
                    if (dVar == null || dVar.f26958b != i7) {
                        break;
                    }
                    this.f26954a = dVar.f26957a;
                    dVar.d();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVar != null) {
                d dVar2 = dVar.f26957a;
                while (dVar2 != null) {
                    d dVar3 = dVar2.f26957a;
                    if (dVar2.f26958b == i7) {
                        dVar.f26957a = dVar3;
                        dVar2.d();
                    } else {
                        dVar = dVar2;
                    }
                    dVar2 = dVar3;
                }
            }
        }

        synchronized void c(d dVar) {
            d dVar2 = this.f26954a;
            if (dVar2 == null) {
                this.f26954a = dVar;
                return;
            }
            while (true) {
                d dVar3 = dVar2.f26957a;
                if (dVar3 == null) {
                    dVar2.f26957a = dVar;
                    return;
                }
                dVar2 = dVar3;
            }
        }

        synchronized void d(d dVar) {
            dVar.f26957a = this.f26954a;
            this.f26954a = dVar;
        }
    }

    static class d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static d f26955i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f26956j = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d f26957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f26960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f26961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f26962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f26963g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f26964h;

        d() {
        }

        static d a(int i7, int i8, int i9) {
            return b(i7, i8, i9, 0, 0, 0, null);
        }

        static d b(int i7, int i8, int i9, int i10, int i11, int i12, Object obj) {
            d dVar;
            synchronized (f26956j) {
                try {
                    dVar = f26955i;
                    if (dVar == null) {
                        dVar = new d();
                    } else {
                        f26955i = dVar.f26957a;
                        dVar.f26957a = null;
                    }
                    dVar.f26958b = i7;
                    dVar.f26959c = i8;
                    dVar.f26960d = i9;
                    dVar.f26961e = i10;
                    dVar.f26962f = i11;
                    dVar.f26963g = i12;
                    dVar.f26964h = obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dVar;
        }

        static d c(int i7, int i8, Object obj) {
            return b(i7, i8, 0, 0, 0, 0, obj);
        }

        void d() {
            this.f26957a = null;
            this.f26963g = 0;
            this.f26962f = 0;
            this.f26961e = 0;
            this.f26960d = 0;
            this.f26959c = 0;
            this.f26958b = 0;
            this.f26964h = null;
            synchronized (f26956j) {
                try {
                    d dVar = f26955i;
                    if (dVar != null) {
                        this.f26957a = dVar;
                    }
                    f26955i = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    w() {
    }

    @Override // androidx.recyclerview.widget.I
    public I.a<T> a(I.a<T> aVar) {
        return new b(aVar);
    }

    @Override // androidx.recyclerview.widget.I
    public I.b<T> b(I.b<T> bVar) {
        return new a(bVar);
    }
}
