package com.google.protobuf;

import com.appsflyer.AppsFlyerProperties;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: com.google.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6629s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f103170a = 1024;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f103171b = 16384;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f103172c = 0.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<SoftReference<byte[]>> f103173d = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Class<?> f103174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f103175f;

    static {
        Class<?> clsF = f("java.io.FileOutputStream");
        f103174e = clsF;
        f103175f = c(clsF);
    }

    private C6629s() {
    }

    static void a() {
        f103173d.set(null);
    }

    private static byte[] b() {
        SoftReference<byte[]> softReference = f103173d.get();
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    private static long c(Class<?> cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (M1.S()) {
                return M1.W(cls.getDeclaredField(AppsFlyerProperties.CHANNEL));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    private static byte[] d(int i7) {
        int iMax = Math.max(i7, 1024);
        byte[] bArrB = b();
        if (bArrB == null || e(iMax, bArrB.length)) {
            bArrB = new byte[iMax];
            if (iMax <= 16384) {
                g(bArrB);
            }
        }
        return bArrB;
    }

    private static boolean e(int i7, int i8) {
        return i8 < i7 && ((float) i8) < ((float) i7) * 0.5f;
    }

    private static Class<?> f(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static void g(byte[] bArr) {
        f103173d.set(new SoftReference<>(bArr));
    }

    static void h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!i(byteBuffer, outputStream)) {
                byte[] bArrD = d(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrD.length);
                    byteBuffer.get(bArrD, 0, iMin);
                    outputStream.write(bArrD, 0, iMin);
                }
            }
            byteBuffer.position(iPosition);
        } catch (Throwable th) {
            byteBuffer.position(iPosition);
            throw th;
        }
    }

    private static boolean i(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j7 = f103175f;
        if (j7 < 0 || !f103174e.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) M1.O(outputStream, j7);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}
