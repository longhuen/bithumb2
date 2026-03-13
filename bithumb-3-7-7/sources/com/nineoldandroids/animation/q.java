package com.nineoldandroids.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.nineoldandroids.animation.a;
import com.xshield.dc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class q extends com.nineoldandroids.animation.a {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final int f118187K = 1;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int f118188L = 2;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final int f118189M = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f118191v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f118192w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f118193x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f118194y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f118195z = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f118196b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f118202h;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    n[] f118213s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    HashMap<String, n> f118214t;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static ThreadLocal<f> f118177A = new ThreadLocal<>();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<q>> f118178B = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<q>> f118179C = new b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<q>> f118180D = new c();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<q>> f118181E = new d();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<q>> f118182F = new e();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Interpolator f118183G = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final p f118184H = new h();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final p f118185I = new com.nineoldandroids.animation.f();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f118190u = 10;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static long f118186J = f118190u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f118197c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f118198d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f118199e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f118200f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f118201g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f118203i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f118204j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f118205k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f118206l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f118207m = 300;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f118208n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f118209o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f118210p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Interpolator f118211q = f118183G;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList<g> f118212r = null;

    static class a extends ThreadLocal<ArrayList<q>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<q> initialValue() {
            return new ArrayList<>();
        }
    }

    static class b extends ThreadLocal<ArrayList<q>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<q> initialValue() {
            return new ArrayList<>();
        }
    }

    static class c extends ThreadLocal<ArrayList<q>> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<q> initialValue() {
            return new ArrayList<>();
        }
    }

    static class d extends ThreadLocal<ArrayList<q>> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<q> initialValue() {
            return new ArrayList<>();
        }
    }

    static class e extends ThreadLocal<ArrayList<q>> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<q> initialValue() {
            return new ArrayList<>();
        }
    }

    private static class f extends Handler {
        private f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z7;
            ArrayList arrayList = (ArrayList) q.f118178B.get();
            ArrayList arrayList2 = (ArrayList) q.f118180D.get();
            int i7 = message.what;
            if (i7 == 0) {
                ArrayList arrayList3 = (ArrayList) q.f118179C.get();
                z7 = arrayList.size() <= 0 && arrayList2.size() <= 0;
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        q qVar = (q) arrayList4.get(i8);
                        if (qVar.f118208n == 0) {
                            qVar.q0();
                        } else {
                            arrayList2.add(qVar);
                        }
                    }
                }
            } else if (i7 != 1) {
                return;
            } else {
                z7 = true;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) q.f118182F.get();
            ArrayList arrayList6 = (ArrayList) q.f118181E.get();
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                q qVar2 = (q) arrayList2.get(i9);
                if (qVar2.K(jCurrentAnimationTimeMillis)) {
                    arrayList5.add(qVar2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i10 = 0; i10 < size3; i10++) {
                    q qVar3 = (q) arrayList5.get(i10);
                    qVar3.q0();
                    qVar3.f118204j = true;
                    arrayList2.remove(qVar3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i11 = 0;
            while (i11 < size4) {
                q qVar4 = (q) arrayList.get(i11);
                if (qVar4.H(jCurrentAnimationTimeMillis)) {
                    arrayList6.add(qVar4);
                }
                if (arrayList.size() == size4) {
                    i11++;
                } else {
                    size4--;
                    arrayList6.remove(qVar4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                    ((q) arrayList6.get(i12)).L();
                }
                arrayList6.clear();
            }
            if (z7) {
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                sendEmptyMessageDelayed(1, Math.max(0L, q.f118186J - (AnimationUtils.currentAnimationTimeMillis() - jCurrentAnimationTimeMillis)));
            }
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    public interface g {
        void e(q qVar);
    }

    public static void I() {
        f118178B.get().clear();
        f118179C.get().clear();
        f118180D.get().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K(long j7) {
        if (!this.f118201g) {
            this.f118201g = true;
            this.f118202h = j7;
            return false;
        }
        long j8 = j7 - this.f118202h;
        long j9 = this.f118208n;
        if (j8 <= j9) {
            return false;
        }
        this.f118196b = j7 - (j8 - j9);
        this.f118203i = 1;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        ArrayList<a.InterfaceC0971a> arrayList;
        f118178B.get().remove(this);
        f118179C.get().remove(this);
        f118180D.get().remove(this);
        this.f118203i = 0;
        if (this.f118204j && (arrayList = this.f118065a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((a.InterfaceC0971a) arrayList2.get(i7)).d(this);
            }
        }
        this.f118204j = false;
        this.f118205k = false;
    }

    public static int P() {
        return f118178B.get().size();
    }

    public static long R() {
        return f118186J;
    }

    public static q X(float... fArr) {
        q qVar = new q();
        qVar.h0(fArr);
        return qVar;
    }

    public static q Y(int... iArr) {
        q qVar = new q();
        qVar.j0(iArr);
        return qVar;
    }

    public static q Z(p pVar, Object... objArr) {
        q qVar = new q();
        qVar.k0(objArr);
        qVar.g0(pVar);
        return qVar;
    }

    public static q a0(n... nVarArr) {
        q qVar = new q();
        qVar.n0(nVarArr);
        return qVar;
    }

    public static void i0(long j7) {
        f118186J = j7;
    }

    private void p0(boolean z7) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException(dc.m996(-61788302));
        }
        this.f118198d = z7;
        this.f118199e = 0;
        this.f118203i = 0;
        this.f118205k = true;
        this.f118201g = false;
        f118179C.get().add(this);
        if (this.f118208n == 0) {
            e0(Q());
            this.f118203i = 0;
            this.f118204j = true;
            ArrayList<a.InterfaceC0971a> arrayList = this.f118065a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((a.InterfaceC0971a) arrayList2.get(i7)).c(this);
                }
            }
        }
        f fVar = f118177A.get();
        if (fVar == null) {
            fVar = new f(null);
            f118177A.set(fVar);
        }
        fVar.sendEmptyMessage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        ArrayList<a.InterfaceC0971a> arrayList;
        W();
        f118178B.get().add(this);
        if (this.f118208n <= 0 || (arrayList = this.f118065a) == null) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((a.InterfaceC0971a) arrayList2.get(i7)).c(this);
        }
    }

    public void F(g gVar) {
        if (this.f118212r == null) {
            this.f118212r = new ArrayList<>();
        }
        this.f118212r.add(gVar);
    }

    void G(float f7) {
        float interpolation = this.f118211q.getInterpolation(f7);
        this.f118200f = interpolation;
        int length = this.f118213s.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f118213s[i7].a(interpolation);
        }
        ArrayList<g> arrayList = this.f118212r;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f118212r.get(i8).e(this);
            }
        }
    }

    boolean H(long j7) {
        boolean z7 = true;
        if (this.f118203i == 0) {
            this.f118203i = 1;
            long j8 = this.f118197c;
            if (j8 < 0) {
                this.f118196b = j7;
            } else {
                this.f118196b = j7 - j8;
                this.f118197c = -1L;
            }
        }
        int i7 = this.f118203i;
        if (i7 != 1 && i7 != 2) {
            return false;
        }
        long j9 = this.f118207m;
        float fMin = j9 > 0 ? (j7 - this.f118196b) / j9 : 1.0f;
        if (fMin >= 1.0f) {
            int i8 = this.f118199e;
            int i9 = this.f118209o;
            if (i8 < i9 || i9 == -1) {
                ArrayList<a.InterfaceC0971a> arrayList = this.f118065a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        this.f118065a.get(i10).b(this);
                    }
                }
                if (this.f118210p == 2) {
                    this.f118198d = !this.f118198d;
                }
                this.f118199e += (int) fMin;
                fMin %= 1.0f;
                this.f118196b += this.f118207m;
                z7 = false;
            } else {
                fMin = Math.min(fMin, 1.0f);
            }
        } else {
            z7 = false;
        }
        if (this.f118198d) {
            fMin = 1.0f - fMin;
        }
        G(fMin);
        return z7;
    }

    @Override // com.nineoldandroids.animation.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public q clone() {
        q qVar = (q) super.clone();
        ArrayList<g> arrayList = this.f118212r;
        if (arrayList != null) {
            qVar.f118212r = new ArrayList<>();
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                qVar.f118212r.add(arrayList.get(i7));
            }
        }
        qVar.f118197c = -1L;
        qVar.f118198d = false;
        qVar.f118199e = 0;
        qVar.f118206l = false;
        qVar.f118203i = 0;
        qVar.f118201g = false;
        n[] nVarArr = this.f118213s;
        if (nVarArr != null) {
            int length = nVarArr.length;
            qVar.f118213s = new n[length];
            qVar.f118214t = new HashMap<>(length);
            for (int i8 = 0; i8 < length; i8++) {
                n nVarClone = nVarArr[i8].clone();
                qVar.f118213s[i8] = nVarClone;
                qVar.f118214t.put(nVarClone.f(), nVarClone);
            }
        }
        return qVar;
    }

    public float M() {
        return this.f118200f;
    }

    public Object N() {
        n[] nVarArr = this.f118213s;
        if (nVarArr == null || nVarArr.length <= 0) {
            return null;
        }
        return nVarArr[0].c();
    }

    public Object O(String str) {
        n nVar = this.f118214t.get(str);
        if (nVar != null) {
            return nVar.c();
        }
        return null;
    }

    public long Q() {
        if (!this.f118206l || this.f118203i == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.f118196b;
    }

    public Interpolator S() {
        return this.f118211q;
    }

    public int T() {
        return this.f118209o;
    }

    public int U() {
        return this.f118210p;
    }

    public n[] V() {
        return this.f118213s;
    }

    void W() {
        if (this.f118206l) {
            return;
        }
        int length = this.f118213s.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f118213s[i7].g();
        }
        this.f118206l = true;
    }

    public void b0() {
        ArrayList<g> arrayList = this.f118212r;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.f118212r = null;
    }

    @Override // com.nineoldandroids.animation.a
    public void c() {
        if (!f118178B.get().contains(this) && !f118179C.get().contains(this)) {
            this.f118201g = false;
            q0();
        } else if (!this.f118206l) {
            W();
        }
        int i7 = this.f118209o;
        if (i7 <= 0 || (i7 & 1) != 1) {
            G(1.0f);
        } else {
            G(0.0f);
        }
        L();
    }

    public void c0(g gVar) {
        ArrayList<g> arrayList = this.f118212r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(gVar);
        if (this.f118212r.size() == 0) {
            this.f118212r = null;
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void cancel() {
        ArrayList<a.InterfaceC0971a> arrayList;
        if (this.f118203i != 0 || f118179C.get().contains(this) || f118180D.get().contains(this)) {
            if (this.f118204j && (arrayList = this.f118065a) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((a.InterfaceC0971a) it.next()).a(this);
                }
            }
            L();
        }
    }

    @Override // com.nineoldandroids.animation.a
    public long d() {
        return this.f118207m;
    }

    public void d0() {
        this.f118198d = !this.f118198d;
        if (this.f118203i != 1) {
            p0(true);
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f118196b = jCurrentAnimationTimeMillis - (this.f118207m - (jCurrentAnimationTimeMillis - this.f118196b));
    }

    public void e0(long j7) {
        W();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.f118203i != 1) {
            this.f118197c = j7;
            this.f118203i = 2;
        }
        this.f118196b = jCurrentAnimationTimeMillis - j7;
        H(jCurrentAnimationTimeMillis);
    }

    @Override // com.nineoldandroids.animation.a
    public long f() {
        return this.f118208n;
    }

    @Override // com.nineoldandroids.animation.a
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public q k(long j7) {
        if (j7 >= 0) {
            this.f118207m = j7;
            return this;
        }
        throw new IllegalArgumentException(dc.m998(2051878967) + j7);
    }

    @Override // com.nineoldandroids.animation.a
    public boolean g() {
        return this.f118203i == 1 || this.f118204j;
    }

    public void g0(p pVar) {
        n[] nVarArr;
        if (pVar == null || (nVarArr = this.f118213s) == null || nVarArr.length <= 0) {
            return;
        }
        nVarArr[0].q(pVar);
    }

    @Override // com.nineoldandroids.animation.a
    public boolean h() {
        return this.f118205k;
    }

    public void h0(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        n[] nVarArr = this.f118213s;
        if (nVarArr == null || nVarArr.length == 0) {
            n0(n.i("", fArr));
        } else {
            nVarArr[0].r(fArr);
        }
        this.f118206l = false;
    }

    public void j0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        n[] nVarArr = this.f118213s;
        if (nVarArr == null || nVarArr.length == 0) {
            n0(n.k("", iArr));
        } else {
            nVarArr[0].s(iArr);
        }
        this.f118206l = false;
    }

    public void k0(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        n[] nVarArr = this.f118213s;
        if (nVarArr == null || nVarArr.length == 0) {
            n0(n.o("", null, objArr));
        } else {
            nVarArr[0].u(objArr);
        }
        this.f118206l = false;
    }

    @Override // com.nineoldandroids.animation.a
    public void l(Interpolator interpolator) {
        if (interpolator != null) {
            this.f118211q = interpolator;
        } else {
            this.f118211q = new LinearInterpolator();
        }
    }

    public void l0(int i7) {
        this.f118209o = i7;
    }

    @Override // com.nineoldandroids.animation.a
    public void m(long j7) {
        this.f118208n = j7;
    }

    public void m0(int i7) {
        this.f118210p = i7;
    }

    public void n0(n... nVarArr) {
        int length = nVarArr.length;
        this.f118213s = nVarArr;
        this.f118214t = new HashMap<>(length);
        for (n nVar : nVarArr) {
            this.f118214t.put(nVar.f(), nVar);
        }
        this.f118206l = false;
    }

    @Override // com.nineoldandroids.animation.a
    public void q() {
        p0(false);
    }

    public String toString() {
        String str = dc.m997(-719835491) + Integer.toHexString(hashCode());
        if (this.f118213s != null) {
            for (int i7 = 0; i7 < this.f118213s.length; i7++) {
                str = str + dc.m998(2051880191) + this.f118213s[i7].toString();
            }
        }
        return str;
    }
}
