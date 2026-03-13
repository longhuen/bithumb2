package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes5.dex */
public final class s<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f137653f = -1640531527;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float f137654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f137655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f137656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f137657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    T[] f137658e;

    public s() {
        this(16, 0.75f);
    }

    static int c(int i7) {
        int i8 = i7 * f137653f;
        return i8 ^ (i8 >>> 16);
    }

    public boolean a(T t7) {
        T t8;
        T[] tArr = this.f137658e;
        int i7 = this.f137655b;
        int iC = c(t7.hashCode()) & i7;
        T t9 = tArr[iC];
        if (t9 != null) {
            if (t9.equals(t7)) {
                return false;
            }
            do {
                iC = (iC + 1) & i7;
                t8 = tArr[iC];
                if (t8 == null) {
                }
            } while (!t8.equals(t7));
            return false;
        }
        tArr[iC] = t7;
        int i8 = this.f137656c + 1;
        this.f137656c = i8;
        if (i8 >= this.f137657d) {
            d();
        }
        return true;
    }

    public Object[] b() {
        return this.f137658e;
    }

    void d() {
        T t7;
        T[] tArr = this.f137658e;
        int length = tArr.length;
        int i7 = length << 1;
        int i8 = i7 - 1;
        T[] tArr2 = (T[]) new Object[i7];
        int i9 = this.f137656c;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                this.f137655b = i8;
                this.f137657d = (int) (i7 * this.f137654a);
                this.f137658e = tArr2;
                return;
            }
            do {
                length--;
                t7 = tArr[length];
            } while (t7 == null);
            int iC = c(t7.hashCode()) & i8;
            if (tArr2[iC] != null) {
                do {
                    iC = (iC + 1) & i8;
                } while (tArr2[iC] != null);
            }
            tArr2[iC] = tArr[length];
            i9 = i10;
        }
    }

    public boolean e(T t7) {
        T t8;
        T[] tArr = this.f137658e;
        int i7 = this.f137655b;
        int iC = c(t7.hashCode()) & i7;
        T t9 = tArr[iC];
        if (t9 == null) {
            return false;
        }
        if (t9.equals(t7)) {
            return f(iC, tArr, i7);
        }
        do {
            iC = (iC + 1) & i7;
            t8 = tArr[iC];
            if (t8 == null) {
                return false;
            }
        } while (!t8.equals(t7));
        return f(iC, tArr, i7);
    }

    boolean f(int i7, T[] tArr, int i8) {
        int i9;
        T t7;
        this.f137656c--;
        while (true) {
            int i10 = i7 + 1;
            while (true) {
                i9 = i10 & i8;
                t7 = tArr[i9];
                if (t7 == null) {
                    tArr[i7] = null;
                    return true;
                }
                int iC = c(t7.hashCode()) & i8;
                if (i7 <= i9) {
                    if (i7 >= iC || iC > i9) {
                        break;
                    }
                    i10 = i9 + 1;
                } else if (i7 < iC || iC <= i9) {
                    i10 = i9 + 1;
                }
            }
            tArr[i7] = t7;
            i7 = i9;
        }
    }

    public int g() {
        return this.f137656c;
    }

    public s(int i7) {
        this(i7, 0.75f);
    }

    public s(int i7, float f7) {
        this.f137654a = f7;
        int iB = t.b(i7);
        this.f137655b = iB - 1;
        this.f137657d = (int) (f7 * iB);
        this.f137658e = (T[]) new Object[iB];
    }
}
