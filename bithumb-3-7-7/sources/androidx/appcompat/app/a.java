package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import androidx.annotation.InterfaceC1521v;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import androidx.annotation.b0;
import androidx.annotation.f0;
import androidx.appcompat.view.b;
import androidx.fragment.app.H;
import e.C6934a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final int f8322a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final int f8323b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f8324c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8325d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8326e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8327f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f8328g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f8329h = 16;

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0071a {
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public interface d {
        void a(boolean z7);
    }

    @Deprecated
    public interface e {
        boolean a(int i7, long j7);
    }

    @Deprecated
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f8331a = -1;

        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract int d();

        public abstract Object e();

        public abstract CharSequence f();

        public abstract void g();

        public abstract f h(@f0 int i7);

        public abstract f i(CharSequence charSequence);

        public abstract f j(int i7);

        public abstract f k(View view);

        public abstract f l(@InterfaceC1521v int i7);

        public abstract f m(Drawable drawable);

        public abstract f n(g gVar);

        public abstract f o(Object obj);

        public abstract f p(int i7);

        public abstract f q(CharSequence charSequence);
    }

    @Deprecated
    public interface g {
        void a(f fVar, H h7);

        void b(f fVar, H h7);

        void c(f fVar, H h7);
    }

    public Context A() {
        return null;
    }

    public abstract void A0(CharSequence charSequence);

    @P
    public abstract CharSequence B();

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public void B0(CharSequence charSequence) {
    }

    public abstract void C();

    public abstract void C0();

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean D() {
        return false;
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public androidx.appcompat.view.b D0(b.a aVar) {
        return null;
    }

    public boolean E() {
        return false;
    }

    public abstract boolean F();

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean G() {
        return false;
    }

    @Deprecated
    public abstract f H();

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public void I(Configuration configuration) {
    }

    void J() {
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean K(int i7, KeyEvent keyEvent) {
        return false;
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean L(KeyEvent keyEvent) {
        return false;
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean M() {
        return false;
    }

    @Deprecated
    public abstract void N();

    public abstract void O(d dVar);

    @Deprecated
    public abstract void P(f fVar);

    @Deprecated
    public abstract void Q(int i7);

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    boolean R() {
        return false;
    }

    @Deprecated
    public abstract void S(f fVar);

    public abstract void T(@P Drawable drawable);

    public abstract void U(int i7);

    public abstract void V(View view);

    public abstract void W(View view, b bVar);

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public void X(boolean z7) {
    }

    public abstract void Y(boolean z7);

    public abstract void Z(int i7);

    public abstract void a0(int i7, int i8);

    public abstract void b0(boolean z7);

    public abstract void c0(boolean z7);

    public abstract void d0(boolean z7);

    public abstract void e0(boolean z7);

    public void f0(float f7) {
        if (f7 != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public abstract void g(d dVar);

    public void g0(int i7) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    @Deprecated
    public abstract void h(f fVar);

    public void h0(boolean z7) {
        if (z7) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    @Deprecated
    public abstract void i(f fVar, int i7);

    public void i0(@f0 int i7) {
    }

    @Deprecated
    public abstract void j(f fVar, int i7, boolean z7);

    public void j0(@P CharSequence charSequence) {
    }

    @Deprecated
    public abstract void k(f fVar, boolean z7);

    public void k0(@InterfaceC1521v int i7) {
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean l() {
        return false;
    }

    public void l0(@P Drawable drawable) {
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean m() {
        return false;
    }

    public void m0(boolean z7) {
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public void n(boolean z7) {
    }

    public abstract void n0(@InterfaceC1521v int i7);

    public abstract View o();

    public abstract void o0(Drawable drawable);

    public abstract int p();

    @Deprecated
    public abstract void p0(SpinnerAdapter spinnerAdapter, e eVar);

    public float q() {
        return 0.0f;
    }

    public abstract void q0(@InterfaceC1521v int i7);

    public abstract int r();

    public abstract void r0(Drawable drawable);

    public int s() {
        return 0;
    }

    @Deprecated
    public abstract void s0(int i7);

    @Deprecated
    public abstract int t();

    @Deprecated
    public abstract void t0(int i7);

    @Deprecated
    public abstract int u();

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public void u0(boolean z7) {
    }

    @Deprecated
    public abstract int v();

    public void v0(Drawable drawable) {
    }

    @P
    @Deprecated
    public abstract f w();

    public void w0(Drawable drawable) {
    }

    @P
    public abstract CharSequence x();

    public abstract void x0(int i7);

    @Deprecated
    public abstract f y(int i7);

    public abstract void y0(CharSequence charSequence);

    @Deprecated
    public abstract int z();

    public abstract void z0(@f0 int i7);

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8330a;

        public b(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8330a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6934a.m.f130030E);
            this.f8330a = typedArrayObtainStyledAttributes.getInt(C6934a.m.f130038F, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b(int i7, int i8) {
            super(i7, i8);
            this.f8330a = 8388627;
        }

        public b(int i7, int i8, int i9) {
            super(i7, i8);
            this.f8330a = i9;
        }

        public b(int i7) {
            this(-2, -1, i7);
        }

        public b(b bVar) {
            super((ViewGroup.MarginLayoutParams) bVar);
            this.f8330a = 0;
            this.f8330a = bVar.f8330a;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8330a = 0;
        }
    }
}
