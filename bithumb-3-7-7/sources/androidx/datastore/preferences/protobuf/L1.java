package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f20545a = Logger.getLogger(L1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f20546b = R();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f20547c = C1891e.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f20548d = q(Long.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f20549e = q(Integer.TYPE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f20550f = N();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f20551g = t0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f20552h = s0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final long f20553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f20554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f20555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f20556l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f20557m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f20558n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f20559o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f20560p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f20561q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f20562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f20563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f20564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f20565u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f20566v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f20567w = 8;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f20568x = 7;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f20569y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final boolean f20570z;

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
        private static final long f20571b = -1;

        b(Unsafe unsafe) {
            super(unsafe);
        }

        private static int A(long j7) {
            return (int) j7;
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void c(long j7, byte[] bArr, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void d(byte[] bArr, long j7, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public boolean e(Object obj, long j7) {
            return L1.f20570z ? L1.w(obj, j7) : L1.x(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public byte f(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public byte g(Object obj, long j7) {
            return L1.f20570z ? L1.B(obj, j7) : L1.C(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public double h(Object obj, long j7) {
            return Double.longBitsToDouble(m(obj, j7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public float i(Object obj, long j7) {
            return Float.intBitsToFloat(k(obj, j7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public int j(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public long l(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public Object o(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void q(Object obj, long j7, boolean z7) {
            if (L1.f20570z) {
                L1.Z(obj, j7, z7);
            } else {
                L1.a0(obj, j7, z7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void r(long j7, byte b7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void s(Object obj, long j7, byte b7) {
            if (L1.f20570z) {
                L1.e0(obj, j7, b7);
            } else {
                L1.f0(obj, j7, b7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void t(Object obj, long j7, double d7) {
            y(obj, j7, Double.doubleToLongBits(d7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void u(Object obj, long j7, float f7) {
            w(obj, j7, Float.floatToIntBits(f7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void v(long j7, int i7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void x(long j7, long j8) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void c(long j7, byte[] bArr, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void d(byte[] bArr, long j7, long j8, long j9) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public boolean e(Object obj, long j7) {
            return L1.f20570z ? L1.w(obj, j7) : L1.x(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public byte f(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public byte g(Object obj, long j7) {
            return L1.f20570z ? L1.B(obj, j7) : L1.C(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public double h(Object obj, long j7) {
            return Double.longBitsToDouble(m(obj, j7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public float i(Object obj, long j7) {
            return Float.intBitsToFloat(k(obj, j7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public int j(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public long l(long j7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public Object o(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void q(Object obj, long j7, boolean z7) {
            if (L1.f20570z) {
                L1.Z(obj, j7, z7);
            } else {
                L1.a0(obj, j7, z7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void r(long j7, byte b7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void s(Object obj, long j7, byte b7) {
            if (L1.f20570z) {
                L1.e0(obj, j7, b7);
            } else {
                L1.f0(obj, j7, b7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void t(Object obj, long j7, double d7) {
            y(obj, j7, Double.doubleToLongBits(d7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void u(Object obj, long j7, float f7) {
            w(obj, j7, Float.floatToIntBits(f7));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void v(long j7, int i7) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void x(long j7, long j8) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void c(long j7, byte[] bArr, long j8, long j9) {
            this.f20572a.copyMemory((Object) null, j7, bArr, L1.f20553i + j8, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void d(byte[] bArr, long j7, long j8, long j9) {
            this.f20572a.copyMemory(bArr, L1.f20553i + j7, (Object) null, j8, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public boolean e(Object obj, long j7) {
            return this.f20572a.getBoolean(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public byte f(long j7) {
            return this.f20572a.getByte(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public byte g(Object obj, long j7) {
            return this.f20572a.getByte(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public double h(Object obj, long j7) {
            return this.f20572a.getDouble(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public float i(Object obj, long j7) {
            return this.f20572a.getFloat(obj, j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public int j(long j7) {
            return this.f20572a.getInt(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public long l(long j7) {
            return this.f20572a.getLong(j7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public Object o(Field field) {
            return n(this.f20572a.staticFieldBase(field), this.f20572a.staticFieldOffset(field));
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void q(Object obj, long j7, boolean z7) {
            this.f20572a.putBoolean(obj, j7, z7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void r(long j7, byte b7) {
            this.f20572a.putByte(j7, b7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void s(Object obj, long j7, byte b7) {
            this.f20572a.putByte(obj, j7, b7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void t(Object obj, long j7, double d7) {
            this.f20572a.putDouble(obj, j7, d7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void u(Object obj, long j7, float f7) {
            this.f20572a.putFloat(obj, j7, f7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void v(long j7, int i7) {
            this.f20572a.putInt(j7, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.L1.e
        public void x(long j7, long j8) {
            this.f20572a.putLong(j7, j8);
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f20572a;

        e(Unsafe unsafe) {
            this.f20572a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f20572a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f20572a.arrayIndexScale(cls);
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
            return this.f20572a.getInt(obj, j7);
        }

        public abstract long l(long j7);

        public final long m(Object obj, long j7) {
            return this.f20572a.getLong(obj, j7);
        }

        public final Object n(Object obj, long j7) {
            return this.f20572a.getObject(obj, j7);
        }

        public abstract Object o(Field field);

        public final long p(Field field) {
            return this.f20572a.objectFieldOffset(field);
        }

        public abstract void q(Object obj, long j7, boolean z7);

        public abstract void r(long j7, byte b7);

        public abstract void s(Object obj, long j7, byte b7);

        public abstract void t(Object obj, long j7, double d7);

        public abstract void u(Object obj, long j7, float f7);

        public abstract void v(long j7, int i7);

        public final void w(Object obj, long j7, int i7) {
            this.f20572a.putInt(obj, j7, i7);
        }

        public abstract void x(long j7, long j8);

        public final void y(Object obj, long j7, long j8) {
            this.f20572a.putLong(obj, j7, j8);
        }

        public final void z(Object obj, long j7, Object obj2) {
            this.f20572a.putObject(obj, j7, obj2);
        }
    }

    static {
        long jK = k(byte[].class);
        f20553i = jK;
        f20554j = k(boolean[].class);
        f20555k = l(boolean[].class);
        f20556l = k(int[].class);
        f20557m = l(int[].class);
        f20558n = k(long[].class);
        f20559o = l(long[].class);
        f20560p = k(float[].class);
        f20561q = l(float[].class);
        f20562r = k(double[].class);
        f20563s = l(double[].class);
        f20564t = k(Object[].class);
        f20565u = l(Object[].class);
        f20566v = s(m());
        f20569y = (int) (jK & 7);
        f20570z = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private L1() {
    }

    static byte A(byte[] bArr, long j7) {
        return f20550f.g(bArr, f20553i + j7);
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
        return f20550f.h(obj, j7);
    }

    static double E(double[] dArr, long j7) {
        return f20550f.h(dArr, f20562r + (j7 * f20563s));
    }

    static float F(Object obj, long j7) {
        return f20550f.i(obj, j7);
    }

    static float G(float[] fArr, long j7) {
        return f20550f.i(fArr, f20560p + (j7 * f20561q));
    }

    static int H(long j7) {
        return f20550f.j(j7);
    }

    static int I(Object obj, long j7) {
        return f20550f.k(obj, j7);
    }

    static int J(int[] iArr, long j7) {
        return f20550f.k(iArr, f20556l + (j7 * f20557m));
    }

    static long K(long j7) {
        return f20550f.l(j7);
    }

    static long L(Object obj, long j7) {
        return f20550f.m(obj, j7);
    }

    static long M(long[] jArr, long j7) {
        return f20550f.m(jArr, f20558n + (j7 * f20559o));
    }

    private static e N() {
        Unsafe unsafe = f20546b;
        if (unsafe == null) {
            return null;
        }
        if (!C1891e.c()) {
            return new d(unsafe);
        }
        if (f20548d) {
            return new c(unsafe);
        }
        if (f20549e) {
            return new b(unsafe);
        }
        return null;
    }

    static Object O(Object obj, long j7) {
        return f20550f.n(obj, j7);
    }

    static Object P(Object[] objArr, long j7) {
        return f20550f.n(objArr, f20564t + (j7 * f20565u));
    }

    static Object Q(Field field) {
        return f20550f.o(field);
    }

    static Unsafe R() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean S() {
        return f20552h;
    }

    static boolean T() {
        return f20551g;
    }

    static boolean U() {
        return f20548d;
    }

    static int V(byte[] bArr, int i7, byte[] bArr2, int i8, int i9) {
        if (i7 < 0 || i8 < 0 || i9 < 0 || i7 + i9 > bArr.length || i8 + i9 > bArr2.length) {
            throw new IndexOutOfBoundsException();
        }
        int i10 = 0;
        if (f20552h) {
            for (int i11 = (f20569y + i7) & 7; i10 < i9 && (i11 & 7) != 0; i11++) {
                if (bArr[i7 + i10] != bArr2[i8 + i10]) {
                    return i10;
                }
                i10++;
            }
            int i12 = ((i9 - i10) & (-8)) + i10;
            while (i10 < i12) {
                long j7 = f20553i;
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
        return f20550f.p(field);
    }

    static void X(Object obj, long j7, boolean z7) {
        f20550f.q(obj, j7, z7);
    }

    static void Y(boolean[] zArr, long j7, boolean z7) {
        f20550f.q(zArr, f20554j + (j7 * f20555k), z7);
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
        f20550f.r(j7, b7);
    }

    static void c0(Object obj, long j7, byte b7) {
        f20550f.s(obj, j7, b7);
    }

    static void d0(byte[] bArr, long j7, byte b7) {
        f20550f.s(bArr, f20553i + j7, b7);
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
        f20550f.t(obj, j7, d7);
    }

    static void h0(double[] dArr, long j7, double d7) {
        f20550f.t(dArr, f20562r + (j7 * f20563s), d7);
    }

    static long i(ByteBuffer byteBuffer) {
        return f20550f.m(byteBuffer, f20566v);
    }

    static void i0(Object obj, long j7, float f7) {
        f20550f.u(obj, j7, f7);
    }

    static <T> T j(Class<T> cls) {
        try {
            return (T) f20546b.allocateInstance(cls);
        } catch (InstantiationException e7) {
            throw new IllegalStateException(e7);
        }
    }

    static void j0(float[] fArr, long j7, float f7) {
        f20550f.u(fArr, f20560p + (j7 * f20561q), f7);
    }

    private static int k(Class<?> cls) {
        if (f20552h) {
            return f20550f.a(cls);
        }
        return -1;
    }

    static void k0(long j7, int i7) {
        f20550f.v(j7, i7);
    }

    private static int l(Class<?> cls) {
        if (f20552h) {
            return f20550f.b(cls);
        }
        return -1;
    }

    static void l0(Object obj, long j7, int i7) {
        f20550f.w(obj, j7, i7);
    }

    private static Field m() {
        Field fieldR;
        if (C1891e.c() && (fieldR = r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldR;
        }
        Field fieldR2 = r(Buffer.class, "address");
        if (fieldR2 == null || fieldR2.getType() != Long.TYPE) {
            return null;
        }
        return fieldR2;
    }

    static void m0(int[] iArr, long j7, int i7) {
        f20550f.w(iArr, f20556l + (j7 * f20557m), i7);
    }

    static void n(long j7, byte[] bArr, long j8, long j9) {
        f20550f.c(j7, bArr, j8, j9);
    }

    static void n0(long j7, long j8) {
        f20550f.x(j7, j8);
    }

    static void o(byte[] bArr, long j7, long j8, long j9) {
        f20550f.d(bArr, j7, j8, j9);
    }

    static void o0(Object obj, long j7, long j8) {
        f20550f.y(obj, j7, j8);
    }

    static void p(byte[] bArr, long j7, byte[] bArr2, long j8, long j9) {
        System.arraycopy(bArr, (int) j7, bArr2, (int) j8, (int) j9);
    }

    static void p0(long[] jArr, long j7, long j8) {
        f20550f.y(jArr, f20558n + (j7 * f20559o), j8);
    }

    private static boolean q(Class<?> cls) {
        if (!C1891e.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f20547c;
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
        f20550f.z(obj, j7, obj2);
    }

    private static Field r(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static void r0(Object[] objArr, long j7, Object obj) {
        f20550f.z(objArr, f20564t + (j7 * f20565u), obj);
    }

    private static long s(Field field) {
        e eVar;
        if (field == null || (eVar = f20550f) == null) {
            return -1L;
        }
        return eVar.p(field);
    }

    private static boolean s0() {
        Unsafe unsafe = f20546b;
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
            if (C1891e.c()) {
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
            f20545a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    private static int t(long j7, long j8) {
        return (f20570z ? Long.numberOfLeadingZeros(j7 ^ j8) : Long.numberOfTrailingZeros(j7 ^ j8)) >> 3;
    }

    private static boolean t0() {
        Unsafe unsafe = f20546b;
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
            if (C1891e.c()) {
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
            f20545a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    static boolean u(Object obj, long j7) {
        return f20550f.e(obj, j7);
    }

    static boolean v(boolean[] zArr, long j7) {
        return f20550f.e(zArr, f20554j + (j7 * f20555k));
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
        return f20550f.f(j7);
    }

    static byte z(Object obj, long j7) {
        return f20550f.g(obj, j7);
    }
}
