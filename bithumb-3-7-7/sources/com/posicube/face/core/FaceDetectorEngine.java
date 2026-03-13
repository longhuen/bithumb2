package com.posicube.face.core;

import com.xshield.dc;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class FaceDetectorEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f118318a;

    public static DetectedFace a(long j7, String str, String str2, int i7, int i8, int i9) {
        if (f118318a) {
            return detectFaceFile(j7, str, str2, i7, i8 < 0 ? 0 : i8, i9);
        }
        return new DetectedFace();
    }

    public static DetectedFace b(long j7, byte[] bArr, ArrayList<Byte> arrayList, int i7, int i8, int i9) {
        return f118318a ? detectFaceBuffer(j7, bArr, arrayList, i7, i8, i9) : new DetectedFace();
    }

    public static long c(String str) {
        if (f118318a) {
            return getDetector(str);
        }
        return 0L;
    }

    public static boolean d() {
        return f118318a;
    }

    private static native DetectedFace detectFaceBuffer(long j7, byte[] bArr, ArrayList<Byte> arrayList, int i7, int i8, int i9);

    private static native DetectedFace detectFaceFile(long j7, String str, String str2, int i7, int i8, int i9);

    public static boolean e() {
        if (!f118318a) {
            try {
                String str = "idcr_scanner";
                if (System.getProperty("os.name").toLowerCase().contains("win")) {
                    str = "libidcr_scanner";
                }
                System.loadLibrary(str);
                f118318a = true;
            } catch (UnsatisfiedLinkError e7) {
                System.err.println(dc.m998(2051868975) + e7.getMessage());
            }
        }
        return d();
    }

    public static void f(long j7) {
        if (f118318a) {
            releaseDetector(j7);
        }
    }

    private static native long getDetector(String str);

    private static native void releaseDetector(long j7);
}
