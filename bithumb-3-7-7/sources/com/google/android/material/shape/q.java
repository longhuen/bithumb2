package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f99226j = 270.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final float f99227k = 180.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f99228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f99229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f99230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f99231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f99232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f99233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<g> f99234g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<i> f99235h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f99236i;

    class a extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f99237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f99238c;

        a(List list, Matrix matrix) {
            this.f99237b = list;
            this.f99238c = matrix;
        }

        @Override // com.google.android.material.shape.q.i
        public void a(Matrix matrix, com.google.android.material.shadow.b bVar, int i7, Canvas canvas) {
            Iterator it = this.f99237b.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(this.f99238c, bVar, i7, canvas);
            }
        }
    }

    static class b extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f99240b;

        public b(d dVar) {
            this.f99240b = dVar;
        }

        @Override // com.google.android.material.shape.q.i
        public void a(Matrix matrix, @NonNull com.google.android.material.shadow.b bVar, int i7, @NonNull Canvas canvas) {
            bVar.a(canvas, matrix, new RectF(this.f99240b.k(), this.f99240b.o(), this.f99240b.l(), this.f99240b.j()), i7, this.f99240b.m(), this.f99240b.n());
        }
    }

    static class c extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f99241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f99242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f99243d;

        public c(f fVar, float f7, float f8) {
            this.f99241b = fVar;
            this.f99242c = f7;
            this.f99243d = f8;
        }

        @Override // com.google.android.material.shape.q.i
        public void a(Matrix matrix, @NonNull com.google.android.material.shadow.b bVar, int i7, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f99241b.f99258c - this.f99243d, this.f99241b.f99257b - this.f99242c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f99242c, this.f99243d);
            matrix2.preRotate(c());
            bVar.b(canvas, matrix2, rectF, i7);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f99241b.f99258c - this.f99243d) / (this.f99241b.f99257b - this.f99242c)));
        }
    }

    public static class d extends g {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f99244h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f99245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f99246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f99247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f99248e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f99249f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f99250g;

        public d(float f7, float f8, float f9, float f10) {
            q(f7);
            u(f8);
            r(f9);
            p(f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f99248e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f99245b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f99247d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f99249f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f99250g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f99246c;
        }

        private void p(float f7) {
            this.f99248e = f7;
        }

        private void q(float f7) {
            this.f99245b = f7;
        }

        private void r(float f7) {
            this.f99247d = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f7) {
            this.f99249f = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f7) {
            this.f99250g = f7;
        }

        private void u(float f7) {
            this.f99246c = f7;
        }

        @Override // com.google.android.material.shape.q.g
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f99259a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f99244h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f99251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f99252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f99253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f99254e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f99255f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f99256g;

        public e(float f7, float f8, float f9, float f10, float f11, float f12) {
            h(f7);
            j(f8);
            i(f9);
            k(f10);
            l(f11);
            m(f12);
        }

        private float b() {
            return this.f99251b;
        }

        private float c() {
            return this.f99253d;
        }

        private float d() {
            return this.f99252c;
        }

        private float e() {
            return this.f99252c;
        }

        private float f() {
            return this.f99255f;
        }

        private float g() {
            return this.f99256g;
        }

        private void h(float f7) {
            this.f99251b = f7;
        }

        private void i(float f7) {
            this.f99253d = f7;
        }

        private void j(float f7) {
            this.f99252c = f7;
        }

        private void k(float f7) {
            this.f99254e = f7;
        }

        private void l(float f7) {
            this.f99255f = f7;
        }

        private void m(float f7) {
            this.f99256g = f7;
        }

        @Override // com.google.android.material.shape.q.g
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f99259a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f99251b, this.f99252c, this.f99253d, this.f99254e, this.f99255f, this.f99256g);
            path.transform(matrix);
        }
    }

    public static class f extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f99257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f99258c;

        @Override // com.google.android.material.shape.q.g
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f99259a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f99257b, this.f99258c);
            path.transform(matrix);
        }
    }

    public static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f99259a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static class h extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f99260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f99261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f99262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f99263e;

        private float f() {
            return this.f99260b;
        }

        private float g() {
            return this.f99261c;
        }

        private float h() {
            return this.f99262d;
        }

        private float i() {
            return this.f99263e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(float f7) {
            this.f99260b = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(float f7) {
            this.f99261c = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(float f7) {
            this.f99262d = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(float f7) {
            this.f99263e = f7;
        }

        @Override // com.google.android.material.shape.q.g
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f99259a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(f(), g(), h(), i());
            path.transform(matrix);
        }
    }

    static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Matrix f99264a = new Matrix();

        i() {
        }

        public abstract void a(Matrix matrix, com.google.android.material.shadow.b bVar, int i7, Canvas canvas);

        public final void b(com.google.android.material.shadow.b bVar, int i7, Canvas canvas) {
            a(f99264a, bVar, i7, canvas);
        }
    }

    public q() {
        p(0.0f, 0.0f);
    }

    private void b(float f7) {
        if (h() == f7) {
            return;
        }
        float fH = ((f7 - h()) + 360.0f) % 360.0f;
        if (fH > f99227k) {
            return;
        }
        d dVar = new d(j(), k(), j(), k());
        dVar.s(h());
        dVar.t(fH);
        this.f99235h.add(new b(dVar));
        r(f7);
    }

    private void c(i iVar, float f7, float f8) {
        b(f7);
        this.f99235h.add(iVar);
        r(f8);
    }

    private float h() {
        return this.f99232e;
    }

    private float i() {
        return this.f99233f;
    }

    private void r(float f7) {
        this.f99232e = f7;
    }

    private void s(float f7) {
        this.f99233f = f7;
    }

    private void t(float f7) {
        this.f99230c = f7;
    }

    private void u(float f7) {
        this.f99231d = f7;
    }

    private void v(float f7) {
        this.f99228a = f7;
    }

    private void w(float f7) {
        this.f99229b = f7;
    }

    public void a(float f7, float f8, float f9, float f10, float f11, float f12) {
        d dVar = new d(f7, f8, f9, f10);
        dVar.s(f11);
        dVar.t(f12);
        this.f99234g.add(dVar);
        b bVar = new b(dVar);
        float f13 = f11 + f12;
        boolean z7 = f12 < 0.0f;
        if (z7) {
            f11 = (f11 + f99227k) % 360.0f;
        }
        c(bVar, f11, z7 ? (f99227k + f13) % 360.0f : f13);
        double d7 = f13;
        t(((f7 + f9) * 0.5f) + (((f9 - f7) / 2.0f) * ((float) Math.cos(Math.toRadians(d7)))));
        u(((f8 + f10) * 0.5f) + (((f10 - f8) / 2.0f) * ((float) Math.sin(Math.toRadians(d7)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f99234g.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f99234g.get(i7).a(matrix, path);
        }
    }

    boolean e() {
        return this.f99236i;
    }

    @NonNull
    i f(Matrix matrix) {
        b(i());
        return new a(new ArrayList(this.f99235h), new Matrix(matrix));
    }

    @W(21)
    public void g(float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f99234g.add(new e(f7, f8, f9, f10, f11, f12));
        this.f99236i = true;
        t(f11);
        u(f12);
    }

    float j() {
        return this.f99230c;
    }

    float k() {
        return this.f99231d;
    }

    float l() {
        return this.f99228a;
    }

    float m() {
        return this.f99229b;
    }

    public void n(float f7, float f8) {
        f fVar = new f();
        fVar.f99257b = f7;
        fVar.f99258c = f8;
        this.f99234g.add(fVar);
        c cVar = new c(fVar, j(), k());
        c(cVar, cVar.c() + f99226j, cVar.c() + f99226j);
        t(f7);
        u(f8);
    }

    @W(21)
    public void o(float f7, float f8, float f9, float f10) {
        h hVar = new h();
        hVar.j(f7);
        hVar.k(f8);
        hVar.l(f9);
        hVar.m(f10);
        this.f99234g.add(hVar);
        this.f99236i = true;
        t(f9);
        u(f10);
    }

    public void p(float f7, float f8) {
        q(f7, f8, f99226j, 0.0f);
    }

    public void q(float f7, float f8, float f9, float f10) {
        v(f7);
        w(f8);
        t(f7);
        u(f8);
        r(f9);
        s((f9 + f10) % 360.0f);
        this.f99234g.clear();
        this.f99235h.clear();
        this.f99236i = false;
    }

    public q(float f7, float f8) {
        p(f7, f8);
    }
}
