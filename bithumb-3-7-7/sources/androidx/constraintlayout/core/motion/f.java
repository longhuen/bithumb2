package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.motion.utils.w;
import androidx.constraintlayout.core.motion.utils.z;
import androidx.constraintlayout.core.state.i;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class f implements w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f12261A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f12262B = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int f12263C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f12264D = -1;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f12265E = -2;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f12266F = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f12267G = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f12268m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f12269n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f12270o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f12271p = -2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f12272q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f12273r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f12274s = -3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f12275t = -4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f12276u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f12277v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f12278w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f12279x = 3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f12280y = 4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f12281z = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    i f12282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f12283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b f12284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f12285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f12286l;

    public static class a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f12287n = -2;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f12288o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f12289p = -3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12290a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12291b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12292c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12293d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12294e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f12295f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12296g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f12297h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f12298i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f12299j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f12300k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f12301l = -3;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f12302m = -1;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12303a = 4;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12304b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12305c = 1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12306d = Float.NaN;
    }

    public f() {
        this.f12282h = new i();
        this.f12283i = new a();
        this.f12284j = new b();
    }

    public float A(int i7) {
        switch (i7) {
            case 303:
                return this.f12282h.f13130p;
            case 304:
                return this.f12282h.f13125k;
            case 305:
                return this.f12282h.f13126l;
            case 306:
                return this.f12282h.f13127m;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.f12282h.f13122h;
            case 309:
                return this.f12282h.f13123i;
            case 310:
                return this.f12282h.f13124j;
            case 311:
                return this.f12282h.f13128n;
            case 312:
                return this.f12282h.f13129o;
            case 313:
                return this.f12282h.f13120f;
            case 314:
                return this.f12282h.f13121g;
            case 315:
                return this.f12285k;
            case w.a.f12765p /* 316 */:
                return this.f12286l;
        }
    }

    public int B() {
        return this.f12284j.f12303a;
    }

    public i C() {
        return this.f12282h;
    }

    public int D() {
        i iVar = this.f12282h;
        return iVar.f13118d - iVar.f13116b;
    }

    public int E() {
        return this.f12282h.f13116b;
    }

    public int F() {
        return this.f12282h.f13117c;
    }

    public void G(int i7, int i8, int i9, int i10) {
        H(i7, i8, i9, i10);
    }

    public void H(int i7, int i8, int i9, int i10) {
        if (this.f12282h == null) {
            this.f12282h = new i((androidx.constraintlayout.core.widgets.e) null);
        }
        i iVar = this.f12282h;
        iVar.f13117c = i8;
        iVar.f13116b = i7;
        iVar.f13118d = i9;
        iVar.f13119e = i10;
    }

    public void I(String str, int i7, float f7) {
        this.f12282h.t(str, i7, f7);
    }

    public void J(String str, int i7, int i8) {
        this.f12282h.u(str, i7, i8);
    }

    public void K(String str, int i7, String str2) {
        this.f12282h.v(str, i7, str2);
    }

    public void L(String str, int i7, boolean z7) {
        this.f12282h.w(str, i7, z7);
    }

    public void M(float f7) {
        this.f12282h.f13120f = f7;
    }

    public void N(float f7) {
        this.f12282h.f13121g = f7;
    }

    public void O(float f7) {
        this.f12282h.f13122h = f7;
    }

    public void P(float f7) {
        this.f12282h.f13123i = f7;
    }

    public void Q(float f7) {
        this.f12282h.f13124j = f7;
    }

    public void R(float f7) {
        this.f12282h.f13128n = f7;
    }

    public void S(float f7) {
        this.f12282h.f13129o = f7;
    }

    public void T(float f7) {
        this.f12282h.f13125k = f7;
    }

    public void U(float f7) {
        this.f12282h.f13126l = f7;
    }

    public void V(float f7) {
        this.f12282h.f13127m = f7;
    }

    public boolean W(int i7, float f7) {
        switch (i7) {
            case 303:
                this.f12282h.f13130p = f7;
                return true;
            case 304:
                this.f12282h.f13125k = f7;
                return true;
            case 305:
                this.f12282h.f13126l = f7;
                return true;
            case 306:
                this.f12282h.f13127m = f7;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.f12282h.f13122h = f7;
                return true;
            case 309:
                this.f12282h.f13123i = f7;
                return true;
            case 310:
                this.f12282h.f13124j = f7;
                return true;
            case 311:
                this.f12282h.f13128n = f7;
                return true;
            case 312:
                this.f12282h.f13129o = f7;
                return true;
            case 313:
                this.f12282h.f13120f = f7;
                return true;
            case 314:
                this.f12282h.f13121g = f7;
                return true;
            case 315:
                this.f12285k = f7;
                return true;
            case w.a.f12765p /* 316 */:
                this.f12286l = f7;
                return true;
        }
    }

    public boolean X(int i7, float f7) {
        switch (i7) {
            case 600:
                this.f12283i.f12295f = f7;
                return true;
            case 601:
                this.f12283i.f12297h = f7;
                return true;
            case w.d.f12853q /* 602 */:
                this.f12283i.f12298i = f7;
                return true;
            default:
                return false;
        }
    }

    public boolean Y(int i7, int i8) {
        switch (i7) {
            case w.d.f12856t /* 605 */:
                this.f12283i.f12290a = i8;
                return true;
            case w.d.f12857u /* 606 */:
                this.f12283i.f12291b = i8;
                return true;
            case w.d.f12858v /* 607 */:
                this.f12283i.f12293d = i8;
                return true;
            case w.d.f12859w /* 608 */:
                this.f12283i.f12294e = i8;
                return true;
            case w.d.f12860x /* 609 */:
                this.f12283i.f12296g = i8;
                return true;
            case w.d.f12861y /* 610 */:
                this.f12283i.f12299j = i8;
                return true;
            case w.d.f12862z /* 611 */:
                this.f12283i.f12301l = i8;
                return true;
            case w.d.f12836A /* 612 */:
                this.f12283i.f12302m = i8;
                return true;
            default:
                return false;
        }
    }

    public boolean Z(int i7, String str) {
        if (i7 == 603) {
            this.f12283i.f12292c = str;
            return true;
        }
        if (i7 != 604) {
            return false;
        }
        this.f12283i.f12300k = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.w
    public boolean a(int i7, int i8) {
        return W(i7, i8);
    }

    public void a0(int i7) {
        this.f12284j.f12303a = i7;
    }

    @Override // androidx.constraintlayout.core.motion.utils.w
    public boolean b(int i7, float f7) {
        if (W(i7, f7)) {
            return true;
        }
        return X(i7, f7);
    }

    @Override // androidx.constraintlayout.core.motion.utils.w
    public boolean c(int i7, boolean z7) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.w
    public int d(String str) {
        int iA = v.a(str);
        return iA != -1 ? iA : z.a(str);
    }

    @Override // androidx.constraintlayout.core.motion.utils.w
    public boolean e(int i7, String str) {
        return Z(i7, str);
    }

    public f f(int i7) {
        return null;
    }

    public float g() {
        return this.f12284j.f12305c;
    }

    public int h() {
        return this.f12282h.f13119e;
    }

    public androidx.constraintlayout.core.motion.b i(String str) {
        return this.f12282h.g(str);
    }

    public Set<String> j() {
        return this.f12282h.h();
    }

    public int k() {
        i iVar = this.f12282h;
        return iVar.f13119e - iVar.f13117c;
    }

    public int l() {
        return this.f12282h.f13116b;
    }

    public String m() {
        return getClass().getSimpleName();
    }

    public f n() {
        return null;
    }

    public float o() {
        return this.f12282h.f13120f;
    }

    public float p() {
        return this.f12282h.f13121g;
    }

    public int q() {
        return this.f12282h.f13118d;
    }

    public float r() {
        return this.f12282h.f13122h;
    }

    public float s() {
        return this.f12282h.f13123i;
    }

    public float t() {
        return this.f12282h.f13124j;
    }

    public String toString() {
        return this.f12282h.f13116b + ", " + this.f12282h.f13117c + ", " + this.f12282h.f13118d + ", " + this.f12282h.f13119e;
    }

    public float u() {
        return this.f12282h.f13128n;
    }

    public float v() {
        return this.f12282h.f13129o;
    }

    public int w() {
        return this.f12282h.f13117c;
    }

    public float x() {
        return this.f12282h.f13125k;
    }

    public float y() {
        return this.f12282h.f13126l;
    }

    public float z() {
        return this.f12282h.f13127m;
    }

    public f(i iVar) {
        this.f12282h = new i();
        this.f12283i = new a();
        this.f12284j = new b();
        this.f12282h = iVar;
    }
}
