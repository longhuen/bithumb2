package p6;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xshield.dc;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.apache.commons.lang3.t;

/* JADX INFO: renamed from: p6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C7827c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Long f154932a = new Long(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Long f154933b = new Long(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Long f154934c = new Long(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Integer f154935d = new Integer(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Integer f154936e = new Integer(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f154937f = new Integer(-1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Short f154938g = new Short((short) 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Short f154939h = new Short((short) 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Short f154940i = new Short((short) -1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Byte f154941j = (byte) 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Byte f154942k = (byte) 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Byte f154943l = (byte) -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Double f154944m = new Double(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Double f154945n = new Double(1.0d);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Double f154946o = new Double(-1.0d);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Float f154947p = new Float(0.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Float f154948q = new Float(1.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Float f154949r = new Float(-1.0f);

    public static float A(float f7, float f8, float f9) {
        return Math.min(Math.min(f7, f8), f9);
    }

    public static float B(float[] fArr) {
        if (fArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (fArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        float f7 = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            if (Float.isNaN(fArr[i7])) {
                return Float.NaN;
            }
            float f8 = fArr[i7];
            if (f8 < f7) {
                f7 = f8;
            }
        }
        return f7;
    }

    public static int C(int i7, int i8, int i9) {
        if (i8 < i7) {
            i7 = i8;
        }
        return i9 < i7 ? i9 : i7;
    }

    public static int D(int[] iArr) {
        if (iArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        int i7 = iArr[0];
        for (int i8 = 1; i8 < iArr.length; i8++) {
            int i9 = iArr[i8];
            if (i9 < i7) {
                i7 = i9;
            }
        }
        return i7;
    }

    public static long E(long j7, long j8, long j9) {
        if (j8 < j7) {
            j7 = j8;
        }
        return j9 < j7 ? j9 : j7;
    }

    public static long F(long[] jArr) {
        if (jArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (jArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        long j7 = jArr[0];
        for (int i7 = 1; i7 < jArr.length; i7++) {
            long j8 = jArr[i7];
            if (j8 < j7) {
                j7 = j8;
            }
        }
        return j7;
    }

    public static short G(short s7, short s8, short s9) {
        if (s8 < s7) {
            s7 = s8;
        }
        return s9 < s7 ? s9 : s7;
    }

    public static short H(short[] sArr) {
        if (sArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (sArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        short s7 = sArr[0];
        for (int i7 = 1; i7 < sArr.length; i7++) {
            short s8 = sArr[i7];
            if (s8 < s7) {
                s7 = s8;
            }
        }
        return s7;
    }

    public static byte I(String str) {
        return J(str, (byte) 0);
    }

    public static byte J(String str, byte b7) {
        if (str == null) {
            return b7;
        }
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b7;
        }
    }

    public static double K(String str) {
        return L(str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    public static double L(String str, double d7) {
        if (str == null) {
            return d7;
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d7;
        }
    }

    public static float M(String str) {
        return N(str, 0.0f);
    }

    public static float N(String str, float f7) {
        if (str == null) {
            return f7;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f7;
        }
    }

    public static int O(String str) {
        return P(str, 0);
    }

    public static int P(String str, int i7) {
        if (str == null) {
            return i7;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i7;
        }
    }

    public static long Q(String str) {
        return R(str, 0L);
    }

    public static long R(String str, long j7) {
        if (str == null) {
            return j7;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j7;
        }
    }

    public static short S(String str) {
        return T(str, (short) 0);
    }

    public static short T(String str, short s7) {
        if (str == null) {
            return s7;
        }
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s7;
        }
    }

    public static BigDecimal a(String str) {
        if (str == null) {
            return null;
        }
        if (t.e0(str)) {
            throw new NumberFormatException(dc.m986(1248761816));
        }
        return new BigDecimal(str);
    }

    public static BigInteger b(String str) {
        if (str == null) {
            return null;
        }
        return new BigInteger(str);
    }

    public static Double c(String str) {
        if (str == null) {
            return null;
        }
        return Double.valueOf(str);
    }

    public static Float d(String str) {
        if (str == null) {
            return null;
        }
        return Float.valueOf(str);
    }

    public static Integer e(String str) {
        if (str == null) {
            return null;
        }
        return Integer.decode(str);
    }

    public static Long f(String str) {
        if (str == null) {
            return null;
        }
        return Long.valueOf(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f1, code lost:
    
        if (r1 == 'l') goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0138 A[Catch: NumberFormatException -> 0x0143, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x0143, blocks: (B:73:0x012e, B:75:0x0138), top: B:136:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d A[Catch: NumberFormatException -> 0x0159, TRY_LEAVE, TryCatch #6 {NumberFormatException -> 0x0159, blocks: (B:80:0x0143, B:82:0x014d), top: B:144:0x0143 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Number g(java.lang.String r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p6.C7827c.g(java.lang.String):java.lang.Number");
    }

    private static boolean h(String str) {
        if (str == null) {
            return true;
        }
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) != '0') {
                return false;
            }
        }
        return str.length() > 0;
    }

    public static boolean i(String str) {
        if (t.f0(str)) {
            return false;
        }
        for (int i7 = 0; i7 < str.length(); i7++) {
            if (!Character.isDigit(str.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0065, code lost:
    
        if (r3 >= r0.length) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0067, code lost:
    
        r0 = r0[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0069, code lost:
    
        if (r0 < '0') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006b, code lost:
    
        if (r0 > '9') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006d, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x006e, code lost:
    
        if (r0 == 'e') goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0070, code lost:
    
        if (r0 != 'E') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0073, code lost:
    
        if (r0 != '.') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0075, code lost:
    
        if (r14 != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0077, code lost:
    
        if (r13 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x007a, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x007c, code lost:
    
        if (r11 != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0080, code lost:
    
        if (r0 == 'd') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0084, code lost:
    
        if (r0 == 'D') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0086, code lost:
    
        if (r0 == 'f') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x008a, code lost:
    
        if (r0 != 'F') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x008c, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008f, code lost:
    
        if (r0 == 'l') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0093, code lost:
    
        if (r0 != 'L') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0096, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0097, code lost:
    
        if (r12 == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0099, code lost:
    
        if (r13 != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x009b, code lost:
    
        if (r14 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x009d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x009f, code lost:
    
        if (r11 != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00a1, code lost:
    
        if (r12 == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00a3, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00bb, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p6.C7827c.j(java.lang.String):boolean");
    }

    public static byte k(byte b7, byte b8, byte b9) {
        if (b8 > b7) {
            b7 = b8;
        }
        return b9 > b7 ? b9 : b7;
    }

    public static byte l(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        byte b7 = bArr[0];
        for (int i7 = 1; i7 < bArr.length; i7++) {
            byte b8 = bArr[i7];
            if (b8 > b7) {
                b7 = b8;
            }
        }
        return b7;
    }

    public static double m(double d7, double d8, double d9) {
        return Math.max(Math.max(d7, d8), d9);
    }

    public static double n(double[] dArr) {
        if (dArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (dArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        double d7 = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            if (Double.isNaN(dArr[i7])) {
                return Double.NaN;
            }
            double d8 = dArr[i7];
            if (d8 > d7) {
                d7 = d8;
            }
        }
        return d7;
    }

    public static float o(float f7, float f8, float f9) {
        return Math.max(Math.max(f7, f8), f9);
    }

    public static float p(float[] fArr) {
        if (fArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (fArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        float f7 = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            if (Float.isNaN(fArr[i7])) {
                return Float.NaN;
            }
            float f8 = fArr[i7];
            if (f8 > f7) {
                f7 = f8;
            }
        }
        return f7;
    }

    public static int q(int i7, int i8, int i9) {
        if (i8 > i7) {
            i7 = i8;
        }
        return i9 > i7 ? i9 : i7;
    }

    public static int r(int[] iArr) {
        if (iArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        int i7 = iArr[0];
        for (int i8 = 1; i8 < iArr.length; i8++) {
            int i9 = iArr[i8];
            if (i9 > i7) {
                i7 = i9;
            }
        }
        return i7;
    }

    public static long s(long j7, long j8, long j9) {
        if (j8 > j7) {
            j7 = j8;
        }
        return j9 > j7 ? j9 : j7;
    }

    public static long t(long[] jArr) {
        if (jArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (jArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        long j7 = jArr[0];
        for (int i7 = 1; i7 < jArr.length; i7++) {
            long j8 = jArr[i7];
            if (j8 > j7) {
                j7 = j8;
            }
        }
        return j7;
    }

    public static short u(short s7, short s8, short s9) {
        if (s8 > s7) {
            s7 = s8;
        }
        return s9 > s7 ? s9 : s7;
    }

    public static short v(short[] sArr) {
        if (sArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (sArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        short s7 = sArr[0];
        for (int i7 = 1; i7 < sArr.length; i7++) {
            short s8 = sArr[i7];
            if (s8 > s7) {
                s7 = s8;
            }
        }
        return s7;
    }

    public static byte w(byte b7, byte b8, byte b9) {
        if (b8 < b7) {
            b7 = b8;
        }
        return b9 < b7 ? b9 : b7;
    }

    public static byte x(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        byte b7 = bArr[0];
        for (int i7 = 1; i7 < bArr.length; i7++) {
            byte b8 = bArr[i7];
            if (b8 < b7) {
                b7 = b8;
            }
        }
        return b7;
    }

    public static double y(double d7, double d8, double d9) {
        return Math.min(Math.min(d7, d8), d9);
    }

    public static double z(double[] dArr) {
        if (dArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (dArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        double d7 = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            if (Double.isNaN(dArr[i7])) {
                return Double.NaN;
            }
            double d8 = dArr[i7];
            if (d8 < d7) {
                d7 = d8;
            }
        }
        return d7;
    }
}
