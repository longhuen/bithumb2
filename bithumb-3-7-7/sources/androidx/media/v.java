package androidx.media;

import androidx.annotation.b0;
import androidx.media.w;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f23156f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23157g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f23158h = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f23162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f23163e;

    class a implements w.b {
        a() {
        }

        @Override // androidx.media.w.b
        public void a(int i7) {
            v.this.f(i7);
        }

        @Override // androidx.media.w.b
        public void b(int i7) {
            v.this.e(i7);
        }
    }

    public static abstract class b {
        public abstract void a(v vVar);
    }

    @b0({b0.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public v(int i7, int i8, int i9) {
        this.f23159a = i7;
        this.f23160b = i8;
        this.f23161c = i9;
    }

    public final int a() {
        return this.f23161c;
    }

    public final int b() {
        return this.f23160b;
    }

    public final int c() {
        return this.f23159a;
    }

    public Object d() {
        if (this.f23163e == null) {
            this.f23163e = w.a(this.f23159a, this.f23160b, this.f23161c, new a());
        }
        return this.f23163e;
    }

    public void e(int i7) {
    }

    public void f(int i7) {
    }

    public void g(b bVar) {
        this.f23162d = bVar;
    }

    public final void h(int i7) {
        this.f23161c = i7;
        Object objD = d();
        if (objD != null) {
            w.b(objD, i7);
        }
        b bVar = this.f23162d;
        if (bVar != null) {
            bVar.a(this);
        }
    }
}
