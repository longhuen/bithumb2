package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m<K, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f11877d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f11878e = "ArrayMap";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f11879f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f11880g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f11881h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @P
    static Object[] f11882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static int f11883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @P
    static Object[] f11884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static int f11885l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f11886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f11887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11888c;

    public m() {
        this.f11886a = g.f11844a;
        this.f11887b = g.f11846c;
        this.f11888c = 0;
    }

    private void c(int i7) {
        if (i7 == 8) {
            synchronized (m.class) {
                try {
                    Object[] objArr = f11884k;
                    if (objArr != null) {
                        this.f11887b = objArr;
                        f11884k = (Object[]) objArr[0];
                        this.f11886a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f11885l--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i7 == 4) {
            synchronized (m.class) {
                try {
                    Object[] objArr2 = f11882i;
                    if (objArr2 != null) {
                        this.f11887b = objArr2;
                        f11882i = (Object[]) objArr2[0];
                        this.f11886a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f11883j--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f11886a = new int[i7];
        this.f11887b = new Object[i7 << 1];
    }

    private static int d(int[] iArr, int i7, int i8) {
        try {
            return g.a(iArr, i7, i8);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void f(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (m.class) {
                try {
                    if (f11885l < 10) {
                        objArr[0] = f11884k;
                        objArr[1] = iArr;
                        for (int i8 = (i7 << 1) - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f11884k = objArr;
                        f11885l++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (m.class) {
                try {
                    if (f11883j < 10) {
                        objArr[0] = f11882i;
                        objArr[1] = iArr;
                        for (int i9 = (i7 << 1) - 1; i9 >= 2; i9--) {
                            objArr[i9] = null;
                        }
                        f11882i = objArr;
                        f11883j++;
                    }
                } finally {
                }
            }
        }
    }

    public void clear() {
        int i7 = this.f11888c;
        if (i7 > 0) {
            int[] iArr = this.f11886a;
            Object[] objArr = this.f11887b;
            this.f11886a = g.f11844a;
            this.f11887b = g.f11846c;
            this.f11888c = 0;
            f(iArr, objArr, i7);
        }
        if (this.f11888c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@P Object obj) {
        return i(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return k(obj) >= 0;
    }

    public void e(int i7) {
        int i8 = this.f11888c;
        int[] iArr = this.f11886a;
        if (iArr.length < i7) {
            Object[] objArr = this.f11887b;
            c(i7);
            if (this.f11888c > 0) {
                System.arraycopy(iArr, 0, this.f11886a, 0, i8);
                System.arraycopy(objArr, 0, this.f11887b, 0, i8 << 1);
            }
            f(iArr, objArr, i8);
        }
        if (this.f11888c != i8) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (size() != mVar.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f11888c; i7++) {
                try {
                    K kM = m(i7);
                    V vQ = q(i7);
                    Object obj2 = mVar.get(kM);
                    if (vQ == null) {
                        if (obj2 != null || !mVar.containsKey(kM)) {
                            return false;
                        }
                    } else if (!vQ.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f11888c; i8++) {
                try {
                    K kM2 = m(i8);
                    V vQ2 = q(i8);
                    Object obj3 = map.get(kM2);
                    if (vQ2 == null) {
                        if (obj3 != null || !map.containsKey(kM2)) {
                            return false;
                        }
                    } else if (!vQ2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    int g(Object obj, int i7) {
        int i8 = this.f11888c;
        if (i8 == 0) {
            return -1;
        }
        int iD = d(this.f11886a, i8, i7);
        if (iD < 0 || obj.equals(this.f11887b[iD << 1])) {
            return iD;
        }
        int i9 = iD + 1;
        while (i9 < i8 && this.f11886a[i9] == i7) {
            if (obj.equals(this.f11887b[i9 << 1])) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iD - 1; i10 >= 0 && this.f11886a[i10] == i7; i10--) {
            if (obj.equals(this.f11887b[i10 << 1])) {
                return i10;
            }
        }
        return ~i9;
    }

    @P
    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v7) {
        int i7 = i(obj);
        return i7 >= 0 ? (V) this.f11887b[(i7 << 1) + 1] : v7;
    }

    public int hashCode() {
        int[] iArr = this.f11886a;
        Object[] objArr = this.f11887b;
        int i7 = this.f11888c;
        int i8 = 1;
        int i9 = 0;
        int iHashCode = 0;
        while (i9 < i7) {
            Object obj = objArr[i8];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i9];
            i9++;
            i8 += 2;
        }
        return iHashCode;
    }

    public int i(@P Object obj) {
        return obj == null ? j() : g(obj, obj.hashCode());
    }

    public boolean isEmpty() {
        return this.f11888c <= 0;
    }

    int j() {
        int i7 = this.f11888c;
        if (i7 == 0) {
            return -1;
        }
        int iD = d(this.f11886a, i7, 0);
        if (iD < 0 || this.f11887b[iD << 1] == null) {
            return iD;
        }
        int i8 = iD + 1;
        while (i8 < i7 && this.f11886a[i8] == 0) {
            if (this.f11887b[i8 << 1] == null) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iD - 1; i9 >= 0 && this.f11886a[i9] == 0; i9--) {
            if (this.f11887b[i9 << 1] == null) {
                return i9;
            }
        }
        return ~i8;
    }

    int k(Object obj) {
        int i7 = this.f11888c * 2;
        Object[] objArr = this.f11887b;
        if (obj == null) {
            for (int i8 = 1; i8 < i7; i8 += 2) {
                if (objArr[i8] == null) {
                    return i8 >> 1;
                }
            }
            return -1;
        }
        for (int i9 = 1; i9 < i7; i9 += 2) {
            if (obj.equals(objArr[i9])) {
                return i9 >> 1;
            }
        }
        return -1;
    }

    public K m(int i7) {
        return (K) this.f11887b[i7 << 1];
    }

    public void n(@NonNull m<? extends K, ? extends V> mVar) {
        int i7 = mVar.f11888c;
        e(this.f11888c + i7);
        if (this.f11888c != 0) {
            for (int i8 = 0; i8 < i7; i8++) {
                put(mVar.m(i8), mVar.q(i8));
            }
        } else if (i7 > 0) {
            System.arraycopy(mVar.f11886a, 0, this.f11886a, 0, i7);
            System.arraycopy(mVar.f11887b, 0, this.f11887b, 0, i7 << 1);
            this.f11888c = i7;
        }
    }

    public V o(int i7) {
        Object[] objArr = this.f11887b;
        int i8 = i7 << 1;
        V v7 = (V) objArr[i8 + 1];
        int i9 = this.f11888c;
        int i10 = 0;
        if (i9 <= 1) {
            f(this.f11886a, objArr, i9);
            this.f11886a = g.f11844a;
            this.f11887b = g.f11846c;
        } else {
            int i11 = i9 - 1;
            int[] iArr = this.f11886a;
            if (iArr.length <= 8 || i9 >= iArr.length / 3) {
                if (i7 < i11) {
                    int i12 = i7 + 1;
                    int i13 = i11 - i7;
                    System.arraycopy(iArr, i12, iArr, i7, i13);
                    Object[] objArr2 = this.f11887b;
                    System.arraycopy(objArr2, i12 << 1, objArr2, i8, i13 << 1);
                }
                Object[] objArr3 = this.f11887b;
                int i14 = i11 << 1;
                objArr3[i14] = null;
                objArr3[i14 + 1] = null;
            } else {
                c(i9 > 8 ? i9 + (i9 >> 1) : 8);
                if (i9 != this.f11888c) {
                    throw new ConcurrentModificationException();
                }
                if (i7 > 0) {
                    System.arraycopy(iArr, 0, this.f11886a, 0, i7);
                    System.arraycopy(objArr, 0, this.f11887b, 0, i8);
                }
                if (i7 < i11) {
                    int i15 = i7 + 1;
                    int i16 = i11 - i7;
                    System.arraycopy(iArr, i15, this.f11886a, i7, i16);
                    System.arraycopy(objArr, i15 << 1, this.f11887b, i8, i16 << 1);
                }
            }
            i10 = i11;
        }
        if (i9 != this.f11888c) {
            throw new ConcurrentModificationException();
        }
        this.f11888c = i10;
        return v7;
    }

    public V p(int i7, V v7) {
        int i8 = (i7 << 1) + 1;
        Object[] objArr = this.f11887b;
        V v8 = (V) objArr[i8];
        objArr[i8] = v7;
        return v8;
    }

    @P
    public V put(K k7, V v7) {
        int i7;
        int iG;
        int i8 = this.f11888c;
        if (k7 == null) {
            iG = j();
            i7 = 0;
        } else {
            int iHashCode = k7.hashCode();
            i7 = iHashCode;
            iG = g(k7, iHashCode);
        }
        if (iG >= 0) {
            int i9 = (iG << 1) + 1;
            Object[] objArr = this.f11887b;
            V v8 = (V) objArr[i9];
            objArr[i9] = v7;
            return v8;
        }
        int i10 = ~iG;
        int[] iArr = this.f11886a;
        if (i8 >= iArr.length) {
            int i11 = 8;
            if (i8 >= 8) {
                i11 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i11 = 4;
            }
            Object[] objArr2 = this.f11887b;
            c(i11);
            if (i8 != this.f11888c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f11886a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f11887b, 0, objArr2.length);
            }
            f(iArr, objArr2, i8);
        }
        if (i10 < i8) {
            int[] iArr3 = this.f11886a;
            int i12 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i12, i8 - i10);
            Object[] objArr3 = this.f11887b;
            System.arraycopy(objArr3, i10 << 1, objArr3, i12 << 1, (this.f11888c - i10) << 1);
        }
        int i13 = this.f11888c;
        if (i8 == i13) {
            int[] iArr4 = this.f11886a;
            if (i10 < iArr4.length) {
                iArr4[i10] = i7;
                Object[] objArr4 = this.f11887b;
                int i14 = i10 << 1;
                objArr4[i14] = k7;
                objArr4[i14 + 1] = v7;
                this.f11888c = i13 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @P
    public V putIfAbsent(K k7, V v7) {
        V v8 = get(k7);
        return v8 == null ? put(k7, v7) : v8;
    }

    public V q(int i7) {
        return (V) this.f11887b[(i7 << 1) + 1];
    }

    @P
    public V remove(Object obj) {
        int i7 = i(obj);
        if (i7 >= 0) {
            return o(i7);
        }
        return null;
    }

    @P
    public V replace(K k7, V v7) {
        int i7 = i(k7);
        if (i7 >= 0) {
            return p(i7, v7);
        }
        return null;
    }

    public int size() {
        return this.f11888c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11888c * 28);
        sb.append('{');
        for (int i7 = 0; i7 < this.f11888c; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            K kM = m(i7);
            if (kM != this) {
                sb.append(kM);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vQ = q(i7);
            if (vQ != this) {
                sb.append(vQ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int i7 = i(obj);
        if (i7 < 0) {
            return false;
        }
        V vQ = q(i7);
        if (obj2 != vQ && (obj2 == null || !obj2.equals(vQ))) {
            return false;
        }
        o(i7);
        return true;
    }

    public boolean replace(K k7, V v7, V v8) {
        int i7 = i(k7);
        if (i7 < 0) {
            return false;
        }
        V vQ = q(i7);
        if (vQ != v7 && (v7 == null || !v7.equals(vQ))) {
            return false;
        }
        p(i7, v8);
        return true;
    }

    public m(int i7) {
        if (i7 == 0) {
            this.f11886a = g.f11844a;
            this.f11887b = g.f11846c;
        } else {
            c(i7);
        }
        this.f11888c = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(m<K, V> mVar) {
        this();
        if (mVar != 0) {
            n(mVar);
        }
    }
}
