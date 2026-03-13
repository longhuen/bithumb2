package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f11847e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f11849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11851d;

    public h() {
        this(10);
    }

    private void g() {
        int i7 = this.f11851d;
        long[] jArr = this.f11849b;
        Object[] objArr = this.f11850c;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[i9];
            if (obj != f11847e) {
                if (i9 != i8) {
                    jArr[i8] = jArr[i9];
                    objArr[i8] = obj;
                    objArr[i9] = null;
                }
                i8++;
            }
        }
        this.f11848a = false;
        this.f11851d = i8;
    }

    public void a(long j7, E e7) {
        int i7 = this.f11851d;
        if (i7 != 0 && j7 <= this.f11849b[i7 - 1]) {
            n(j7, e7);
            return;
        }
        if (this.f11848a && i7 >= this.f11849b.length) {
            g();
        }
        int i8 = this.f11851d;
        if (i8 >= this.f11849b.length) {
            int iF = g.f(i8 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.f11849b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f11850c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11849b = jArr;
            this.f11850c = objArr;
        }
        this.f11849b[i8] = j7;
        this.f11850c[i8] = e7;
        this.f11851d = i8 + 1;
    }

    public void b() {
        int i7 = this.f11851d;
        Object[] objArr = this.f11850c;
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = null;
        }
        this.f11851d = 0;
        this.f11848a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f11849b = (long[]) this.f11849b.clone();
            hVar.f11850c = (Object[]) this.f11850c.clone();
            return hVar;
        } catch (CloneNotSupportedException e7) {
            throw new AssertionError(e7);
        }
    }

    public boolean d(long j7) {
        return j(j7) >= 0;
    }

    public boolean e(E e7) {
        return k(e7) >= 0;
    }

    @Deprecated
    public void f(long j7) {
        q(j7);
    }

    @P
    public E h(long j7) {
        return i(j7, null);
    }

    public E i(long j7, E e7) {
        E e8;
        int iB = g.b(this.f11849b, this.f11851d, j7);
        return (iB < 0 || (e8 = (E) this.f11850c[iB]) == f11847e) ? e7 : e8;
    }

    public int j(long j7) {
        if (this.f11848a) {
            g();
        }
        return g.b(this.f11849b, this.f11851d, j7);
    }

    public int k(E e7) {
        if (this.f11848a) {
            g();
        }
        for (int i7 = 0; i7 < this.f11851d; i7++) {
            if (this.f11850c[i7] == e7) {
                return i7;
            }
        }
        return -1;
    }

    public boolean l() {
        return w() == 0;
    }

    public long m(int i7) {
        if (this.f11848a) {
            g();
        }
        return this.f11849b[i7];
    }

    public void n(long j7, E e7) {
        int iB = g.b(this.f11849b, this.f11851d, j7);
        if (iB >= 0) {
            this.f11850c[iB] = e7;
            return;
        }
        int i7 = ~iB;
        int i8 = this.f11851d;
        if (i7 < i8) {
            Object[] objArr = this.f11850c;
            if (objArr[i7] == f11847e) {
                this.f11849b[i7] = j7;
                objArr[i7] = e7;
                return;
            }
        }
        if (this.f11848a && i8 >= this.f11849b.length) {
            g();
            i7 = ~g.b(this.f11849b, this.f11851d, j7);
        }
        int i9 = this.f11851d;
        if (i9 >= this.f11849b.length) {
            int iF = g.f(i9 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f11849b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f11850c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11849b = jArr;
            this.f11850c = objArr2;
        }
        int i10 = this.f11851d;
        if (i10 - i7 != 0) {
            long[] jArr3 = this.f11849b;
            int i11 = i7 + 1;
            System.arraycopy(jArr3, i7, jArr3, i11, i10 - i7);
            Object[] objArr4 = this.f11850c;
            System.arraycopy(objArr4, i7, objArr4, i11, this.f11851d - i7);
        }
        this.f11849b[i7] = j7;
        this.f11850c[i7] = e7;
        this.f11851d++;
    }

    public void o(@NonNull h<? extends E> hVar) {
        int iW = hVar.w();
        for (int i7 = 0; i7 < iW; i7++) {
            n(hVar.m(i7), hVar.x(i7));
        }
    }

    @P
    public E p(long j7, E e7) {
        E eH = h(j7);
        if (eH == null) {
            n(j7, e7);
        }
        return eH;
    }

    public void q(long j7) {
        int iB = g.b(this.f11849b, this.f11851d, j7);
        if (iB >= 0) {
            Object[] objArr = this.f11850c;
            Object obj = objArr[iB];
            Object obj2 = f11847e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f11848a = true;
            }
        }
    }

    public boolean r(long j7, Object obj) {
        int iJ = j(j7);
        if (iJ < 0) {
            return false;
        }
        E eX = x(iJ);
        if (obj != eX && (obj == null || !obj.equals(eX))) {
            return false;
        }
        s(iJ);
        return true;
    }

    public void s(int i7) {
        Object[] objArr = this.f11850c;
        Object obj = objArr[i7];
        Object obj2 = f11847e;
        if (obj != obj2) {
            objArr[i7] = obj2;
            this.f11848a = true;
        }
    }

    @P
    public E t(long j7, E e7) {
        int iJ = j(j7);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.f11850c;
        E e8 = (E) objArr[iJ];
        objArr[iJ] = e7;
        return e8;
    }

    public String toString() {
        if (w() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11851d * 28);
        sb.append('{');
        for (int i7 = 0; i7 < this.f11851d; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(m(i7));
            sb.append('=');
            E eX = x(i7);
            if (eX != this) {
                sb.append(eX);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean u(long j7, E e7, E e8) {
        int iJ = j(j7);
        if (iJ < 0) {
            return false;
        }
        Object obj = this.f11850c[iJ];
        if (obj != e7 && (e7 == null || !e7.equals(obj))) {
            return false;
        }
        this.f11850c[iJ] = e8;
        return true;
    }

    public void v(int i7, E e7) {
        if (this.f11848a) {
            g();
        }
        this.f11850c[i7] = e7;
    }

    public int w() {
        if (this.f11848a) {
            g();
        }
        return this.f11851d;
    }

    public E x(int i7) {
        if (this.f11848a) {
            g();
        }
        return (E) this.f11850c[i7];
    }

    public h(int i7) {
        this.f11848a = false;
        if (i7 == 0) {
            this.f11849b = g.f11845b;
            this.f11850c = g.f11846c;
        } else {
            int iF = g.f(i7);
            this.f11849b = new long[iF];
            this.f11850c = new Object[iF];
        }
    }
}
