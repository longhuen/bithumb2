package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f26093c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f26094d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f26095e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f26096f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f26097g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f26098h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f26099i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f26100j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f26101k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f26102l = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f26103m = 64;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f26104n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f26105o = 256;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f26106p = 512;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f26107q = 1024;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f26108r = 12;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f26109s = 4096;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f26110t = 8192;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f26111u = 16384;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f26112v = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f26113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f26114b = new a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26115a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26119e;

        a() {
        }

        void a(int i7) {
            this.f26115a = i7 | this.f26115a;
        }

        boolean b() {
            int i7 = this.f26115a;
            if ((i7 & 7) != 0 && (i7 & c(this.f26118d, this.f26116b)) == 0) {
                return false;
            }
            int i8 = this.f26115a;
            if ((i8 & 112) != 0 && (i8 & (c(this.f26118d, this.f26117c) << 4)) == 0) {
                return false;
            }
            int i9 = this.f26115a;
            if ((i9 & 1792) != 0 && (i9 & (c(this.f26119e, this.f26116b) << 8)) == 0) {
                return false;
            }
            int i10 = this.f26115a;
            return (i10 & 28672) == 0 || (i10 & (c(this.f26119e, this.f26117c) << 12)) != 0;
        }

        int c(int i7, int i8) {
            if (i7 > i8) {
                return 1;
            }
            return i7 == i8 ? 2 : 4;
        }

        void d() {
            this.f26115a = 0;
        }

        void e(int i7, int i8, int i9, int i10) {
            this.f26116b = i7;
            this.f26117c = i8;
            this.f26118d = i9;
            this.f26119e = i10;
        }
    }

    interface b {
        View a(int i7);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    K(b bVar) {
        this.f26113a = bVar;
    }

    View a(int i7, int i8, int i9, int i10) {
        int iC = this.f26113a.c();
        int iD = this.f26113a.d();
        int i11 = i8 > i7 ? 1 : -1;
        View view = null;
        while (i7 != i8) {
            View viewA = this.f26113a.a(i7);
            this.f26114b.e(iC, iD, this.f26113a.b(viewA), this.f26113a.e(viewA));
            if (i9 != 0) {
                this.f26114b.d();
                this.f26114b.a(i9);
                if (this.f26114b.b()) {
                    return viewA;
                }
            }
            if (i10 != 0) {
                this.f26114b.d();
                this.f26114b.a(i10);
                if (this.f26114b.b()) {
                    view = viewA;
                }
            }
            i7 += i11;
        }
        return view;
    }

    boolean b(View view, int i7) {
        this.f26114b.e(this.f26113a.c(), this.f26113a.d(), this.f26113a.b(view), this.f26113a.e(view));
        if (i7 == 0) {
            return false;
        }
        this.f26114b.d();
        this.f26114b.a(i7);
        return this.f26114b.b();
    }
}
