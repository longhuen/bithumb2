package com.google.zxing.pdf417.encoder;

import com.google.zxing.WriterException;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import kotlin.w0;
import okio.k0;

/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f104377a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f104378b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f104379c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f104380d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f104381e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f104382f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f104383g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f104384h = 900;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f104385i = 901;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f104386j = 902;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f104387k = 913;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f104388l = 924;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f104389m = 925;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f104390n = 926;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f104391o = 927;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f104394r;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f104392p = {oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, kotlin.io.encoding.a.f140210i, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte[] f104393q = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, k0.f150821a, 123, 125, 39, 0};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f104395s = new byte[128];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Charset f104396t = Charset.forName("ISO-8859-1");

    static {
        int i7 = 0;
        byte[] bArr = new byte[128];
        f104394r = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i8 = 0;
        while (true) {
            byte[] bArr2 = f104392p;
            if (i8 >= bArr2.length) {
                break;
            }
            byte b7 = bArr2[i8];
            if (b7 > 0) {
                f104394r[b7] = (byte) i8;
            }
            i8++;
        }
        Arrays.fill(f104395s, (byte) -1);
        while (true) {
            byte[] bArr3 = f104393q;
            if (i7 >= bArr3.length) {
                return;
            }
            byte b8 = bArr3[i7];
            if (b8 > 0) {
                f104395s[b8] = (byte) i7;
            }
            i7++;
        }
    }

    private g() {
    }

    private static int a(String str, int i7, Charset charset) throws WriterException {
        int i8;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i9 = i7;
        while (i9 < length) {
            char cCharAt = str.charAt(i9);
            int i10 = 0;
            while (i10 < 13 && k(cCharAt) && (i8 = i9 + (i10 = i10 + 1)) < length) {
                cCharAt = str.charAt(i8);
            }
            if (i10 >= 13) {
                return i9 - i7;
            }
            char cCharAt2 = str.charAt(i9);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new WriterException("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i9++;
        }
        return i9 - i7;
    }

    private static int b(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = 0;
        if (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            while (k(cCharAt) && i7 < length) {
                i8++;
                i7++;
                if (i7 < length) {
                    cCharAt = charSequence.charAt(i7);
                }
            }
        }
        return i8;
    }

    private static int c(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = i7;
        while (i8 < length) {
            char cCharAt = charSequence.charAt(i8);
            int i9 = 0;
            while (i9 < 13 && k(cCharAt) && i8 < length) {
                i9++;
                i8++;
                if (i8 < length) {
                    cCharAt = charSequence.charAt(i8);
                }
            }
            if (i9 < 13) {
                if (i9 <= 0) {
                    if (!n(charSequence.charAt(i8))) {
                        break;
                    }
                    i8++;
                }
            } else {
                return (i8 - i7) - i9;
            }
        }
        return i8 - i7;
    }

    private static void d(byte[] bArr, int i7, int i8, int i9, StringBuilder sb) {
        int i10;
        if (i8 == 1 && i9 == 0) {
            sb.append((char) 913);
        } else if (i8 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        if (i8 >= 6) {
            char[] cArr = new char[5];
            i10 = i7;
            while ((i7 + i8) - i10 >= 6) {
                long j7 = 0;
                for (int i11 = 0; i11 < 6; i11++) {
                    j7 = (j7 << 8) + ((long) (bArr[i10 + i11] & w0.f144910d));
                }
                for (int i12 = 0; i12 < 5; i12++) {
                    cArr[i12] = (char) (j7 % 900);
                    j7 /= 900;
                }
                for (int i13 = 4; i13 >= 0; i13--) {
                    sb.append(cArr[i13]);
                }
                i10 += 6;
            }
        } else {
            i10 = i7;
        }
        while (i10 < i7 + i8) {
            sb.append((char) (bArr[i10] & w0.f144910d));
            i10++;
        }
    }

    static String e(String str, c cVar, Charset charset) throws WriterException {
        com.google.zxing.common.d dVarA;
        StringBuilder sb = new StringBuilder(str.length());
        if (charset == null) {
            charset = f104396t;
        } else if (!f104396t.equals(charset) && (dVarA = com.google.zxing.common.d.a(charset.name())) != null) {
            h(dVarA.c(), sb);
        }
        int length = str.length();
        if (cVar == c.TEXT) {
            g(str, 0, length, sb, 0);
        } else if (cVar == c.BYTE) {
            byte[] bytes = str.getBytes(charset);
            d(bytes, 0, bytes.length, 1, sb);
        } else if (cVar == c.NUMERIC) {
            sb.append((char) 902);
            f(str, 0, length, sb);
        } else {
            int i7 = 0;
            int iG = 0;
            int i8 = 0;
            while (i7 < length) {
                int iB = b(str, i7);
                if (iB >= 13) {
                    sb.append((char) 902);
                    f(str, i7, iB, sb);
                    i7 += iB;
                    i8 = 2;
                    iG = 0;
                } else {
                    int iC = c(str, i7);
                    if (iC >= 5 || iB == length) {
                        if (i8 != 0) {
                            sb.append((char) 900);
                            iG = 0;
                            i8 = 0;
                        }
                        iG = g(str, i7, iC, sb, iG);
                        i7 += iC;
                    } else {
                        int iA = a(str, i7, charset);
                        if (iA == 0) {
                            iA = 1;
                        }
                        int i9 = iA + i7;
                        byte[] bytes2 = str.substring(i7, i9).getBytes(charset);
                        if (bytes2.length == 1 && i8 == 0) {
                            d(bytes2, 0, 1, 0, sb);
                        } else {
                            d(bytes2, 0, bytes2.length, i8, sb);
                            iG = 0;
                            i8 = 1;
                        }
                        i7 = i9;
                    }
                }
            }
        }
        return sb.toString();
    }

    private static void f(String str, int i7, int i8, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i8 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i9 = 0;
        while (i9 < i8) {
            sb2.setLength(0);
            int iMin = Math.min(44, i8 - i9);
            StringBuilder sb3 = new StringBuilder("1");
            int i10 = i7 + i9;
            sb3.append(str.substring(i10, i10 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i9 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int g(java.lang.CharSequence r16, int r17, int r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.g.g(java.lang.CharSequence, int, int, java.lang.StringBuilder, int):int");
    }

    private static void h(int i7, StringBuilder sb) throws WriterException {
        if (i7 >= 0 && i7 < 900) {
            sb.append((char) 927);
            sb.append((char) i7);
            return;
        }
        if (i7 < 810900) {
            sb.append((char) 926);
            sb.append((char) ((i7 / 900) - 1));
            sb.append((char) (i7 % 900));
        } else if (i7 < 811800) {
            sb.append((char) 925);
            sb.append((char) (810900 - i7));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i7);
        }
    }

    private static boolean i(char c7) {
        if (c7 != ' ') {
            return c7 >= 'a' && c7 <= 'z';
        }
        return true;
    }

    private static boolean j(char c7) {
        if (c7 != ' ') {
            return c7 >= 'A' && c7 <= 'Z';
        }
        return true;
    }

    private static boolean k(char c7) {
        return c7 >= '0' && c7 <= '9';
    }

    private static boolean l(char c7) {
        return f104394r[c7] != -1;
    }

    private static boolean m(char c7) {
        return f104395s[c7] != -1;
    }

    private static boolean n(char c7) {
        if (c7 == '\t' || c7 == '\n' || c7 == '\r') {
            return true;
        }
        return c7 >= ' ' && c7 <= '~';
    }
}
