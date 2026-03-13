package com.google.zxing.datamatrix.encoder;

import androidx.recyclerview.widget.o;
import org.spongycastle.crypto.tls.CipherSuite;
import org.spongycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f103917c = 301;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f103915a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f103916b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, CipherSuite.TLS_DH_anon_WITH_AES_128_GCM_SHA256, 223, 248, 116, 255, 110, 61}, new int[]{175, 138, com.posicube.reader.d.f118715T, 12, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, CipherSuite.TLS_PSK_WITH_AES_128_GCM_SHA256, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA256, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 83, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384}, new int[]{83, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA256, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA256, 244, 9, 233, 71, CipherSuite.TLS_PSK_WITH_AES_128_GCM_SHA256, 2, 188, 160, 153, 145, 253, 79, 108, 82, 27, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, CipherSuite.TLS_RSA_PSK_WITH_AES_128_GCM_SHA256}, new int[]{52, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, 88, com.posicube.reader.d.f118715T, 109, 39, CipherSuite.TLS_PSK_WITH_NULL_SHA256, 21, 155, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 251, 223, 155, 21, 5, CipherSuite.TLS_RSA_PSK_WITH_AES_128_GCM_SHA256, 254, 124, 12, CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA384, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA256, 96, 50, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256}, new int[]{Primes.SMALL_FACTOR_LIMIT, 231, 43, 97, 71, 96, 103, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256, 37, 151, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, 53, 75, 34, 249, 121, 17, 138, 110, 213, 141, 136, 120, 151, 233, CipherSuite.TLS_PSK_WITH_AES_128_GCM_SHA256, 93, 255}, new int[]{245, 127, 242, 218, 130, o.f.f26872c, 162, CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA384, 102, 120, 84, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 220, 251, 80, CipherSuite.TLS_RSA_PSK_WITH_AES_128_CBC_SHA256, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA256, 59, 25, 225, 98, 81, 112}, new int[]{77, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, CipherSuite.TLS_DH_anon_WITH_AES_256_GCM_SHA384, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, CipherSuite.TLS_PSK_WITH_NULL_SHA384, 226, 5, 9, 5}, new int[]{245, 132, CipherSuite.TLS_RSA_PSK_WITH_AES_128_GCM_SHA256, 223, 96, 32, 117, 22, 238, 133, 238, 231, com.posicube.reader.d.f118715T, 188, 237, 87, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_128_CBC_SHA256, 106, 16, 147, 118, 23, 37, 90, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, com.posicube.reader.d.f118715T, 131, 88, 120, 100, 66, 138, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 240, 82, 44, CipherSuite.TLS_PSK_WITH_NULL_SHA256, 87, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_128_CBC_SHA256, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, com.ahnlab.v3mobileplus.interfaces.i.f33442j0, 29, 232, 144, 238, 22, 150, 201, 117, 62, 207, CipherSuite.TLS_DH_DSS_WITH_AES_128_GCM_SHA256, 13, 137, 245, 127, 67, 247, 28, 155, 43, com.ahnlab.v3mobileplus.interfaces.i.f33442j0, 107, 233, 53, 143, 46}, new int[]{242, 93, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 50, 144, 210, 39, 118, 202, 188, 201, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA256, 143, 108, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA256, 37, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 112, 134, 230, 245, 63, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, o.f.f26872c, 106, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, CipherSuite.TLS_PSK_WITH_NULL_SHA256, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, 4, 107, 232, 7, 94, CipherSuite.TLS_DH_anon_WITH_AES_128_GCM_SHA256, 224, 124, 86, 47, 11, 204}, new int[]{220, 228, CipherSuite.TLS_RSA_PSK_WITH_AES_256_GCM_SHA384, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 158, CipherSuite.TLS_PSK_WITH_NULL_SHA384, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 202, CipherSuite.TLS_DH_anon_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 25, 220, 232, 96, 210, 231, 136, 223, 239, CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA384, 241, 59, 52, CipherSuite.TLS_RSA_PSK_WITH_AES_128_GCM_SHA256, 25, 49, 232, Primes.SMALL_FACTOR_LIMIT, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA256, 64, 54, 108, 153, 132, 63, 96, 103, 82, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f103918d = new int[256];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f103919e = new int[255];

    static {
        int i7 = 1;
        for (int i8 = 0; i8 < 255; i8++) {
            f103919e[i8] = i7;
            f103918d[i7] = i8;
            i7 <<= 1;
            if (i7 >= 256) {
                i7 ^= 301;
            }
        }
    }

    private i() {
    }

    private static String a(CharSequence charSequence, int i7) {
        return b(charSequence, 0, charSequence.length(), i7);
    }

    private static String b(CharSequence charSequence, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = 0;
        while (true) {
            int[] iArr = f103915a;
            if (i12 >= iArr.length) {
                i12 = -1;
                break;
            }
            if (iArr[i12] == i9) {
                break;
            }
            i12++;
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i9);
        }
        int[] iArr2 = f103916b[i12];
        char[] cArr = new char[i9];
        for (int i13 = 0; i13 < i9; i13++) {
            cArr[i13] = 0;
        }
        for (int i14 = i7; i14 < i7 + i8; i14++) {
            int i15 = i9 - 1;
            int iCharAt = cArr[i15] ^ charSequence.charAt(i14);
            while (i15 > 0) {
                if (iCharAt == 0 || (i11 = iArr2[i15]) == 0) {
                    cArr[i15] = cArr[i15 - 1];
                } else {
                    char c7 = cArr[i15 - 1];
                    int[] iArr3 = f103919e;
                    int[] iArr4 = f103918d;
                    cArr[i15] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i11]) % 255] ^ c7);
                }
                i15--;
            }
            if (iCharAt == 0 || (i10 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = f103919e;
                int[] iArr6 = f103918d;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i10]) % 255];
            }
        }
        char[] cArr2 = new char[i9];
        for (int i16 = 0; i16 < i9; i16++) {
            cArr2[i16] = cArr[(i9 - i16) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String c(String str, k kVar) {
        if (str.length() != kVar.b()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb = new StringBuilder(kVar.b() + kVar.d());
        sb.append(str);
        int iG = kVar.g();
        if (iG == 1) {
            sb.append(a(str, kVar.d()));
        } else {
            sb.setLength(sb.capacity());
            int[] iArr = new int[iG];
            int[] iArr2 = new int[iG];
            int[] iArr3 = new int[iG];
            int i7 = 0;
            while (i7 < iG) {
                int i8 = i7 + 1;
                iArr[i7] = kVar.c(i8);
                iArr2[i7] = kVar.e(i8);
                iArr3[i7] = 0;
                if (i7 > 0) {
                    iArr3[i7] = iArr3[i7 - 1] + iArr[i7];
                }
                i7 = i8;
            }
            for (int i9 = 0; i9 < iG; i9++) {
                StringBuilder sb2 = new StringBuilder(iArr[i9]);
                for (int i10 = i9; i10 < kVar.b(); i10 += iG) {
                    sb2.append(str.charAt(i10));
                }
                String strA = a(sb2.toString(), iArr2[i9]);
                int i11 = i9;
                int i12 = 0;
                while (i11 < iArr2[i9] * iG) {
                    sb.setCharAt(kVar.b() + i11, strA.charAt(i12));
                    i11 += iG;
                    i12++;
                }
            }
        }
        return sb.toString();
    }
}
