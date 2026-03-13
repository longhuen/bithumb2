package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f102665a = R();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f102666b = C6588e.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f102667c = q(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f102668d = q(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f102669e = N();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f102670f = t0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f102671g = s0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f102672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f102673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f102674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f102675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f102676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f102677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f102678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f102679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f102680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f102681q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f102682r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f102683s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f102684t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f102685u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f102686v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f102687w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f102688x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final boolean f102689y;

    static class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f102690b = -1;

        b(Unsafe unsafe) {
            super(unsafe);
        }

        private static int A(long j7) {
            return (int) j7;
        }

        @Override // com.google.protobuf.M1.e
        public void c(long j7, byte[] bArr, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public void d(byte[] bArr, long j7, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public boolean e(Object obj, long j7) {
            return M1.f102689y ? M1.w(obj, j7) : M1.x(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public byte f(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public byte g(Object obj, long j7) {
            return M1.f102689y ? M1.B(obj, j7) : M1.C(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public double h(Object obj, long j7) {
            return Double.longBitsToDouble(m(obj, j7));
        }

        @Override // com.google.protobuf.M1.e
        public float i(Object obj, long j7) {
            return Float.intBitsToFloat(k(obj, j7));
        }

        @Override // com.google.protobuf.M1.e
        public int j(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public long l(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public Object o(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.M1.e
        public void q(Object obj, long j7, boolean z7) {
            if (M1.f102689y) {
                M1.Z(obj, j7, z7);
            } else {
                M1.a0(obj, j7, z7);
            }
        }

        @Override // com.google.protobuf.M1.e
        public void r(long j7, byte b7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public void s(Object obj, long j7, byte b7) {
            if (M1.f102689y) {
                M1.e0(obj, j7, b7);
            } else {
                M1.f0(obj, j7, b7);
            }
        }

        @Override // com.google.protobuf.M1.e
        public void t(Object obj, long j7, double d7) {
            y(obj, j7, Double.doubleToLongBits(d7));
        }

        @Override // com.google.protobuf.M1.e
        public void u(Object obj, long j7, float f7) {
            w(obj, j7, Float.floatToIntBits(f7));
        }

        @Override // com.google.protobuf.M1.e
        public void v(long j7, int i7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public void x(long j7, long j8) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.M1.e
        public void c(long j7, byte[] bArr, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public void d(byte[] bArr, long j7, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public boolean e(Object obj, long j7) {
            return M1.f102689y ? M1.w(obj, j7) : M1.x(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public byte f(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public byte g(Object obj, long j7) {
            return M1.f102689y ? M1.B(obj, j7) : M1.C(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public double h(Object obj, long j7) {
            return Double.longBitsToDouble(m(obj, j7));
        }

        @Override // com.google.protobuf.M1.e
        public float i(Object obj, long j7) {
            return Float.intBitsToFloat(k(obj, j7));
        }

        @Override // com.google.protobuf.M1.e
        public int j(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public long l(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public Object o(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.M1.e
        public void q(Object obj, long j7, boolean z7) {
            if (M1.f102689y) {
                M1.Z(obj, j7, z7);
            } else {
                M1.a0(obj, j7, z7);
            }
        }

        @Override // com.google.protobuf.M1.e
        public void r(long j7, byte b7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public void s(Object obj, long j7, byte b7) {
            if (M1.f102689y) {
                M1.e0(obj, j7, b7);
            } else {
                M1.f0(obj, j7, b7);
            }
        }

        @Override // com.google.protobuf.M1.e
        public void t(Object obj, long j7, double d7) {
            y(obj, j7, Double.doubleToLongBits(d7));
        }

        @Override // com.google.protobuf.M1.e
        public void u(Object obj, long j7, float f7) {
            w(obj, j7, Float.floatToIntBits(f7));
        }

        @Override // com.google.protobuf.M1.e
        public void v(long j7, int i7) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.M1.e
        public void x(long j7, long j8) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.M1.e
        public void c(long j7, byte[] bArr, long j8, long j9) {
            this.f102691a.copyMemory((Object) null, j7, bArr, M1.f102672h + j8, j9);
        }

        @Override // com.google.protobuf.M1.e
        public void d(byte[] bArr, long j7, long j8, long j9) {
            this.f102691a.copyMemory(bArr, M1.f102672h + j7, (Object) null, j8, j9);
        }

        @Override // com.google.protobuf.M1.e
        public boolean e(Object obj, long j7) {
            return this.f102691a.getBoolean(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public byte f(long j7) {
            return this.f102691a.getByte(j7);
        }

        @Override // com.google.protobuf.M1.e
        public byte g(Object obj, long j7) {
            return this.f102691a.getByte(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public double h(Object obj, long j7) {
            return this.f102691a.getDouble(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public float i(Object obj, long j7) {
            return this.f102691a.getFloat(obj, j7);
        }

        @Override // com.google.protobuf.M1.e
        public int j(long j7) {
            return this.f102691a.getInt(j7);
        }

        @Override // com.google.protobuf.M1.e
        public long l(long j7) {
            return this.f102691a.getLong(j7);
        }

        @Override // com.google.protobuf.M1.e
        public Object o(Field field) {
            return n(this.f102691a.staticFieldBase(field), this.f102691a.staticFieldOffset(field));
        }

        @Override // com.google.protobuf.M1.e
        public void q(Object obj, long j7, boolean z7) {
            this.f102691a.putBoolean(obj, j7, z7);
        }

        @Override // com.google.protobuf.M1.e
        public void r(long j7, byte b7) {
            this.f102691a.putByte(j7, b7);
        }

        @Override // com.google.protobuf.M1.e
        public void s(Object obj, long j7, byte b7) {
            this.f102691a.putByte(obj, j7, b7);
        }

        @Override // com.google.protobuf.M1.e
        public void t(Object obj, long j7, double d7) {
            this.f102691a.putDouble(obj, j7, d7);
        }

        @Override // com.google.protobuf.M1.e
        public void u(Object obj, long j7, float f7) {
            this.f102691a.putFloat(obj, j7, f7);
        }

        @Override // com.google.protobuf.M1.e
        public void v(long j7, int i7) {
            this.f102691a.putInt(j7, i7);
        }

        @Override // com.google.protobuf.M1.e
        public void x(long j7, long j8) {
            this.f102691a.putLong(j7, j8);
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f102691a;

        e(Unsafe unsafe) {
            this.f102691a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f102691a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f102691a.arrayIndexScale(cls);
        }

        public abstract void c(long j7, byte[] bArr, long j8, long j9);

        public abstract void d(byte[] bArr, long j7, long j8, long j9);

        public abstract boolean e(Object obj, long j7);

        public abstract byte f(long j7);

        public abstract byte g(Object obj, long j7);

        public abstract double h(Object obj, long j7);

        public abstract float i(Object obj, long j7);

        public abstract int j(long j7);

        public final int k(Object obj, long j7) {
            return this.f102691a.getInt(obj, j7);
        }

        public abstract long l(long j7);

        public final long m(Object obj, long j7) {
            return this.f102691a.getLong(obj, j7);
        }

        public final Object n(Object obj, long j7) {
            return this.f102691a.getObject(obj, j7);
        }

        public abstract Object o(Field field);

        public final long p(Field field) {
            return this.f102691a.objectFieldOffset(field);
        }

        public abstract void q(Object obj, long j7, boolean z7);

        public abstract void r(long j7, byte b7);

        public abstract void s(Object obj, long j7, byte b7);

        public abstract void t(Object obj, long j7, double d7);

        public abstract void u(Object obj, long j7, float f7);

        public abstract void v(long j7, int i7);

        public final void w(Object obj, long j7, int i7) {
            this.f102691a.putInt(obj, j7, i7);
        }

        public abstract void x(long j7, long j8);

        public final void y(Object obj, long j7, long j8) {
            this.f102691a.putLong(obj, j7, j8);
        }

        public final void z(Object obj, long j7, Object obj2) {
            this.f102691a.putObject(obj, j7, obj2);
        }
    }

    static {
        long jK = k(byte[].class);
        f102672h = jK;
        f102673i = k(boolean[].class);
        f102674j = l(boolean[].class);
        f102675k = k(int[].class);
        f102676l = l(int[].class);
        f102677m = k(long[].class);
        f102678n = l(long[].class);
        f102679o = k(float[].class);
        f102680p = l(float[].class);
        f102681q = k(double[].class);
        f102682r = l(double[].class);
        f102683s = k(Object[].class);
        f102684t = l(Object[].class);
        f102685u = s(m());
        f102688x = (int) (jK & 7);
        f102689y = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private M1() {
    }

    static byte A(byte[] bArr, long j7) {
        return f102669e.g(bArr, f102672h + j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte B(Object obj, long j7) {
        return (byte) ((I(obj, (-4) & j7) >>> ((int) (((~j7) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte C(Object obj, long j7) {
        return (byte) ((I(obj, (-4) & j7) >>> ((int) ((j7 & 3) << 3))) & 255);
    }

    static double D(Object obj, long j7) {
        return f102669e.h(obj, j7);
    }

    static double E(double[] dArr, long j7) {
        return f102669e.h(dArr, f102681q + (j7 * f102682r));
    }

    static float F(Object obj, long j7) {
        return f102669e.i(obj, j7);
    }

    static float G(float[] fArr, long j7) {
        return f102669e.i(fArr, f102679o + (j7 * f102680p));
    }

    static int H(long j7) {
        return f102669e.j(j7);
    }

    static int I(Object obj, long j7) {
        return f102669e.k(obj, j7);
    }

    static int J(int[] iArr, long j7) {
        return f102669e.k(iArr, f102675k + (j7 * f102676l));
    }

    static long K(long j7) {
        return f102669e.l(j7);
    }

    static long L(Object obj, long j7) {
        return f102669e.m(obj, j7);
    }

    static long M(long[] jArr, long j7) {
        return f102669e.m(jArr, f102677m + (j7 * f102678n));
    }

    private static e N() {
        Unsafe unsafe = f102665a;
        if (unsafe == null) {
            return null;
        }
        if (!C6588e.c()) {
            return new d(unsafe);
        }
        if (f102667c) {
            return new c(unsafe);
        }
        if (f102668d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object O(Object obj, long j7) {
        return f102669e.n(obj, j7);
    }

    static Object P(Object[] objArr, long j7) {
        return f102669e.n(objArr, f102683s + (j7 * f102684t));
    }

    static Object Q(Field field) {
        return f102669e.o(field);
    }

    static Unsafe R() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean S() {
        return f102671g;
    }

    static boolean T() {
        return f102670f;
    }

    static boolean U() {
        return f102667c;
    }

    static int V(byte[] bArr, int i7, byte[] bArr2, int i8, int i9) {
        if (i7 < 0 || i8 < 0 || i9 < 0 || i7 + i9 > bArr.length || i8 + i9 > bArr2.length) {
            throw new IndexOutOfBoundsException();
        }
        int i10 = 0;
        if (f102671g) {
            for (int i11 = (f102688x + i7) & 7; i10 < i9 && (i11 & 7) != 0; i11++) {
                if (bArr[i7 + i10] != bArr2[i8 + i10]) {
                    return i10;
                }
                i10++;
            }
            int i12 = ((i9 - i10) & (-8)) + i10;
            while (i10 < i12) {
                long j7 = f102672h;
                long j8 = i10;
                long jL = L(bArr, ((long) i7) + j7 + j8);
                long jL2 = L(bArr2, j7 + ((long) i8) + j8);
                if (jL != jL2) {
                    return i10 + t(jL, jL2);
                }
                i10 += 8;
            }
        }
        while (i10 < i9) {
            if (bArr[i7 + i10] != bArr2[i8 + i10]) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static long W(Field field) {
        return f102669e.p(field);
    }

    static void X(Object obj, long j7, boolean z7) {
        f102669e.q(obj, j7, z7);
    }

    static void Y(boolean[] zArr, long j7, boolean z7) {
        f102669e.q(zArr, f102673i + (j7 * f102674j), z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z(Object obj, long j7, boolean z7) {
        e0(obj, j7, z7 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a0(Object obj, long j7, boolean z7) {
        f0(obj, j7, z7 ? (byte) 1 : (byte) 0);
    }

    static void b0(long j7, byte b7) {
        f102669e.r(j7, b7);
    }

    static void c0(Object obj, long j7, byte b7) {
        f102669e.s(obj, j7, b7);
    }

    static void d0(byte[] bArr, long j7, byte b7) {
        f102669e.s(bArr, f102672h + j7, b7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e0(Object obj, long j7, byte b7) {
        long j8 = (-4) & j7;
        int I7 = I(obj, j8);
        int i7 = ((~((int) j7)) & 3) << 3;
        l0(obj, j8, ((255 & b7) << i7) | (I7 & (~(255 << i7))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f0(Object obj, long j7, byte b7) {
        long j8 = (-4) & j7;
        int i7 = (((int) j7) & 3) << 3;
        l0(obj, j8, ((255 & b7) << i7) | (I(obj, j8) & (~(255 << i7))));
    }

    static void g0(Object obj, long j7, double d7) {
        f102669e.t(obj, j7, d7);
    }

    static void h0(double[] dArr, long j7, double d7) {
        f102669e.t(dArr, f102681q + (j7 * f102682r), d7);
    }

    static long i(ByteBuffer byteBuffer) {
        return f102669e.m(byteBuffer, f102685u);
    }

    static void i0(Object obj, long j7, float f7) {
        f102669e.u(obj, j7, f7);
    }

    static <T> T j(Class<T> cls) {
        try {
            return (T) f102665a.allocateInstance(cls);
        } catch (InstantiationException e7) {
            throw new IllegalStateException(e7);
        }
    }

    static void j0(float[] fArr, long j7, float f7) {
        f102669e.u(fArr, f102679o + (j7 * f102680p), f7);
    }

    private static int k(Class<?> cls) {
        if (f102671g) {
            return f102669e.a(cls);
        }
        return -1;
    }

    static void k0(long j7, int i7) {
        f102669e.v(j7, i7);
    }

    private static int l(Class<?> cls) {
        if (f102671g) {
            return f102669e.b(cls);
        }
        return -1;
    }

    static void l0(Object obj, long j7, int i7) {
        f102669e.w(obj, j7, i7);
    }

    private static Field m() {
        Field fieldR;
        if (C6588e.c() && (fieldR = r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldR;
        }
        Field fieldR2 = r(Buffer.class, "address");
        if (fieldR2 == null || fieldR2.getType() != Long.TYPE) {
            return null;
        }
        return fieldR2;
    }

    static void m0(int[] iArr, long j7, int i7) {
        f102669e.w(iArr, f102675k + (j7 * f102676l), i7);
    }

    static void n(long j7, byte[] bArr, long j8, long j9) {
        f102669e.c(j7, bArr, j8, j9);
    }

    static void n0(long j7, long j8) {
        f102669e.x(j7, j8);
    }

    static void o(byte[] bArr, long j7, long j8, long j9) {
        f102669e.d(bArr, j7, j8, j9);
    }

    static void o0(Object obj, long j7, long j8) {
        f102669e.y(obj, j7, j8);
    }

    static void p(byte[] bArr, long j7, byte[] bArr2, long j8, long j9) {
        System.arraycopy(bArr, (int) j7, bArr2, (int) j8, (int) j9);
    }

    static void p0(long[] jArr, long j7, long j8) {
        f102669e.y(jArr, f102677m + (j7 * f102678n), j8);
    }

    private static boolean q(Class<?> cls) {
        if (!C6588e.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f102666b;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static void q0(Object obj, long j7, Object obj2) {
        f102669e.z(obj, j7, obj2);
    }

    private static Field r(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static void r0(Object[] objArr, long j7, Object obj) {
        f102669e.z(objArr, f102683s + (j7 * f102684t), obj);
    }

    private static long s(Field field) {
        e eVar;
        if (field == null || (eVar = f102669e) == null) {
            return -1L;
        }
        return eVar.p(field);
    }

    private static boolean s0() {
        Unsafe unsafe = f102665a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (C6588e.c()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger.getLogger(M1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    private static int t(long j7, long j8) {
        return (f102689y ? Long.numberOfLeadingZeros(j7 ^ j8) : Long.numberOfTrailingZeros(j7 ^ j8)) >> 3;
    }

    private static boolean t0() {
        Unsafe unsafe = f102665a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (m() == null) {
                return false;
            }
            if (C6588e.c()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            Logger.getLogger(M1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    static boolean u(Object obj, long j7) {
        return f102669e.e(obj, j7);
    }

    static boolean v(boolean[] zArr, long j7) {
        return f102669e.e(zArr, f102673i + (j7 * f102674j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean w(Object obj, long j7) {
        return B(obj, j7) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean x(Object obj, long j7) {
        return C(obj, j7) != 0;
    }

    static byte y(long j7) {
        return f102669e.f(j7);
    }

    static byte z(Object obj, long j7) {
        return f102669e.g(obj, j7);
    }
}
