package org.spongycastle.pqc.math.ntru.euclid;

/* JADX INFO: loaded from: classes6.dex */
public class IntEuclidean {
    public int gcd;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f154709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f154710y;

    private IntEuclidean() {
    }

    public static IntEuclidean calculate(int i7, int i8) {
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        int i12 = 1;
        int i13 = i7;
        int i14 = i8;
        while (i14 != 0) {
            int i15 = i13 / i14;
            int i16 = i13 % i14;
            int i17 = i12 - (i15 * i10);
            i13 = i14;
            i14 = i16;
            int i18 = i11;
            i11 = i9 - (i15 * i11);
            i9 = i18;
            i12 = i10;
            i10 = i17;
        }
        IntEuclidean intEuclidean = new IntEuclidean();
        intEuclidean.f154709x = i12;
        intEuclidean.f154710y = i9;
        intEuclidean.gcd = i13;
        return intEuclidean;
    }
}
