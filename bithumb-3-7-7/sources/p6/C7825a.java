package p6;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xshield.dc;
import java.math.BigInteger;

/* JADX INFO: renamed from: p6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C7825a extends Number implements Comparable<C7825a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f154914f = 65382027393090L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C7825a f154915g = new C7825a(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C7825a f154916h = new C7825a(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C7825a f154917i = new C7825a(1, 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C7825a f154918j = new C7825a(1, 3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C7825a f154919k = new C7825a(2, 3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C7825a f154920l = new C7825a(1, 4);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C7825a f154921m = new C7825a(2, 4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C7825a f154922n = new C7825a(3, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C7825a f154923o = new C7825a(1, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C7825a f154924p = new C7825a(2, 5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C7825a f154925q = new C7825a(3, 5);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C7825a f154926r = new C7825a(4, 5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f154927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f154928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f154929c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient String f154930d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient String f154931e = null;

    private C7825a(int i7, int i8) {
        this.f154927a = i7;
        this.f154928b = i8;
    }

    private static int I(int i7, int i8) {
        long j7 = ((long) i7) - ((long) i8);
        if (j7 < -2147483648L || j7 > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int) j7;
    }

    private static int c(int i7, int i8) {
        long j7 = ((long) i7) + ((long) i8);
        if (j7 < -2147483648L || j7 > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int) j7;
    }

    private C7825a d(C7825a c7825a, boolean z7) {
        if (c7825a == null) {
            throw new IllegalArgumentException("The fraction must not be null");
        }
        if (this.f154927a == 0) {
            return z7 ? c7825a : c7825a.C();
        }
        if (c7825a.f154927a == 0) {
            return this;
        }
        int iW = w(this.f154928b, c7825a.f154928b);
        if (iW == 1) {
            int iY = y(this.f154927a, c7825a.f154928b);
            int iY2 = y(c7825a.f154927a, this.f154928b);
            return new C7825a(z7 ? c(iY, iY2) : I(iY, iY2), z(this.f154928b, c7825a.f154928b));
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(this.f154927a).multiply(BigInteger.valueOf(c7825a.f154928b / iW));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(c7825a.f154927a).multiply(BigInteger.valueOf(this.f154928b / iW));
        BigInteger bigIntegerAdd = z7 ? bigIntegerMultiply.add(bigIntegerMultiply2) : bigIntegerMultiply.subtract(bigIntegerMultiply2);
        int iIntValue = bigIntegerAdd.mod(BigInteger.valueOf(iW)).intValue();
        int iW2 = iIntValue == 0 ? iW : w(iIntValue, iW);
        BigInteger bigIntegerDivide = bigIntegerAdd.divide(BigInteger.valueOf(iW2));
        if (bigIntegerDivide.bitLength() <= 31) {
            return new C7825a(bigIntegerDivide.intValue(), z(this.f154928b / iW, c7825a.f154928b / iW2));
        }
        throw new ArithmeticException("overflow: numerator too large after multiply");
    }

    public static C7825a h(double d7) {
        int i7;
        int i8 = d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1 : 1;
        double dAbs = Math.abs(d7);
        if (dAbs > 2.147483647E9d || Double.isNaN(dAbs)) {
            throw new ArithmeticException(dc.m992(-872655445));
        }
        int i9 = (int) dAbs;
        double d8 = dAbs - ((double) i9);
        int i10 = (int) d8;
        double d9 = d8 - ((double) i10);
        double d10 = d8;
        double d11 = Double.MAX_VALUE;
        int i11 = 1;
        int i12 = 1;
        int i13 = 1;
        double d12 = 1.0d;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int i16 = (int) (d12 / d9);
            double d13 = d12 - (((double) i16) * d9);
            int i17 = (i10 * i11) + i14;
            int i18 = (i10 * i15) + i12;
            double d14 = d9;
            double d15 = d10;
            double dAbs2 = Math.abs(d15 - (((double) i17) / ((double) i18)));
            i7 = i13 + 1;
            if (d11 <= dAbs2 || i18 > 10000 || i18 <= 0 || i7 >= 25) {
                break;
            }
            d11 = dAbs2;
            d10 = d15;
            i12 = i15;
            i13 = i7;
            d9 = d13;
            i15 = i18;
            i10 = i16;
            i14 = i11;
            i11 = i17;
            d12 = d14;
        }
        if (i7 != 25) {
            return v((i11 + (i9 * i15)) * i8, i15);
        }
        throw new ArithmeticException(dc.m991(-624166530));
    }

    public static C7825a i(int i7, int i8) {
        if (i8 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i8 < 0) {
            if (i7 == Integer.MIN_VALUE || i8 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i7 = -i7;
            i8 = -i8;
        }
        return new C7825a(i7, i8);
    }

    public static C7825a k(int i7, int i8, int i9) {
        if (i9 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i9 < 0) {
            throw new ArithmeticException("The denominator must not be negative");
        }
        if (i8 < 0) {
            throw new ArithmeticException("The numerator must not be negative");
        }
        long j7 = i7 < 0 ? (((long) i7) * ((long) i9)) - ((long) i8) : (((long) i7) * ((long) i9)) + ((long) i8);
        if (j7 < -2147483648L || j7 > 2147483647L) {
            throw new ArithmeticException("Numerator too large to represent as an Integer.");
        }
        return new C7825a((int) j7, i9);
    }

    public static C7825a m(String str) {
        if (str == null) {
            throw new IllegalArgumentException(dc.m986(1248763608));
        }
        if (str.indexOf(46) >= 0) {
            return h(Double.parseDouble(str));
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf <= 0) {
            int iIndexOf2 = str.indexOf(47);
            return iIndexOf2 < 0 ? i(Integer.parseInt(str), 1) : i(Integer.parseInt(str.substring(0, iIndexOf2)), Integer.parseInt(str.substring(iIndexOf2 + 1)));
        }
        int i7 = Integer.parseInt(str.substring(0, iIndexOf));
        String strSubstring = str.substring(iIndexOf + 1);
        int iIndexOf3 = strSubstring.indexOf(47);
        if (iIndexOf3 >= 0) {
            return k(i7, Integer.parseInt(strSubstring.substring(0, iIndexOf3)), Integer.parseInt(strSubstring.substring(iIndexOf3 + 1)));
        }
        throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
    }

    public static C7825a v(int i7, int i8) {
        if (i8 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i7 == 0) {
            return f154915g;
        }
        if (i8 == Integer.MIN_VALUE && (i7 & 1) == 0) {
            i7 /= 2;
            i8 /= 2;
        }
        if (i8 < 0) {
            if (i7 == Integer.MIN_VALUE || i8 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i7 = -i7;
            i8 = -i8;
        }
        int iW = w(i7, i8);
        return new C7825a(i7 / iW, i8 / iW);
    }

    private static int w(int i7, int i8) {
        int i9;
        String strM998 = dc.m998(2054333871);
        if (i7 == 0 || i8 == 0) {
            if (i7 == Integer.MIN_VALUE || i8 == Integer.MIN_VALUE) {
                throw new ArithmeticException(strM998);
            }
            return Math.abs(i7) + Math.abs(i8);
        }
        if (Math.abs(i7) == 1 || Math.abs(i8) == 1) {
            return 1;
        }
        if (i7 > 0) {
            i7 = -i7;
        }
        if (i8 > 0) {
            i8 = -i8;
        }
        int i10 = 0;
        while (true) {
            i9 = i7 & 1;
            if (i9 != 0 || (i8 & 1) != 0 || i10 >= 31) {
                break;
            }
            i7 /= 2;
            i8 /= 2;
            i10++;
        }
        if (i10 == 31) {
            throw new ArithmeticException(strM998);
        }
        int i11 = i9 == 1 ? i8 : -(i7 / 2);
        while (true) {
            if ((i11 & 1) == 0) {
                i11 /= 2;
            } else {
                if (i11 > 0) {
                    i7 = -i11;
                } else {
                    i8 = i11;
                }
                i11 = (i8 - i7) / 2;
                if (i11 == 0) {
                    return (-i7) * (1 << i10);
                }
            }
        }
    }

    private static int y(int i7, int i8) {
        long j7 = ((long) i7) * ((long) i8);
        if (j7 < -2147483648L || j7 > 2147483647L) {
            throw new ArithmeticException("overflow: mul");
        }
        return (int) j7;
    }

    private static int z(int i7, int i8) {
        long j7 = ((long) i7) * ((long) i8);
        if (j7 <= 2147483647L) {
            return (int) j7;
        }
        throw new ArithmeticException("overflow: mulPos");
    }

    public C7825a B(C7825a c7825a) {
        if (c7825a == null) {
            throw new IllegalArgumentException(dc.m997(-718817035));
        }
        int i7 = this.f154927a;
        if (i7 == 0 || c7825a.f154927a == 0) {
            return f154915g;
        }
        int iW = w(i7, c7825a.f154928b);
        int iW2 = w(c7825a.f154927a, this.f154928b);
        return v(y(this.f154927a / iW, c7825a.f154927a / iW2), z(this.f154928b / iW2, c7825a.f154928b / iW));
    }

    public C7825a C() {
        int i7 = this.f154927a;
        if (i7 != Integer.MIN_VALUE) {
            return new C7825a(-i7, this.f154928b);
        }
        throw new ArithmeticException(dc.m992(-872654293));
    }

    public C7825a D(int i7) {
        if (i7 == 1) {
            return this;
        }
        if (i7 == 0) {
            return f154916h;
        }
        if (i7 < 0) {
            return i7 == Integer.MIN_VALUE ? x().D(2).D(-(i7 / 2)) : x().D(-i7);
        }
        C7825a c7825aB = B(this);
        return i7 % 2 == 0 ? c7825aB.D(i7 / 2) : c7825aB.D(i7 / 2).B(this);
    }

    public C7825a E() {
        int i7 = this.f154927a;
        if (i7 == 0) {
            C7825a c7825a = f154915g;
            return equals(c7825a) ? this : c7825a;
        }
        int iW = w(Math.abs(i7), this.f154928b);
        return iW == 1 ? this : i(this.f154927a / iW, this.f154928b / iW);
    }

    public C7825a J(C7825a c7825a) {
        return d(c7825a, false);
    }

    public String K() {
        if (this.f154931e == null) {
            int i7 = this.f154927a;
            if (i7 == 0) {
                this.f154931e = dc.m991(-622200666);
            } else {
                int i8 = this.f154928b;
                if (i7 == i8) {
                    this.f154931e = dc.m990(1113219521);
                } else if (i7 == i8 * (-1)) {
                    this.f154931e = dc.m991(-622552866);
                } else {
                    if (i7 > 0) {
                        i7 = -i7;
                    }
                    if (i7 < (-i8)) {
                        int iS = s();
                        if (iS == 0) {
                            this.f154931e = Integer.toString(u());
                        } else {
                            StringBuilder sb = new StringBuilder(32);
                            sb.append(u());
                            sb.append(' ');
                            sb.append(iS);
                            sb.append('/');
                            sb.append(g());
                            this.f154931e = sb.toString();
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder(32);
                        sb2.append(n());
                        sb2.append('/');
                        sb2.append(g());
                        this.f154931e = sb2.toString();
                    }
                }
            }
        }
        return this.f154931e;
    }

    public C7825a a() {
        return this.f154927a >= 0 ? this : C();
    }

    public C7825a b(C7825a c7825a) {
        return d(c7825a, true);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return ((double) this.f154927a) / ((double) this.f154928b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7825a c7825a) {
        if (this == c7825a) {
            return 0;
        }
        int i7 = this.f154927a;
        int i8 = c7825a.f154927a;
        if (i7 == i8 && this.f154928b == c7825a.f154928b) {
            return 0;
        }
        long j7 = ((long) i7) * ((long) c7825a.f154928b);
        long j8 = ((long) i8) * ((long) this.f154928b);
        if (j7 == j8) {
            return 0;
        }
        return j7 < j8 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7825a)) {
            return false;
        }
        C7825a c7825a = (C7825a) obj;
        return n() == c7825a.n() && g() == c7825a.g();
    }

    public C7825a f(C7825a c7825a) {
        if (c7825a == null) {
            throw new IllegalArgumentException("The fraction must not be null");
        }
        if (c7825a.f154927a != 0) {
            return B(c7825a.x());
        }
        throw new ArithmeticException("The fraction to divide by must not be zero");
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f154927a / this.f154928b;
    }

    public int g() {
        return this.f154928b;
    }

    public int hashCode() {
        if (this.f154929c == 0) {
            this.f154929c = ((n() + 629) * 37) + g();
        }
        return this.f154929c;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f154927a / this.f154928b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.f154927a) / ((long) this.f154928b);
    }

    public int n() {
        return this.f154927a;
    }

    public int s() {
        return Math.abs(this.f154927a % this.f154928b);
    }

    public String toString() {
        if (this.f154930d == null) {
            StringBuilder sb = new StringBuilder(32);
            sb.append(n());
            sb.append('/');
            sb.append(g());
            this.f154930d = sb.toString();
        }
        return this.f154930d;
    }

    public int u() {
        return this.f154927a / this.f154928b;
    }

    public C7825a x() {
        int i7 = this.f154927a;
        if (i7 == 0) {
            throw new ArithmeticException(dc.m992(-872653789));
        }
        if (i7 != Integer.MIN_VALUE) {
            return i7 < 0 ? new C7825a(-this.f154928b, -i7) : new C7825a(this.f154928b, i7);
        }
        throw new ArithmeticException(dc.m991(-624167402));
    }
}
