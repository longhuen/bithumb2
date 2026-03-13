package com.nineoldandroids.animation;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118138a = new f("alpha");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118139b = new g("pivotX");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118140c = new h("pivotY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118141d = new i("translationX");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118142e = new j("translationY");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118143f = new k(androidx.constraintlayout.motion.widget.f.f13790i);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118144g = new l("rotationX");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118145h = new C0973m("rotationY");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118146i = new n("scaleX");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118147j = new a("scaleY");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Integer> f118148k = new b("scrollX");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Integer> f118149l = new c("scrollY");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118150m = new d("x");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static com.nineoldandroids.util.c<View, Float> f118151n = new e("y");

    static class a extends com.nineoldandroids.util.a<View> {
        a(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).i());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).z(f7);
        }
    }

    static class b extends com.nineoldandroids.util.b<View> {
        b(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer a(View view) {
            return Integer.valueOf(com.nineoldandroids.view.animation.a.J(view).j());
        }

        @Override // com.nineoldandroids.util.b
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, int i7) {
            com.nineoldandroids.view.animation.a.J(view).A(i7);
        }
    }

    static class c extends com.nineoldandroids.util.b<View> {
        c(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer a(View view) {
            return Integer.valueOf(com.nineoldandroids.view.animation.a.J(view).k());
        }

        @Override // com.nineoldandroids.util.b
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, int i7) {
            com.nineoldandroids.view.animation.a.J(view).D(i7);
        }
    }

    static class d extends com.nineoldandroids.util.a<View> {
        d(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).n());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).G(f7);
        }
    }

    static class e extends com.nineoldandroids.util.a<View> {
        e(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).o());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).H(f7);
        }
    }

    static class f extends com.nineoldandroids.util.a<View> {
        f(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).b());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).r(f7);
        }
    }

    static class g extends com.nineoldandroids.util.a<View> {
        g(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).c());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).s(f7);
        }
    }

    static class h extends com.nineoldandroids.util.a<View> {
        h(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).d());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).t(f7);
        }
    }

    static class i extends com.nineoldandroids.util.a<View> {
        i(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).l());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).E(f7);
        }
    }

    static class j extends com.nineoldandroids.util.a<View> {
        j(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).m());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).F(f7);
        }
    }

    static class k extends com.nineoldandroids.util.a<View> {
        k(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).e());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).u(f7);
        }
    }

    static class l extends com.nineoldandroids.util.a<View> {
        l(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).f());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).v(f7);
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.m$m, reason: collision with other inner class name */
    static class C0973m extends com.nineoldandroids.util.a<View> {
        C0973m(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).g());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).w(f7);
        }
    }

    static class n extends com.nineoldandroids.util.a<View> {
        n(String str) {
            super(str);
        }

        @Override // com.nineoldandroids.util.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float a(View view) {
            return Float.valueOf(com.nineoldandroids.view.animation.a.J(view).h());
        }

        @Override // com.nineoldandroids.util.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(View view, float f7) {
            com.nineoldandroids.view.animation.a.J(view).x(f7);
        }
    }

    private m() {
    }
}
