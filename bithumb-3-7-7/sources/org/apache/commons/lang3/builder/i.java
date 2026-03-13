package org.apache.commons.lang3.builder;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.lang3.k;
import org.apache.commons.lang3.o;
import org.apache.commons.lang3.u;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i implements Serializable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f150935u = -2587890625525655916L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f150941a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f150942b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f150943c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f150944d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f150945e = "[";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f150946f = "]";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f150947g = "=";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f150948h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f150949i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f150950j = ",";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f150951k = "{";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f150952l = ",";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f150953m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f150954n = "}";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f150955o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f150956p = "<null>";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f150957q = "<size=";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f150958r = ">";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f150959s = "<";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f150960t = ">";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i f150936v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final i f150937w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i f150938x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final i f150939y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final i f150940z = new e();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ThreadLocal<WeakHashMap<Object, Object>> f150934A = new ThreadLocal<>();

    private static final class a extends i {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final long f150961B = 1;

        a() {
        }

        private Object h1() {
            return i.f150936v;
        }
    }

    private static final class b extends i {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final long f150962B = 1;

        b() {
            R0("[");
            StringBuilder sb = new StringBuilder();
            String str = u.f151283L;
            sb.append(str);
            sb.append("  ");
            U0(sb.toString());
            W0(true);
            Q0(str + "]");
        }

        private Object h1() {
            return i.f150937w;
        }
    }

    private static final class c extends i {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final long f150963B = 1;

        c() {
            d1(false);
        }

        private Object h1() {
            return i.f150938x;
        }
    }

    private static final class d extends i {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final long f150964B = 1;

        d() {
            f1(true);
            e1(false);
        }

        private Object h1() {
            return i.f150939y;
        }
    }

    private static final class e extends i {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final long f150965B = 1;

        e() {
            c1(false);
            e1(false);
            d1(false);
            R0("");
            Q0("");
        }

        private Object h1() {
            return i.f150940z;
        }
    }

    protected i() {
    }

    static boolean E0(Object obj) {
        Map<Object, Object> mapT0 = t0();
        return mapT0 != null && mapT0.containsKey(obj);
    }

    static void K0(Object obj) {
        if (obj != null) {
            if (t0() == null) {
                f150934A.set(new WeakHashMap<>());
            }
            t0().put(obj, null);
        }
    }

    static void g1(Object obj) {
        Map<Object, Object> mapT0;
        if (obj == null || (mapT0 = t0()) == null) {
            return;
        }
        mapT0.remove(obj);
        if (mapT0.isEmpty()) {
            f150934A.remove();
        }
    }

    static Map<Object, Object> t0() {
        return f150934A.get();
    }

    protected void A(StringBuffer stringBuffer, String str, int i7) {
        stringBuffer.append(i7);
    }

    protected boolean A0() {
        return this.f150955o;
    }

    protected void B(StringBuffer stringBuffer, String str, long j7) {
        stringBuffer.append(j7);
    }

    protected boolean B0() {
        return this.f150949i;
    }

    protected void C(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(obj);
    }

    protected boolean C0() {
        return this.f150948h;
    }

    protected void D(StringBuffer stringBuffer, String str, Collection<?> collection) {
        stringBuffer.append(collection);
    }

    protected boolean D0(Boolean bool) {
        return bool == null ? this.f150955o : bool.booleanValue();
    }

    protected void E(StringBuffer stringBuffer, String str, Map<?, ?> map) {
        stringBuffer.append(map);
    }

    protected void F(StringBuffer stringBuffer, String str, short s7) {
        stringBuffer.append((int) s7);
    }

    protected boolean F0() {
        return this.f150942b;
    }

    protected void G(StringBuffer stringBuffer, String str, boolean z7) {
        stringBuffer.append(z7);
    }

    protected boolean G0() {
        return this.f150941a;
    }

    protected void H(StringBuffer stringBuffer, String str, byte[] bArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            w(stringBuffer, str, bArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected boolean H0() {
        return this.f150944d;
    }

    protected void I(StringBuffer stringBuffer, String str, char[] cArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < cArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            x(stringBuffer, str, cArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected boolean I0() {
        return this.f150943c;
    }

    protected void J(StringBuffer stringBuffer, String str, double[] dArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < dArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            y(stringBuffer, str, dArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected void J0(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(this.f150951k);
        int length = Array.getLength(obj);
        for (int i7 = 0; i7 < length; i7++) {
            Object obj2 = Array.get(obj, i7);
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            if (obj2 == null) {
                W(stringBuffer, str);
            } else {
                V(stringBuffer, str, obj2, this.f150953m);
            }
        }
        stringBuffer.append(this.f150954n);
    }

    protected void K(StringBuffer stringBuffer, String str, float[] fArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < fArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            z(stringBuffer, str, fArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected void L(StringBuffer stringBuffer, String str, int[] iArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < iArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            A(stringBuffer, str, iArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected void L0(StringBuffer stringBuffer) {
        int length = stringBuffer.length();
        int length2 = this.f150950j.length();
        if (length <= 0 || length2 <= 0 || length < length2) {
            return;
        }
        for (int i7 = 0; i7 < length2; i7++) {
            if (stringBuffer.charAt((length - 1) - i7) != this.f150950j.charAt((length2 - 1) - i7)) {
                return;
            }
        }
        stringBuffer.setLength(length - length2);
    }

    protected void M(StringBuffer stringBuffer, String str, long[] jArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < jArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            B(stringBuffer, str, jArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected void M0(boolean z7) {
        this.f150953m = z7;
    }

    protected void N(StringBuffer stringBuffer, String str, Object[] objArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            if (obj == null) {
                W(stringBuffer, str);
            } else {
                V(stringBuffer, str, obj, this.f150953m);
            }
        }
        stringBuffer.append(this.f150954n);
    }

    protected void N0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150954n = str;
    }

    protected void O(StringBuffer stringBuffer, String str, short[] sArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < sArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            F(stringBuffer, str, sArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected void O0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150952l = str;
    }

    protected void P(StringBuffer stringBuffer, String str, boolean[] zArr) {
        stringBuffer.append(this.f150951k);
        for (int i7 = 0; i7 < zArr.length; i7++) {
            if (i7 > 0) {
                stringBuffer.append(this.f150952l);
            }
            G(stringBuffer, str, zArr[i7]);
        }
        stringBuffer.append(this.f150954n);
    }

    protected void P0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150951k = str;
    }

    public void Q(StringBuffer stringBuffer, Object obj) {
        if (!this.f150949i) {
            L0(stringBuffer);
        }
        t(stringBuffer);
        g1(obj);
    }

    protected void Q0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150946f = str;
    }

    protected void R(StringBuffer stringBuffer, String str) {
        S(stringBuffer);
    }

    protected void R0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150945e = str;
    }

    protected void S(StringBuffer stringBuffer) {
        stringBuffer.append(this.f150950j);
    }

    protected void S0(boolean z7) {
        this.f150955o = z7;
    }

    protected void T(StringBuffer stringBuffer, String str) {
        if (!this.f150941a || str == null) {
            return;
        }
        stringBuffer.append(str);
        stringBuffer.append(this.f150947g);
    }

    protected void T0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150947g = str;
    }

    protected void U(StringBuffer stringBuffer, Object obj) {
        if (!H0() || obj == null) {
            return;
        }
        K0(obj);
        stringBuffer.append('@');
        stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    protected void U0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150950j = str;
    }

    protected void V(StringBuffer stringBuffer, String str, Object obj, boolean z7) {
        if (E0(obj) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof Character)) {
            v(stringBuffer, str, obj);
            return;
        }
        K0(obj);
        try {
            if (obj instanceof Collection) {
                if (z7) {
                    D(stringBuffer, str, (Collection) obj);
                } else {
                    i0(stringBuffer, str, ((Collection) obj).size());
                }
            } else if (obj instanceof Map) {
                if (z7) {
                    E(stringBuffer, str, (Map) obj);
                } else {
                    i0(stringBuffer, str, ((Map) obj).size());
                }
            } else if (obj instanceof long[]) {
                if (z7) {
                    M(stringBuffer, str, (long[]) obj);
                } else {
                    e0(stringBuffer, str, (long[]) obj);
                }
            } else if (obj instanceof int[]) {
                if (z7) {
                    L(stringBuffer, str, (int[]) obj);
                } else {
                    d0(stringBuffer, str, (int[]) obj);
                }
            } else if (obj instanceof short[]) {
                if (z7) {
                    O(stringBuffer, str, (short[]) obj);
                } else {
                    g0(stringBuffer, str, (short[]) obj);
                }
            } else if (obj instanceof byte[]) {
                if (z7) {
                    H(stringBuffer, str, (byte[]) obj);
                } else {
                    Z(stringBuffer, str, (byte[]) obj);
                }
            } else if (obj instanceof char[]) {
                if (z7) {
                    I(stringBuffer, str, (char[]) obj);
                } else {
                    a0(stringBuffer, str, (char[]) obj);
                }
            } else if (obj instanceof double[]) {
                if (z7) {
                    J(stringBuffer, str, (double[]) obj);
                } else {
                    b0(stringBuffer, str, (double[]) obj);
                }
            } else if (obj instanceof float[]) {
                if (z7) {
                    K(stringBuffer, str, (float[]) obj);
                } else {
                    c0(stringBuffer, str, (float[]) obj);
                }
            } else if (obj instanceof boolean[]) {
                if (z7) {
                    P(stringBuffer, str, (boolean[]) obj);
                } else {
                    h0(stringBuffer, str, (boolean[]) obj);
                }
            } else if (obj.getClass().isArray()) {
                if (z7) {
                    N(stringBuffer, str, (Object[]) obj);
                } else {
                    f0(stringBuffer, str, (Object[]) obj);
                }
            } else if (z7) {
                C(stringBuffer, str, obj);
            } else {
                Y(stringBuffer, str, obj);
            }
            g1(obj);
        } catch (Throwable th) {
            g1(obj);
            throw th;
        }
    }

    protected void V0(boolean z7) {
        this.f150949i = z7;
    }

    protected void W(StringBuffer stringBuffer, String str) {
        stringBuffer.append(this.f150956p);
    }

    protected void W0(boolean z7) {
        this.f150948h = z7;
    }

    public void X(StringBuffer stringBuffer, Object obj) {
        if (obj != null) {
            s(stringBuffer, obj);
            U(stringBuffer, obj);
            u(stringBuffer);
            if (this.f150948h) {
                S(stringBuffer);
            }
        }
    }

    protected void X0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150956p = str;
    }

    protected void Y(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(this.f150959s);
        stringBuffer.append(u0(obj.getClass()));
        stringBuffer.append(this.f150960t);
    }

    protected void Y0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150958r = str;
    }

    protected void Z(StringBuffer stringBuffer, String str, byte[] bArr) {
        i0(stringBuffer, str, bArr.length);
    }

    protected void Z0(String str) {
        if (str == null) {
            str = "";
        }
        this.f150957q = str;
    }

    public void a(StringBuffer stringBuffer, String str, byte b7) {
        T(stringBuffer, str);
        w(stringBuffer, str, b7);
        R(stringBuffer, str);
    }

    protected void a0(StringBuffer stringBuffer, String str, char[] cArr) {
        i0(stringBuffer, str, cArr.length);
    }

    protected void a1(String str) {
        if (str == null) {
            str = "";
        }
        this.f150960t = str;
    }

    public void b(StringBuffer stringBuffer, String str, char c7) {
        T(stringBuffer, str);
        x(stringBuffer, str, c7);
        R(stringBuffer, str);
    }

    protected void b0(StringBuffer stringBuffer, String str, double[] dArr) {
        i0(stringBuffer, str, dArr.length);
    }

    protected void b1(String str) {
        if (str == null) {
            str = "";
        }
        this.f150959s = str;
    }

    public void c(StringBuffer stringBuffer, String str, double d7) {
        T(stringBuffer, str);
        y(stringBuffer, str, d7);
        R(stringBuffer, str);
    }

    protected void c0(StringBuffer stringBuffer, String str, float[] fArr) {
        i0(stringBuffer, str, fArr.length);
    }

    protected void c1(boolean z7) {
        this.f150942b = z7;
    }

    public void d(StringBuffer stringBuffer, String str, float f7) {
        T(stringBuffer, str);
        z(stringBuffer, str, f7);
        R(stringBuffer, str);
    }

    protected void d0(StringBuffer stringBuffer, String str, int[] iArr) {
        i0(stringBuffer, str, iArr.length);
    }

    protected void d1(boolean z7) {
        this.f150941a = z7;
    }

    public void e(StringBuffer stringBuffer, String str, int i7) {
        T(stringBuffer, str);
        A(stringBuffer, str, i7);
        R(stringBuffer, str);
    }

    protected void e0(StringBuffer stringBuffer, String str, long[] jArr) {
        i0(stringBuffer, str, jArr.length);
    }

    protected void e1(boolean z7) {
        this.f150944d = z7;
    }

    public void f(StringBuffer stringBuffer, String str, long j7) {
        T(stringBuffer, str);
        B(stringBuffer, str, j7);
        R(stringBuffer, str);
    }

    protected void f0(StringBuffer stringBuffer, String str, Object[] objArr) {
        i0(stringBuffer, str, objArr.length);
    }

    protected void f1(boolean z7) {
        this.f150943c = z7;
    }

    public void g(StringBuffer stringBuffer, String str, Object obj, Boolean bool) {
        T(stringBuffer, str);
        if (obj == null) {
            W(stringBuffer, str);
        } else {
            V(stringBuffer, str, obj, D0(bool));
        }
        R(stringBuffer, str);
    }

    protected void g0(StringBuffer stringBuffer, String str, short[] sArr) {
        i0(stringBuffer, str, sArr.length);
    }

    public void h(StringBuffer stringBuffer, String str, short s7) {
        T(stringBuffer, str);
        F(stringBuffer, str, s7);
        R(stringBuffer, str);
    }

    protected void h0(StringBuffer stringBuffer, String str, boolean[] zArr) {
        i0(stringBuffer, str, zArr.length);
    }

    public void i(StringBuffer stringBuffer, String str, boolean z7) {
        T(stringBuffer, str);
        G(stringBuffer, str, z7);
        R(stringBuffer, str);
    }

    protected void i0(StringBuffer stringBuffer, String str, int i7) {
        stringBuffer.append(this.f150957q);
        stringBuffer.append(i7);
        stringBuffer.append(this.f150958r);
    }

    public void j(StringBuffer stringBuffer, String str, byte[] bArr, Boolean bool) {
        T(stringBuffer, str);
        if (bArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            H(stringBuffer, str, bArr);
        } else {
            Z(stringBuffer, str, bArr);
        }
        R(stringBuffer, str);
    }

    public void j0(StringBuffer stringBuffer, String str) {
        k0(stringBuffer, str);
    }

    public void k(StringBuffer stringBuffer, String str, char[] cArr, Boolean bool) {
        T(stringBuffer, str);
        if (cArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            I(stringBuffer, str, cArr);
        } else {
            a0(stringBuffer, str, cArr);
        }
        R(stringBuffer, str);
    }

    public void k0(StringBuffer stringBuffer, String str) {
        int iIndexOf;
        int iLastIndexOf;
        if (str == null || (iIndexOf = str.indexOf(this.f150945e) + this.f150945e.length()) == (iLastIndexOf = str.lastIndexOf(this.f150946f)) || iIndexOf < 0 || iLastIndexOf < 0) {
            return;
        }
        String strSubstring = str.substring(iIndexOf, iLastIndexOf);
        if (this.f150948h) {
            L0(stringBuffer);
        }
        stringBuffer.append(strSubstring);
        S(stringBuffer);
    }

    public void l(StringBuffer stringBuffer, String str, double[] dArr, Boolean bool) {
        T(stringBuffer, str);
        if (dArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            J(stringBuffer, str, dArr);
        } else {
            b0(stringBuffer, str, dArr);
        }
        R(stringBuffer, str);
    }

    protected String l0() {
        return this.f150954n;
    }

    public void m(StringBuffer stringBuffer, String str, float[] fArr, Boolean bool) {
        T(stringBuffer, str);
        if (fArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            K(stringBuffer, str, fArr);
        } else {
            c0(stringBuffer, str, fArr);
        }
        R(stringBuffer, str);
    }

    protected String m0() {
        return this.f150952l;
    }

    public void n(StringBuffer stringBuffer, String str, int[] iArr, Boolean bool) {
        T(stringBuffer, str);
        if (iArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            L(stringBuffer, str, iArr);
        } else {
            d0(stringBuffer, str, iArr);
        }
        R(stringBuffer, str);
    }

    protected String n0() {
        return this.f150951k;
    }

    public void o(StringBuffer stringBuffer, String str, long[] jArr, Boolean bool) {
        T(stringBuffer, str);
        if (jArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            M(stringBuffer, str, jArr);
        } else {
            e0(stringBuffer, str, jArr);
        }
        R(stringBuffer, str);
    }

    protected String o0() {
        return this.f150946f;
    }

    public void p(StringBuffer stringBuffer, String str, Object[] objArr, Boolean bool) {
        T(stringBuffer, str);
        if (objArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            N(stringBuffer, str, objArr);
        } else {
            f0(stringBuffer, str, objArr);
        }
        R(stringBuffer, str);
    }

    protected String p0() {
        return this.f150945e;
    }

    public void q(StringBuffer stringBuffer, String str, short[] sArr, Boolean bool) {
        T(stringBuffer, str);
        if (sArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            O(stringBuffer, str, sArr);
        } else {
            g0(stringBuffer, str, sArr);
        }
        R(stringBuffer, str);
    }

    protected String q0() {
        return this.f150947g;
    }

    public void r(StringBuffer stringBuffer, String str, boolean[] zArr, Boolean bool) {
        T(stringBuffer, str);
        if (zArr == null) {
            W(stringBuffer, str);
        } else if (D0(bool)) {
            P(stringBuffer, str, zArr);
        } else {
            h0(stringBuffer, str, zArr);
        }
        R(stringBuffer, str);
    }

    protected String r0() {
        return this.f150950j;
    }

    protected void s(StringBuffer stringBuffer, Object obj) {
        if (!this.f150942b || obj == null) {
            return;
        }
        K0(obj);
        if (this.f150943c) {
            stringBuffer.append(u0(obj.getClass()));
        } else {
            stringBuffer.append(obj.getClass().getName());
        }
    }

    protected String s0() {
        return this.f150956p;
    }

    protected void t(StringBuffer stringBuffer) {
        stringBuffer.append(this.f150946f);
    }

    protected void u(StringBuffer stringBuffer) {
        stringBuffer.append(this.f150945e);
    }

    protected String u0(Class<?> cls) {
        return k.v(cls);
    }

    protected void v(StringBuffer stringBuffer, String str, Object obj) {
        o.k(stringBuffer, obj);
    }

    protected String v0() {
        return this.f150958r;
    }

    protected void w(StringBuffer stringBuffer, String str, byte b7) {
        stringBuffer.append((int) b7);
    }

    protected String w0() {
        return this.f150957q;
    }

    protected void x(StringBuffer stringBuffer, String str, char c7) {
        stringBuffer.append(c7);
    }

    protected String x0() {
        return this.f150960t;
    }

    protected void y(StringBuffer stringBuffer, String str, double d7) {
        stringBuffer.append(d7);
    }

    protected String y0() {
        return this.f150959s;
    }

    protected void z(StringBuffer stringBuffer, String str, float f7) {
        stringBuffer.append(f7);
    }

    protected boolean z0() {
        return this.f150953m;
    }
}
