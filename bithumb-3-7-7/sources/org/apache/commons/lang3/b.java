package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f150897a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f150898b = new Class[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f150899c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f150900d = new long[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Long[] f150901e = new Long[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f150902f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer[] f150903g = new Integer[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final short[] f150904h = new short[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Short[] f150905i = new Short[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f150906j = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Byte[] f150907k = new Byte[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final double[] f150908l = new double[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Double[] f150909m = new Double[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float[] f150910n = new float[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Float[] f150911o = new Float[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean[] f150912p = new boolean[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Boolean[] f150913q = new Boolean[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final char[] f150914r = new char[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Character[] f150915s = new Character[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f150916t = -1;

    public static short[] A(short[] sArr, short... sArr2) {
        if (sArr == null) {
            return J(sArr2);
        }
        if (sArr2 == null) {
            return J(sArr);
        }
        short[] sArr3 = new short[sArr.length + sArr2.length];
        System.arraycopy(sArr, 0, sArr3, 0, sArr.length);
        System.arraycopy(sArr2, 0, sArr3, sArr.length, sArr2.length);
        return sArr3;
    }

    public static boolean A0(boolean[] zArr) {
        return zArr == null || zArr.length == 0;
    }

    public static Integer[] A1(Integer[] numArr) {
        return (numArr == null || numArr.length == 0) ? f150903g : numArr;
    }

    public static Long[] A2(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        if (jArr.length == 0) {
            return f150901e;
        }
        Long[] lArr = new Long[jArr.length];
        for (int i7 = 0; i7 < jArr.length; i7++) {
            lArr[i7] = Long.valueOf(jArr[i7]);
        }
        return lArr;
    }

    public static boolean[] B(boolean[] zArr, boolean... zArr2) {
        if (zArr == null) {
            return K(zArr2);
        }
        if (zArr2 == null) {
            return K(zArr);
        }
        boolean[] zArr3 = new boolean[zArr.length + zArr2.length];
        System.arraycopy(zArr, 0, zArr3, 0, zArr.length);
        System.arraycopy(zArr2, 0, zArr3, zArr.length, zArr2.length);
        return zArr3;
    }

    public static boolean B0(Object obj, Object obj2) {
        return new org.apache.commons.lang3.builder.c().g(obj, obj2).w();
    }

    public static Long[] B1(Long[] lArr) {
        return (lArr == null || lArr.length == 0) ? f150901e : lArr;
    }

    public static Short[] B2(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        if (sArr.length == 0) {
            return f150905i;
        }
        Short[] shArr = new Short[sArr.length];
        for (int i7 = 0; i7 < sArr.length; i7++) {
            shArr[i7] = Short.valueOf(sArr[i7]);
        }
        return shArr;
    }

    public static byte[] C(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static boolean C0(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? false : true;
    }

    public static Object[] C1(Object[] objArr) {
        return (objArr == null || objArr.length == 0) ? f150897a : objArr;
    }

    public static byte[] C2(Byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f150906j;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr2[i7] = bArr[i7].byteValue();
        }
        return bArr2;
    }

    public static char[] D(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return (char[]) cArr.clone();
    }

    public static boolean D0(char[] cArr) {
        return (cArr == null || cArr.length == 0) ? false : true;
    }

    public static Short[] D1(Short[] shArr) {
        return (shArr == null || shArr.length == 0) ? f150905i : shArr;
    }

    public static byte[] D2(Byte[] bArr, byte b7) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f150906j;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            Byte b8 = bArr[i7];
            bArr2[i7] = b8 == null ? b7 : b8.byteValue();
        }
        return bArr2;
    }

    public static double[] E(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        return (double[]) dArr.clone();
    }

    public static boolean E0(double[] dArr) {
        return (dArr == null || dArr.length == 0) ? false : true;
    }

    public static String[] E1(String[] strArr) {
        return (strArr == null || strArr.length == 0) ? f150899c : strArr;
    }

    public static char[] E2(Character[] chArr) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return f150914r;
        }
        char[] cArr = new char[chArr.length];
        for (int i7 = 0; i7 < chArr.length; i7++) {
            cArr[i7] = chArr[i7].charValue();
        }
        return cArr;
    }

    public static float[] F(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        return (float[]) fArr.clone();
    }

    public static boolean F0(float[] fArr) {
        return (fArr == null || fArr.length == 0) ? false : true;
    }

    public static short[] F1(short[] sArr) {
        return (sArr == null || sArr.length == 0) ? f150904h : sArr;
    }

    public static char[] F2(Character[] chArr, char c7) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return f150914r;
        }
        char[] cArr = new char[chArr.length];
        for (int i7 = 0; i7 < chArr.length; i7++) {
            Character ch = chArr[i7];
            cArr[i7] = ch == null ? c7 : ch.charValue();
        }
        return cArr;
    }

    public static int[] G(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    public static boolean G0(int[] iArr) {
        return (iArr == null || iArr.length == 0) ? false : true;
    }

    public static boolean[] G1(boolean[] zArr) {
        return (zArr == null || zArr.length == 0) ? f150912p : zArr;
    }

    public static double[] G2(Double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return f150908l;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            dArr2[i7] = dArr[i7].doubleValue();
        }
        return dArr2;
    }

    public static long[] H(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return (long[]) jArr.clone();
    }

    public static boolean H0(long[] jArr) {
        return (jArr == null || jArr.length == 0) ? false : true;
    }

    private static Object H1(Object obj, int i7) {
        int iW = W(obj);
        if (i7 < 0 || i7 >= iW) {
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Length: " + iW);
        }
        int i8 = iW - 1;
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i8);
        System.arraycopy(obj, 0, objNewInstance, 0, i7);
        if (i7 < i8) {
            System.arraycopy(obj, i7 + 1, objNewInstance, i7, (iW - i7) - 1);
        }
        return objNewInstance;
    }

    public static double[] H2(Double[] dArr, double d7) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return f150908l;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            Double d8 = dArr[i7];
            dArr2[i7] = d8 == null ? d7 : d8.doubleValue();
        }
        return dArr2;
    }

    public static <T> T[] I(T[] tArr) {
        if (tArr == null) {
            return null;
        }
        return (T[]) ((Object[]) tArr.clone());
    }

    public static <T> boolean I0(T[] tArr) {
        return (tArr == null || tArr.length == 0) ? false : true;
    }

    public static byte[] I1(byte[] bArr, int i7) {
        return (byte[]) H1(bArr, i7);
    }

    public static float[] I2(Float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return f150910n;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            fArr2[i7] = fArr[i7].floatValue();
        }
        return fArr2;
    }

    public static short[] J(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static boolean J0(short[] sArr) {
        return (sArr == null || sArr.length == 0) ? false : true;
    }

    public static char[] J1(char[] cArr, int i7) {
        return (char[]) H1(cArr, i7);
    }

    public static float[] J2(Float[] fArr, float f7) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return f150910n;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            Float f8 = fArr[i7];
            fArr2[i7] = f8 == null ? f7 : f8.floatValue();
        }
        return fArr2;
    }

    public static boolean[] K(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        return (boolean[]) zArr.clone();
    }

    public static boolean K0(boolean[] zArr) {
        return (zArr == null || zArr.length == 0) ? false : true;
    }

    public static double[] K1(double[] dArr, int i7) {
        return (double[]) H1(dArr, i7);
    }

    public static int[] K2(Integer[] numArr) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return f150902f;
        }
        int[] iArr = new int[numArr.length];
        for (int i7 = 0; i7 < numArr.length; i7++) {
            iArr[i7] = numArr[i7].intValue();
        }
        return iArr;
    }

    public static boolean L(byte[] bArr, byte b7) {
        return Y(bArr, b7) != -1;
    }

    public static boolean L0(byte[] bArr, byte[] bArr2) {
        if (bArr == null && bArr2 != null && bArr2.length > 0) {
            return false;
        }
        if (bArr2 != null || bArr == null || bArr.length <= 0) {
            return bArr == null || bArr2 == null || bArr.length == bArr2.length;
        }
        return false;
    }

    public static float[] L1(float[] fArr, int i7) {
        return (float[]) H1(fArr, i7);
    }

    public static int[] L2(Integer[] numArr, int i7) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return f150902f;
        }
        int[] iArr = new int[numArr.length];
        for (int i8 = 0; i8 < numArr.length; i8++) {
            Integer num = numArr[i8];
            iArr[i8] = num == null ? i7 : num.intValue();
        }
        return iArr;
    }

    public static boolean M(char[] cArr, char c7) {
        return a0(cArr, c7) != -1;
    }

    public static boolean M0(char[] cArr, char[] cArr2) {
        if (cArr == null && cArr2 != null && cArr2.length > 0) {
            return false;
        }
        if (cArr2 != null || cArr == null || cArr.length <= 0) {
            return cArr == null || cArr2 == null || cArr.length == cArr2.length;
        }
        return false;
    }

    public static int[] M1(int[] iArr, int i7) {
        return (int[]) H1(iArr, i7);
    }

    public static long[] M2(Long[] lArr) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return f150900d;
        }
        long[] jArr = new long[lArr.length];
        for (int i7 = 0; i7 < lArr.length; i7++) {
            jArr[i7] = lArr[i7].longValue();
        }
        return jArr;
    }

    public static boolean N(double[] dArr, double d7) {
        return c0(dArr, d7) != -1;
    }

    public static boolean N0(double[] dArr, double[] dArr2) {
        if (dArr == null && dArr2 != null && dArr2.length > 0) {
            return false;
        }
        if (dArr2 != null || dArr == null || dArr.length <= 0) {
            return dArr == null || dArr2 == null || dArr.length == dArr2.length;
        }
        return false;
    }

    public static long[] N1(long[] jArr, int i7) {
        return (long[]) H1(jArr, i7);
    }

    public static long[] N2(Long[] lArr, long j7) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return f150900d;
        }
        long[] jArr = new long[lArr.length];
        for (int i7 = 0; i7 < lArr.length; i7++) {
            Long l7 = lArr[i7];
            jArr[i7] = l7 == null ? j7 : l7.longValue();
        }
        return jArr;
    }

    public static boolean O(double[] dArr, double d7, double d8) {
        return f0(dArr, d7, 0, d8) != -1;
    }

    public static boolean O0(float[] fArr, float[] fArr2) {
        if (fArr == null && fArr2 != null && fArr2.length > 0) {
            return false;
        }
        if (fArr2 != null || fArr == null || fArr.length <= 0) {
            return fArr == null || fArr2 == null || fArr.length == fArr2.length;
        }
        return false;
    }

    public static <T> T[] O1(T[] tArr, int i7) {
        return (T[]) ((Object[]) H1(tArr, i7));
    }

    public static short[] O2(Short[] shArr) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return f150904h;
        }
        short[] sArr = new short[shArr.length];
        for (int i7 = 0; i7 < shArr.length; i7++) {
            sArr[i7] = shArr[i7].shortValue();
        }
        return sArr;
    }

    public static boolean P(float[] fArr, float f7) {
        return g0(fArr, f7) != -1;
    }

    public static boolean P0(int[] iArr, int[] iArr2) {
        if (iArr == null && iArr2 != null && iArr2.length > 0) {
            return false;
        }
        if (iArr2 != null || iArr == null || iArr.length <= 0) {
            return iArr == null || iArr2 == null || iArr.length == iArr2.length;
        }
        return false;
    }

    public static short[] P1(short[] sArr, int i7) {
        return (short[]) H1(sArr, i7);
    }

    public static short[] P2(Short[] shArr, short s7) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return f150904h;
        }
        short[] sArr = new short[shArr.length];
        for (int i7 = 0; i7 < shArr.length; i7++) {
            Short sh = shArr[i7];
            sArr[i7] = sh == null ? s7 : sh.shortValue();
        }
        return sArr;
    }

    public static boolean Q(int[] iArr, int i7) {
        return i0(iArr, i7) != -1;
    }

    public static boolean Q0(long[] jArr, long[] jArr2) {
        if (jArr == null && jArr2 != null && jArr2.length > 0) {
            return false;
        }
        if (jArr2 != null || jArr == null || jArr.length <= 0) {
            return jArr == null || jArr2 == null || jArr.length == jArr2.length;
        }
        return false;
    }

    public static boolean[] Q1(boolean[] zArr, int i7) {
        return (boolean[]) H1(zArr, i7);
    }

    public static boolean[] Q2(Boolean[] boolArr) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return f150912p;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i7 = 0; i7 < boolArr.length; i7++) {
            zArr[i7] = boolArr[i7].booleanValue();
        }
        return zArr;
    }

    public static boolean R(long[] jArr, long j7) {
        return k0(jArr, j7) != -1;
    }

    public static boolean R0(Object[] objArr, Object[] objArr2) {
        if (objArr == null && objArr2 != null && objArr2.length > 0) {
            return false;
        }
        if (objArr2 != null || objArr == null || objArr.length <= 0) {
            return objArr == null || objArr2 == null || objArr.length == objArr2.length;
        }
        return false;
    }

    public static byte[] R1(byte[] bArr, byte b7) {
        int iY = Y(bArr, b7);
        return iY == -1 ? C(bArr) : I1(bArr, iY);
    }

    public static boolean[] R2(Boolean[] boolArr, boolean z7) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return f150912p;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i7 = 0; i7 < boolArr.length; i7++) {
            Boolean bool = boolArr[i7];
            zArr[i7] = bool == null ? z7 : bool.booleanValue();
        }
        return zArr;
    }

    public static boolean S(Object[] objArr, Object obj) {
        return m0(objArr, obj) != -1;
    }

    public static boolean S0(short[] sArr, short[] sArr2) {
        if (sArr == null && sArr2 != null && sArr2.length > 0) {
            return false;
        }
        if (sArr2 != null || sArr == null || sArr.length <= 0) {
            return sArr == null || sArr2 == null || sArr.length == sArr2.length;
        }
        return false;
    }

    public static char[] S1(char[] cArr, char c7) {
        int iA0 = a0(cArr, c7);
        return iA0 == -1 ? D(cArr) : J1(cArr, iA0);
    }

    public static String S2(Object obj) {
        return T2(obj, "{}");
    }

    public static boolean T(short[] sArr, short s7) {
        return o0(sArr, s7) != -1;
    }

    public static boolean T0(boolean[] zArr, boolean[] zArr2) {
        if (zArr == null && zArr2 != null && zArr2.length > 0) {
            return false;
        }
        if (zArr2 != null || zArr == null || zArr.length <= 0) {
            return zArr == null || zArr2 == null || zArr.length == zArr2.length;
        }
        return false;
    }

    public static double[] T1(double[] dArr, double d7) {
        int iC0 = c0(dArr, d7);
        return iC0 == -1 ? E(dArr) : K1(dArr, iC0);
    }

    public static String T2(Object obj, String str) {
        return obj == null ? str : new org.apache.commons.lang3.builder.h(obj, org.apache.commons.lang3.builder.i.f150940z).g(obj).toString();
    }

    public static boolean U(boolean[] zArr, boolean z7) {
        return q0(zArr, z7) != -1;
    }

    public static boolean U0(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        return obj.getClass().getName().equals(obj2.getClass().getName());
    }

    public static float[] U1(float[] fArr, float f7) {
        int iG0 = g0(fArr, f7);
        return iG0 == -1 ? F(fArr) : L1(fArr, iG0);
    }

    private static Object V(Object obj, Class<?> cls) {
        if (obj == null) {
            return Array.newInstance(cls, 1);
        }
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length + 1);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        return objNewInstance;
    }

    public static int V0(byte[] bArr, byte b7) {
        return W0(bArr, b7, Integer.MAX_VALUE);
    }

    public static int[] V1(int[] iArr, int i7) {
        int iI0 = i0(iArr, i7);
        return iI0 == -1 ? G(iArr) : M1(iArr, iI0);
    }

    public static int W(Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    public static int W0(byte[] bArr, byte b7, int i7) {
        if (bArr == null || i7 < 0) {
            return -1;
        }
        if (i7 >= bArr.length) {
            i7 = bArr.length - 1;
        }
        while (i7 >= 0) {
            if (b7 == bArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static long[] W1(long[] jArr, long j7) {
        int iK0 = k0(jArr, j7);
        return iK0 == -1 ? H(jArr) : N1(jArr, iK0);
    }

    public static int X(Object obj) {
        return new org.apache.commons.lang3.builder.d().g(obj).E();
    }

    public static int X0(char[] cArr, char c7) {
        return Y0(cArr, c7, Integer.MAX_VALUE);
    }

    public static <T> T[] X1(T[] tArr, Object obj) {
        int iM0 = m0(tArr, obj);
        return iM0 == -1 ? (T[]) I(tArr) : (T[]) O1(tArr, iM0);
    }

    public static int Y(byte[] bArr, byte b7) {
        return Z(bArr, b7, 0);
    }

    public static int Y0(char[] cArr, char c7, int i7) {
        if (cArr == null || i7 < 0) {
            return -1;
        }
        if (i7 >= cArr.length) {
            i7 = cArr.length - 1;
        }
        while (i7 >= 0) {
            if (c7 == cArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static short[] Y1(short[] sArr, short s7) {
        int iO0 = o0(sArr, s7);
        return iO0 == -1 ? J(sArr) : P1(sArr, iO0);
    }

    public static int Z(byte[] bArr, byte b7, int i7) {
        if (bArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < bArr.length) {
            if (b7 == bArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int Z0(double[] dArr, double d7) {
        return b1(dArr, d7, Integer.MAX_VALUE);
    }

    public static boolean[] Z1(boolean[] zArr, boolean z7) {
        int iQ0 = q0(zArr, z7);
        return iQ0 == -1 ? K(zArr) : Q1(zArr, iQ0);
    }

    private static Object a(Object obj, int i7, Object obj2, Class<?> cls) {
        if (obj == null) {
            if (i7 == 0) {
                Object objNewInstance = Array.newInstance(cls, 1);
                Array.set(objNewInstance, 0, obj2);
                return objNewInstance;
            }
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Length: 0");
        }
        int length = Array.getLength(obj);
        if (i7 > length || i7 < 0) {
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Length: " + length);
        }
        Object objNewInstance2 = Array.newInstance(cls, length + 1);
        System.arraycopy(obj, 0, objNewInstance2, 0, i7);
        Array.set(objNewInstance2, i7, obj2);
        if (i7 < length) {
            System.arraycopy(obj, i7, objNewInstance2, i7 + 1, length - i7);
        }
        return objNewInstance2;
    }

    public static int a0(char[] cArr, char c7) {
        return b0(cArr, c7, 0);
    }

    public static int a1(double[] dArr, double d7, double d8) {
        return c1(dArr, d7, Integer.MAX_VALUE, d8);
    }

    public static void a2(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int length = bArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            byte b7 = bArr[length];
            bArr[length] = bArr[i7];
            bArr[i7] = b7;
            length--;
        }
    }

    public static byte[] b(byte[] bArr, byte b7) {
        byte[] bArr2 = (byte[]) V(bArr, Byte.TYPE);
        bArr2[bArr2.length - 1] = b7;
        return bArr2;
    }

    public static int b0(char[] cArr, char c7, int i7) {
        if (cArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < cArr.length) {
            if (c7 == cArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int b1(double[] dArr, double d7, int i7) {
        if (u0(dArr) || i7 < 0) {
            return -1;
        }
        if (i7 >= dArr.length) {
            i7 = dArr.length - 1;
        }
        while (i7 >= 0) {
            if (d7 == dArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static void b2(char[] cArr) {
        if (cArr == null) {
            return;
        }
        int length = cArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            char c7 = cArr[length];
            cArr[length] = cArr[i7];
            cArr[i7] = c7;
            length--;
        }
    }

    public static byte[] c(byte[] bArr, int i7, byte b7) {
        return (byte[]) a(bArr, i7, Byte.valueOf(b7), Byte.TYPE);
    }

    public static int c0(double[] dArr, double d7) {
        return e0(dArr, d7, 0);
    }

    public static int c1(double[] dArr, double d7, int i7, double d8) {
        if (u0(dArr) || i7 < 0) {
            return -1;
        }
        if (i7 >= dArr.length) {
            i7 = dArr.length - 1;
        }
        double d9 = d7 - d8;
        double d10 = d7 + d8;
        while (i7 >= 0) {
            double d11 = dArr[i7];
            if (d11 >= d9 && d11 <= d10) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static void c2(double[] dArr) {
        if (dArr == null) {
            return;
        }
        int length = dArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            double d7 = dArr[length];
            dArr[length] = dArr[i7];
            dArr[i7] = d7;
            length--;
        }
    }

    public static char[] d(char[] cArr, char c7) {
        char[] cArr2 = (char[]) V(cArr, Character.TYPE);
        cArr2[cArr2.length - 1] = c7;
        return cArr2;
    }

    public static int d0(double[] dArr, double d7, double d8) {
        return f0(dArr, d7, 0, d8);
    }

    public static int d1(float[] fArr, float f7) {
        return e1(fArr, f7, Integer.MAX_VALUE);
    }

    public static void d2(float[] fArr) {
        if (fArr == null) {
            return;
        }
        int length = fArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            float f7 = fArr[length];
            fArr[length] = fArr[i7];
            fArr[i7] = f7;
            length--;
        }
    }

    public static char[] e(char[] cArr, int i7, char c7) {
        return (char[]) a(cArr, i7, Character.valueOf(c7), Character.TYPE);
    }

    public static int e0(double[] dArr, double d7, int i7) {
        if (u0(dArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < dArr.length) {
            if (d7 == dArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int e1(float[] fArr, float f7, int i7) {
        if (v0(fArr) || i7 < 0) {
            return -1;
        }
        if (i7 >= fArr.length) {
            i7 = fArr.length - 1;
        }
        while (i7 >= 0) {
            if (f7 == fArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static void e2(int[] iArr) {
        if (iArr == null) {
            return;
        }
        int length = iArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            int i8 = iArr[length];
            iArr[length] = iArr[i7];
            iArr[i7] = i8;
            length--;
        }
    }

    public static double[] f(double[] dArr, double d7) {
        double[] dArr2 = (double[]) V(dArr, Double.TYPE);
        dArr2[dArr2.length - 1] = d7;
        return dArr2;
    }

    public static int f0(double[] dArr, double d7, int i7, double d8) {
        if (u0(dArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        double d9 = d7 - d8;
        double d10 = d7 + d8;
        while (i7 < dArr.length) {
            double d11 = dArr[i7];
            if (d11 >= d9 && d11 <= d10) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int f1(int[] iArr, int i7) {
        return g1(iArr, i7, Integer.MAX_VALUE);
    }

    public static void f2(long[] jArr) {
        if (jArr == null) {
            return;
        }
        int length = jArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            long j7 = jArr[length];
            jArr[length] = jArr[i7];
            jArr[i7] = j7;
            length--;
        }
    }

    public static double[] g(double[] dArr, int i7, double d7) {
        return (double[]) a(dArr, i7, Double.valueOf(d7), Double.TYPE);
    }

    public static int g0(float[] fArr, float f7) {
        return h0(fArr, f7, 0);
    }

    public static int g1(int[] iArr, int i7, int i8) {
        if (iArr == null || i8 < 0) {
            return -1;
        }
        if (i8 >= iArr.length) {
            i8 = iArr.length - 1;
        }
        while (i8 >= 0) {
            if (i7 == iArr[i8]) {
                return i8;
            }
            i8--;
        }
        return -1;
    }

    public static void g2(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            Object obj = objArr[length];
            objArr[length] = objArr[i7];
            objArr[i7] = obj;
            length--;
        }
    }

    public static float[] h(float[] fArr, float f7) {
        float[] fArr2 = (float[]) V(fArr, Float.TYPE);
        fArr2[fArr2.length - 1] = f7;
        return fArr2;
    }

    public static int h0(float[] fArr, float f7, int i7) {
        if (v0(fArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < fArr.length) {
            if (f7 == fArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int h1(long[] jArr, long j7) {
        return i1(jArr, j7, Integer.MAX_VALUE);
    }

    public static void h2(short[] sArr) {
        if (sArr == null) {
            return;
        }
        int length = sArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            short s7 = sArr[length];
            sArr[length] = sArr[i7];
            sArr[i7] = s7;
            length--;
        }
    }

    public static float[] i(float[] fArr, int i7, float f7) {
        return (float[]) a(fArr, i7, Float.valueOf(f7), Float.TYPE);
    }

    public static int i0(int[] iArr, int i7) {
        return j0(iArr, i7, 0);
    }

    public static int i1(long[] jArr, long j7, int i7) {
        if (jArr == null || i7 < 0) {
            return -1;
        }
        if (i7 >= jArr.length) {
            i7 = jArr.length - 1;
        }
        while (i7 >= 0) {
            if (j7 == jArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static void i2(boolean[] zArr) {
        if (zArr == null) {
            return;
        }
        int length = zArr.length - 1;
        for (int i7 = 0; length > i7; i7++) {
            boolean z7 = zArr[length];
            zArr[length] = zArr[i7];
            zArr[i7] = z7;
            length--;
        }
    }

    public static int[] j(int[] iArr, int i7) {
        int[] iArr2 = (int[]) V(iArr, Integer.TYPE);
        iArr2[iArr2.length - 1] = i7;
        return iArr2;
    }

    public static int j0(int[] iArr, int i7, int i8) {
        if (iArr == null) {
            return -1;
        }
        if (i8 < 0) {
            i8 = 0;
        }
        while (i8 < iArr.length) {
            if (i7 == iArr[i8]) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    public static int j1(Object[] objArr, Object obj) {
        return k1(objArr, obj, Integer.MAX_VALUE);
    }

    public static byte[] j2(byte[] bArr, int i7, int i8) {
        if (bArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > bArr.length) {
            i8 = bArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150906j;
        }
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return bArr2;
    }

    public static int[] k(int[] iArr, int i7, int i8) {
        return (int[]) a(iArr, i7, Integer.valueOf(i8), Integer.TYPE);
    }

    public static int k0(long[] jArr, long j7) {
        return l0(jArr, j7, 0);
    }

    public static int k1(Object[] objArr, Object obj, int i7) {
        if (objArr == null || i7 < 0) {
            return -1;
        }
        if (i7 >= objArr.length) {
            i7 = objArr.length - 1;
        }
        if (obj == null) {
            while (i7 >= 0) {
                if (objArr[i7] == null) {
                    return i7;
                }
                i7--;
            }
        } else if (objArr.getClass().getComponentType().isInstance(obj)) {
            while (i7 >= 0) {
                if (obj.equals(objArr[i7])) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static char[] k2(char[] cArr, int i7, int i8) {
        if (cArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > cArr.length) {
            i8 = cArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150914r;
        }
        char[] cArr2 = new char[i9];
        System.arraycopy(cArr, i7, cArr2, 0, i9);
        return cArr2;
    }

    public static long[] l(long[] jArr, int i7, long j7) {
        return (long[]) a(jArr, i7, Long.valueOf(j7), Long.TYPE);
    }

    public static int l0(long[] jArr, long j7, int i7) {
        if (jArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < jArr.length) {
            if (j7 == jArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int l1(short[] sArr, short s7) {
        return m1(sArr, s7, Integer.MAX_VALUE);
    }

    public static double[] l2(double[] dArr, int i7, int i8) {
        if (dArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > dArr.length) {
            i8 = dArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150908l;
        }
        double[] dArr2 = new double[i9];
        System.arraycopy(dArr, i7, dArr2, 0, i9);
        return dArr2;
    }

    public static long[] m(long[] jArr, long j7) {
        long[] jArr2 = (long[]) V(jArr, Long.TYPE);
        jArr2[jArr2.length - 1] = j7;
        return jArr2;
    }

    public static int m0(Object[] objArr, Object obj) {
        return n0(objArr, obj, 0);
    }

    public static int m1(short[] sArr, short s7, int i7) {
        if (sArr == null || i7 < 0) {
            return -1;
        }
        if (i7 >= sArr.length) {
            i7 = sArr.length - 1;
        }
        while (i7 >= 0) {
            if (s7 == sArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static float[] m2(float[] fArr, int i7, int i8) {
        if (fArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > fArr.length) {
            i8 = fArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150910n;
        }
        float[] fArr2 = new float[i9];
        System.arraycopy(fArr, i7, fArr2, 0, i9);
        return fArr2;
    }

    public static <T> T[] n(T[] tArr, int i7, T t7) {
        Class<?> componentType;
        if (tArr != null) {
            componentType = tArr.getClass().getComponentType();
        } else {
            if (t7 == null) {
                throw new IllegalArgumentException("Array and element cannot both be null");
            }
            componentType = t7.getClass();
        }
        return (T[]) ((Object[]) a(tArr, i7, t7, componentType));
    }

    public static int n0(Object[] objArr, Object obj, int i7) {
        if (objArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (obj == null) {
            while (i7 < objArr.length) {
                if (objArr[i7] == null) {
                    return i7;
                }
                i7++;
            }
        } else if (objArr.getClass().getComponentType().isInstance(obj)) {
            while (i7 < objArr.length) {
                if (obj.equals(objArr[i7])) {
                    return i7;
                }
                i7++;
            }
        }
        return -1;
    }

    public static int n1(boolean[] zArr, boolean z7) {
        return o1(zArr, z7, Integer.MAX_VALUE);
    }

    public static int[] n2(int[] iArr, int i7, int i8) {
        if (iArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > iArr.length) {
            i8 = iArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150902f;
        }
        int[] iArr2 = new int[i9];
        System.arraycopy(iArr, i7, iArr2, 0, i9);
        return iArr2;
    }

    public static <T> T[] o(T[] tArr, T t7) {
        Class<?> cls;
        if (tArr != null) {
            cls = tArr.getClass();
        } else {
            if (t7 == null) {
                throw new IllegalArgumentException("Arguments cannot both be null");
            }
            cls = t7.getClass();
        }
        T[] tArr2 = (T[]) ((Object[]) V(tArr, cls));
        tArr2[tArr2.length - 1] = t7;
        return tArr2;
    }

    public static int o0(short[] sArr, short s7) {
        return p0(sArr, s7, 0);
    }

    public static int o1(boolean[] zArr, boolean z7, int i7) {
        if (A0(zArr) || i7 < 0) {
            return -1;
        }
        if (i7 >= zArr.length) {
            i7 = zArr.length - 1;
        }
        while (i7 >= 0) {
            if (z7 == zArr[i7]) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static long[] o2(long[] jArr, int i7, int i8) {
        if (jArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > jArr.length) {
            i8 = jArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150900d;
        }
        long[] jArr2 = new long[i9];
        System.arraycopy(jArr, i7, jArr2, 0, i9);
        return jArr2;
    }

    public static short[] p(short[] sArr, int i7, short s7) {
        return (short[]) a(sArr, i7, Short.valueOf(s7), Short.TYPE);
    }

    public static int p0(short[] sArr, short s7, int i7) {
        if (sArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < sArr.length) {
            if (s7 == sArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static byte[] p1(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? f150906j : bArr;
    }

    public static <T> T[] p2(T[] tArr, int i7, int i8) {
        if (tArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > tArr.length) {
            i8 = tArr.length;
        }
        int i9 = i8 - i7;
        Class<?> componentType = tArr.getClass().getComponentType();
        if (i9 <= 0) {
            return (T[]) ((Object[]) Array.newInstance(componentType, 0));
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(componentType, i9));
        System.arraycopy(tArr, i7, tArr2, 0, i9);
        return tArr2;
    }

    public static short[] q(short[] sArr, short s7) {
        short[] sArr2 = (short[]) V(sArr, Short.TYPE);
        sArr2[sArr2.length - 1] = s7;
        return sArr2;
    }

    public static int q0(boolean[] zArr, boolean z7) {
        return r0(zArr, z7, 0);
    }

    public static char[] q1(char[] cArr) {
        return (cArr == null || cArr.length == 0) ? f150914r : cArr;
    }

    public static short[] q2(short[] sArr, int i7, int i8) {
        if (sArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > sArr.length) {
            i8 = sArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150904h;
        }
        short[] sArr2 = new short[i9];
        System.arraycopy(sArr, i7, sArr2, 0, i9);
        return sArr2;
    }

    public static boolean[] r(boolean[] zArr, int i7, boolean z7) {
        return (boolean[]) a(zArr, i7, Boolean.valueOf(z7), Boolean.TYPE);
    }

    public static int r0(boolean[] zArr, boolean z7, int i7) {
        if (A0(zArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < zArr.length) {
            if (z7 == zArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static double[] r1(double[] dArr) {
        return (dArr == null || dArr.length == 0) ? f150908l : dArr;
    }

    public static boolean[] r2(boolean[] zArr, int i7, int i8) {
        if (zArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > zArr.length) {
            i8 = zArr.length;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return f150912p;
        }
        boolean[] zArr2 = new boolean[i9];
        System.arraycopy(zArr, i7, zArr2, 0, i9);
        return zArr2;
    }

    public static boolean[] s(boolean[] zArr, boolean z7) {
        boolean[] zArr2 = (boolean[]) V(zArr, Boolean.TYPE);
        zArr2[zArr2.length - 1] = z7;
        return zArr2;
    }

    public static boolean s0(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    public static float[] s1(float[] fArr) {
        return (fArr == null || fArr.length == 0) ? f150910n : fArr;
    }

    public static <T> T[] s2(T... tArr) {
        return tArr;
    }

    public static byte[] t(byte[] bArr, byte... bArr2) {
        if (bArr == null) {
            return C(bArr2);
        }
        if (bArr2 == null) {
            return C(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static boolean t0(char[] cArr) {
        return cArr == null || cArr.length == 0;
    }

    public static int[] t1(int[] iArr) {
        return (iArr == null || iArr.length == 0) ? f150902f : iArr;
    }

    public static Map<Object, Object> t2(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        HashMap map = new HashMap((int) (((double) objArr.length) * 1.5d));
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                map.put(entry.getKey(), entry.getValue());
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Array element " + i7 + ", '" + obj + "', is neither of type Map.Entry nor an Array");
                }
                Object[] objArr2 = (Object[]) obj;
                if (objArr2.length < 2) {
                    throw new IllegalArgumentException("Array element " + i7 + ", '" + obj + "', has a length less than 2");
                }
                map.put(objArr2[0], objArr2[1]);
            }
        }
        return map;
    }

    public static char[] u(char[] cArr, char... cArr2) {
        if (cArr == null) {
            return D(cArr2);
        }
        if (cArr2 == null) {
            return D(cArr);
        }
        char[] cArr3 = new char[cArr.length + cArr2.length];
        System.arraycopy(cArr, 0, cArr3, 0, cArr.length);
        System.arraycopy(cArr2, 0, cArr3, cArr.length, cArr2.length);
        return cArr3;
    }

    public static boolean u0(double[] dArr) {
        return dArr == null || dArr.length == 0;
    }

    public static long[] u1(long[] jArr) {
        return (jArr == null || jArr.length == 0) ? f150900d : jArr;
    }

    public static Boolean[] u2(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        if (zArr.length == 0) {
            return f150913q;
        }
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i7 = 0; i7 < zArr.length; i7++) {
            boolArr[i7] = zArr[i7] ? Boolean.TRUE : Boolean.FALSE;
        }
        return boolArr;
    }

    public static double[] v(double[] dArr, double... dArr2) {
        if (dArr == null) {
            return E(dArr2);
        }
        if (dArr2 == null) {
            return E(dArr);
        }
        double[] dArr3 = new double[dArr.length + dArr2.length];
        System.arraycopy(dArr, 0, dArr3, 0, dArr.length);
        System.arraycopy(dArr2, 0, dArr3, dArr.length, dArr2.length);
        return dArr3;
    }

    public static boolean v0(float[] fArr) {
        return fArr == null || fArr.length == 0;
    }

    public static Boolean[] v1(Boolean[] boolArr) {
        return (boolArr == null || boolArr.length == 0) ? f150913q : boolArr;
    }

    public static Byte[] v2(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f150907k;
        }
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr2[i7] = Byte.valueOf(bArr[i7]);
        }
        return bArr2;
    }

    public static float[] w(float[] fArr, float... fArr2) {
        if (fArr == null) {
            return F(fArr2);
        }
        if (fArr2 == null) {
            return F(fArr);
        }
        float[] fArr3 = new float[fArr.length + fArr2.length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        return fArr3;
    }

    public static boolean w0(int[] iArr) {
        return iArr == null || iArr.length == 0;
    }

    public static Byte[] w1(Byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? f150907k : bArr;
    }

    public static Character[] w2(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length == 0) {
            return f150915s;
        }
        Character[] chArr = new Character[cArr.length];
        for (int i7 = 0; i7 < cArr.length; i7++) {
            chArr[i7] = Character.valueOf(cArr[i7]);
        }
        return chArr;
    }

    public static int[] x(int[] iArr, int... iArr2) {
        if (iArr == null) {
            return G(iArr2);
        }
        if (iArr2 == null) {
            return G(iArr);
        }
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        return iArr3;
    }

    public static boolean x0(long[] jArr) {
        return jArr == null || jArr.length == 0;
    }

    public static Character[] x1(Character[] chArr) {
        return (chArr == null || chArr.length == 0) ? f150915s : chArr;
    }

    public static Double[] x2(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return f150909m;
        }
        Double[] dArr2 = new Double[dArr.length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            dArr2[i7] = Double.valueOf(dArr[i7]);
        }
        return dArr2;
    }

    public static long[] y(long[] jArr, long... jArr2) {
        if (jArr == null) {
            return H(jArr2);
        }
        if (jArr2 == null) {
            return H(jArr);
        }
        long[] jArr3 = new long[jArr.length + jArr2.length];
        System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
        System.arraycopy(jArr2, 0, jArr3, jArr.length, jArr2.length);
        return jArr3;
    }

    public static boolean y0(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    public static Double[] y1(Double[] dArr) {
        return (dArr == null || dArr.length == 0) ? f150909m : dArr;
    }

    public static Float[] y2(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return f150911o;
        }
        Float[] fArr2 = new Float[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            fArr2[i7] = Float.valueOf(fArr[i7]);
        }
        return fArr2;
    }

    public static <T> T[] z(T[] tArr, T... tArr2) {
        if (tArr == null) {
            return (T[]) I(tArr2);
        }
        if (tArr2 == null) {
            return (T[]) I(tArr);
        }
        Class<?> componentType = tArr.getClass().getComponentType();
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(componentType, tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        try {
            System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
            return tArr3;
        } catch (ArrayStoreException e7) {
            Class<?> componentType2 = tArr2.getClass().getComponentType();
            if (componentType.isAssignableFrom(componentType2)) {
                throw e7;
            }
            throw new IllegalArgumentException("Cannot store " + componentType2.getName() + " in an array of " + componentType.getName(), e7);
        }
    }

    public static boolean z0(short[] sArr) {
        return sArr == null || sArr.length == 0;
    }

    public static Float[] z1(Float[] fArr) {
        return (fArr == null || fArr.length == 0) ? f150911o : fArr;
    }

    public static Integer[] z2(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        if (iArr.length == 0) {
            return f150903g;
        }
        Integer[] numArr = new Integer[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            numArr[i7] = Integer.valueOf(iArr[i7]);
        }
        return numArr;
    }
}
