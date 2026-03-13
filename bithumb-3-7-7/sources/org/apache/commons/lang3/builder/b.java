package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class b implements a<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f150917a = 0;

    public static int A(Object obj, Object obj2, boolean z7, Class<?> cls, String... strArr) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null || obj2 == null) {
            throw null;
        }
        Class<?> superclass = obj.getClass();
        if (!superclass.isInstance(obj2)) {
            throw new ClassCastException();
        }
        b bVar = new b();
        w(obj, obj2, superclass, bVar, z7, strArr);
        while (superclass.getSuperclass() != null && superclass != cls) {
            superclass = superclass.getSuperclass();
            w(obj, obj2, superclass, bVar, z7, strArr);
        }
        return bVar.C();
    }

    public static int B(Object obj, Object obj2, String... strArr) {
        return A(obj, obj2, false, null, strArr);
    }

    private static void w(Object obj, Object obj2, Class<?> cls, b bVar, boolean z7, String[] strArr) {
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (int i7 = 0; i7 < declaredFields.length && bVar.f150917a == 0; i7++) {
            Field field = declaredFields[i7];
            if (!org.apache.commons.lang3.b.S(strArr, field.getName()) && field.getName().indexOf(36) == -1 && ((z7 || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()))) {
                try {
                    bVar.g(field.get(obj), field.get(obj2));
                } catch (IllegalAccessException unused) {
                    throw new InternalError("Unexpected IllegalAccessException");
                }
            }
        }
    }

    public static int x(Object obj, Object obj2) {
        return A(obj, obj2, false, null, new String[0]);
    }

    public static int y(Object obj, Object obj2, Collection<String> collection) {
        return B(obj, obj2, f.t0(collection));
    }

    public static int z(Object obj, Object obj2, boolean z7) {
        return A(obj, obj2, z7, null, new String[0]);
    }

    public int C() {
        return this.f150917a;
    }

    public b a(byte b7, byte b8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = b7 < b8 ? -1 : b7 > b8 ? 1 : 0;
        return this;
    }

    public b b(char c7, char c8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = c7 < c8 ? -1 : c7 > c8 ? 1 : 0;
        return this;
    }

    public b c(double d7, double d8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = Double.compare(d7, d8);
        return this;
    }

    public b d(float f7, float f8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = Float.compare(f7, f8);
        return this;
    }

    public b e(int i7, int i8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = i7 < i8 ? -1 : i7 > i8 ? 1 : 0;
        return this;
    }

    public b f(long j7, long j8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = j7 < j8 ? -1 : j7 > j8 ? 1 : 0;
        return this;
    }

    public b g(Object obj, Object obj2) {
        return h(obj, obj2, null);
    }

    public b h(Object obj, Object obj2, Comparator<?> comparator) {
        if (this.f150917a != 0 || obj == obj2) {
            return this;
        }
        if (obj == null) {
            this.f150917a = -1;
            return this;
        }
        if (obj2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof long[]) {
                p((long[]) obj, (long[]) obj2);
            } else if (obj instanceof int[]) {
                o((int[]) obj, (int[]) obj2);
            } else if (obj instanceof short[]) {
                s((short[]) obj, (short[]) obj2);
            } else if (obj instanceof char[]) {
                l((char[]) obj, (char[]) obj2);
            } else if (obj instanceof byte[]) {
                k((byte[]) obj, (byte[]) obj2);
            } else if (obj instanceof double[]) {
                m((double[]) obj, (double[]) obj2);
            } else if (obj instanceof float[]) {
                n((float[]) obj, (float[]) obj2);
            } else if (obj instanceof boolean[]) {
                t((boolean[]) obj, (boolean[]) obj2);
            } else {
                r((Object[]) obj, (Object[]) obj2, comparator);
            }
        } else if (comparator == null) {
            this.f150917a = ((Comparable) obj).compareTo(obj2);
        } else {
            this.f150917a = comparator.compare(obj, obj2);
        }
        return this;
    }

    public b i(short s7, short s8) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = s7 < s8 ? -1 : s7 > s8 ? 1 : 0;
        return this;
    }

    public b j(boolean z7, boolean z8) {
        if (this.f150917a != 0 || z7 == z8) {
            return this;
        }
        if (z7) {
            this.f150917a = 1;
        } else {
            this.f150917a = -1;
        }
        return this;
    }

    public b k(byte[] bArr, byte[] bArr2) {
        if (this.f150917a != 0 || bArr == bArr2) {
            return this;
        }
        if (bArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (bArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (bArr.length != bArr2.length) {
            this.f150917a = bArr.length >= bArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < bArr.length && this.f150917a == 0; i7++) {
            a(bArr[i7], bArr2[i7]);
        }
        return this;
    }

    public b l(char[] cArr, char[] cArr2) {
        if (this.f150917a != 0 || cArr == cArr2) {
            return this;
        }
        if (cArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (cArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (cArr.length != cArr2.length) {
            this.f150917a = cArr.length >= cArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < cArr.length && this.f150917a == 0; i7++) {
            b(cArr[i7], cArr2[i7]);
        }
        return this;
    }

    public b m(double[] dArr, double[] dArr2) {
        if (this.f150917a != 0 || dArr == dArr2) {
            return this;
        }
        if (dArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (dArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (dArr.length != dArr2.length) {
            this.f150917a = dArr.length >= dArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < dArr.length && this.f150917a == 0; i7++) {
            c(dArr[i7], dArr2[i7]);
        }
        return this;
    }

    public b n(float[] fArr, float[] fArr2) {
        if (this.f150917a != 0 || fArr == fArr2) {
            return this;
        }
        if (fArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (fArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (fArr.length != fArr2.length) {
            this.f150917a = fArr.length >= fArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < fArr.length && this.f150917a == 0; i7++) {
            d(fArr[i7], fArr2[i7]);
        }
        return this;
    }

    public b o(int[] iArr, int[] iArr2) {
        if (this.f150917a != 0 || iArr == iArr2) {
            return this;
        }
        if (iArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (iArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (iArr.length != iArr2.length) {
            this.f150917a = iArr.length >= iArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < iArr.length && this.f150917a == 0; i7++) {
            e(iArr[i7], iArr2[i7]);
        }
        return this;
    }

    public b p(long[] jArr, long[] jArr2) {
        if (this.f150917a != 0 || jArr == jArr2) {
            return this;
        }
        if (jArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (jArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (jArr.length != jArr2.length) {
            this.f150917a = jArr.length >= jArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < jArr.length && this.f150917a == 0; i7++) {
            f(jArr[i7], jArr2[i7]);
        }
        return this;
    }

    public b q(Object[] objArr, Object[] objArr2) {
        return r(objArr, objArr2, null);
    }

    public b r(Object[] objArr, Object[] objArr2, Comparator<?> comparator) {
        if (this.f150917a != 0 || objArr == objArr2) {
            return this;
        }
        if (objArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (objArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (objArr.length != objArr2.length) {
            this.f150917a = objArr.length >= objArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < objArr.length && this.f150917a == 0; i7++) {
            h(objArr[i7], objArr2[i7], comparator);
        }
        return this;
    }

    public b s(short[] sArr, short[] sArr2) {
        if (this.f150917a != 0 || sArr == sArr2) {
            return this;
        }
        if (sArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (sArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (sArr.length != sArr2.length) {
            this.f150917a = sArr.length >= sArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < sArr.length && this.f150917a == 0; i7++) {
            i(sArr[i7], sArr2[i7]);
        }
        return this;
    }

    public b t(boolean[] zArr, boolean[] zArr2) {
        if (this.f150917a != 0 || zArr == zArr2) {
            return this;
        }
        if (zArr == null) {
            this.f150917a = -1;
            return this;
        }
        if (zArr2 == null) {
            this.f150917a = 1;
            return this;
        }
        if (zArr.length != zArr2.length) {
            this.f150917a = zArr.length >= zArr2.length ? 1 : -1;
            return this;
        }
        for (int i7 = 0; i7 < zArr.length && this.f150917a == 0; i7++) {
            j(zArr[i7], zArr2[i7]);
        }
        return this;
    }

    public b u(int i7) {
        if (this.f150917a != 0) {
            return this;
        }
        this.f150917a = i7;
        return this;
    }

    @Override // org.apache.commons.lang3.builder.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Integer build() {
        return Integer.valueOf(C());
    }
}
