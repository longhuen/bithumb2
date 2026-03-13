package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class U4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f95906a = Charset.forName(org.apache.commons.lang3.e.f151013b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f95907b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f95908c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f95909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f95910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C6033p4 f95911f;

    static {
        byte[] bArr = new byte[0];
        f95909d = bArr;
        f95910e = ByteBuffer.wrap(bArr);
        int i7 = C6033p4.f96199b;
        C6015n4 c6015n4 = new C6015n4(bArr, 0, 0, false, null);
        try {
            c6015n4.c(0);
            f95911f = c6015n4;
        } catch (zzll e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    public static int a(boolean z7) {
        return z7 ? 1231 : 1237;
    }

    static int b(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            i7 = (i7 * 31) + bArr[i10];
        }
        return i7;
    }

    static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static String d(byte[] bArr) {
        return new String(bArr, f95907b);
    }
}
