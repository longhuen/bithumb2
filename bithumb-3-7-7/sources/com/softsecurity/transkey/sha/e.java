package com.softsecurity.transkey.sha;

import org.spongycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f127107e = (char) Integer.parseInt(com.softsecurity.transkey.pattern.zhanghai.f.e("BEBEBECD"), 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char f127108f = (char) Integer.parseInt(com.softsecurity.transkey.util.a.h(",#,#-\"-\""), 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char f127103a = (char) Integer.parseInt(com.softsecurity.transkey.pattern.zhanghai.f.e("BECDCDCD"), 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char f127106d = (char) Integer.parseInt(com.softsecurity.transkey.util.a.h("-\"-\"-\",#"), 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char f127109g = (char) Integer.parseInt(com.softsecurity.transkey.pattern.zhanghai.f.e("CDCDBEBE"), 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f127105c = (char) Integer.parseInt(com.softsecurity.transkey.util.a.h("-\",#,#,#"), 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f127104b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    public String a(byte[] bArr) {
        int i7;
        int i8;
        StringBuffer stringBuffer = new StringBuffer(((int) (((double) bArr.length) * 1.34d)) + 3);
        int i9 = 0;
        char c7 = 0;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            i9 %= 8;
            while (i9 < 8) {
                if (i9 == 0) {
                    i7 = ((char) (bArr[i10] & f127106d)) >>> 2;
                } else if (i9 == 2) {
                    i7 = bArr[i10] & f127103a;
                } else if (i9 != 4) {
                    if (i9 == 6) {
                        c7 = (char) (((char) (bArr[i10] & f127107e)) << 4);
                        int i11 = i10 + 1;
                        if (i11 < bArr.length) {
                            i8 = (bArr[i11] & f127109g) >>> 4;
                            i7 = c7 | i8;
                        }
                    }
                    i9 += 6;
                    stringBuffer.append(f127104b[c7]);
                } else {
                    c7 = (char) (((char) (bArr[i10] & f127108f)) << 2);
                    int i12 = i10 + 1;
                    if (i12 < bArr.length) {
                        i8 = (bArr[i12] & f127105c) >>> 6;
                        i7 = c7 | i8;
                    } else {
                        i9 += 6;
                        stringBuffer.append(f127104b[c7]);
                    }
                }
                c7 = (char) i7;
                i9 += 6;
                stringBuffer.append(f127104b[c7]);
            }
        }
        if (stringBuffer.length() % 4 != 0) {
            int length = 4 - (stringBuffer.length() % 4);
            while (length > 0) {
                length--;
                stringBuffer.append(com.softsecurity.transkey.util.a.h("."));
            }
        }
        return stringBuffer.toString();
    }
}
