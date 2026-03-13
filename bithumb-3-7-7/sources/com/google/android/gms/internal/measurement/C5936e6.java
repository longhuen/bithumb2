package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5936e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f96045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f96046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f96047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC5927d6 f96048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f96049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f96050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f96051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f96052h;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    static {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C5936e6.<clinit>():void");
    }

    private C5936e6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i7 = W3.f95957a;
        try {
            Class cls2 = f96046b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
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

    static boolean B(Object obj, long j7) {
        return f96048d.g(obj, j7);
    }

    static boolean C() {
        return f96050f;
    }

    static boolean D() {
        return f96049e;
    }

    private static int E(Class cls) {
        if (f96050f) {
            return f96048d.f96037a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f96050f) {
            return f96048d.f96037a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i7 = W3.f95957a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j7, byte b7) {
        AbstractC5927d6 abstractC5927d6 = f96048d;
        long j8 = (-4) & j7;
        int i7 = abstractC5927d6.f96037a.getInt(obj, j8);
        int i8 = ((~((int) j7)) & 3) << 3;
        abstractC5927d6.f96037a.putInt(obj, j8, ((255 & b7) << i8) | (i7 & (~(255 << i8))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j7, byte b7) {
        AbstractC5927d6 abstractC5927d6 = f96048d;
        long j8 = (-4) & j7;
        int i7 = (((int) j7) & 3) << 3;
        abstractC5927d6.f96037a.putInt(obj, j8, ((255 & b7) << i7) | (abstractC5927d6.f96037a.getInt(obj, j8) & (~(255 << i7))));
    }

    static double f(Object obj, long j7) {
        return f96048d.a(obj, j7);
    }

    static float g(Object obj, long j7) {
        return f96048d.b(obj, j7);
    }

    static int h(Object obj, long j7) {
        return f96048d.f96037a.getInt(obj, j7);
    }

    static long i(Object obj, long j7) {
        return f96048d.f96037a.getLong(obj, j7);
    }

    static Object j(Class cls) {
        try {
            return f96045a.allocateInstance(cls);
        } catch (InstantiationException e7) {
            throw new IllegalStateException(e7);
        }
    }

    static Object k(Object obj, long j7) {
        return f96048d.f96037a.getObject(obj, j7);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C5900a6());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(C5936e6.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j7, boolean z7) {
        f96048d.c(obj, j7, z7);
    }

    static void s(byte[] bArr, long j7, byte b7) {
        f96048d.d(bArr, f96051g + j7, b7);
    }

    static void t(Object obj, long j7, double d7) {
        f96048d.e(obj, j7, d7);
    }

    static void u(Object obj, long j7, float f7) {
        f96048d.f(obj, j7, f7);
    }

    static void v(Object obj, long j7, int i7) {
        f96048d.f96037a.putInt(obj, j7, i7);
    }

    static void w(Object obj, long j7, long j8) {
        f96048d.f96037a.putLong(obj, j7, j8);
    }

    static void x(Object obj, long j7, Object obj2) {
        f96048d.f96037a.putObject(obj, j7, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j7) {
        return ((byte) ((f96048d.f96037a.getInt(obj, (-4) & j7) >>> ((int) (((~j7) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j7) {
        return ((byte) ((f96048d.f96037a.getInt(obj, (-4) & j7) >>> ((int) ((j7 & 3) << 3))) & 255)) != 0;
    }
}
