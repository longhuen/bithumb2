package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat512;

/* JADX INFO: loaded from: classes6.dex */
public class SecP521R1Field {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154543P = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};
    private static final int P16 = 511;

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int iAdd = Nat.add(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iAdd > 511 || (iAdd == 511 && Nat.eq(16, iArr3, f154543P))) {
            iAdd = (iAdd + Nat.inc(16, iArr3)) & 511;
        }
        iArr3[16] = iAdd;
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        int iInc = Nat.inc(16, iArr, iArr2) + iArr[16];
        if (iInc > 511 || (iInc == 511 && Nat.eq(16, iArr2, f154543P))) {
            iInc = (iInc + Nat.inc(16, iArr2)) & 511;
        }
        iArr2[16] = iInc;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat.fromBigInteger(521, bigInteger);
        if (Nat.eq(17, iArrFromBigInteger, f154543P)) {
            Nat.zero(17, iArrFromBigInteger);
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        int i7 = iArr[16];
        iArr2[16] = (Nat.shiftDownBit(16, iArr, i7, iArr2) >>> 23) | (i7 >>> 1);
    }

    protected static void implMultiply(int[] iArr, int[] iArr2, int[] iArr3) {
        Nat512.mul(iArr, iArr2, iArr3);
        int i7 = iArr[16];
        int i8 = iArr2[16];
        iArr3[32] = Nat.mul31BothAdd(16, i7, iArr2, i8, iArr, iArr3, 16) + (i7 * i8);
    }

    protected static void implSquare(int[] iArr, int[] iArr2) {
        Nat512.square(iArr, iArr2);
        int i7 = iArr[16];
        iArr2[32] = Nat.mulWordAddTo(16, i7 << 1, iArr, 0, iArr2, 16) + (i7 * i7);
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = Nat.create(33);
        implMultiply(iArr, iArr2, iArrCreate);
        reduce(iArrCreate, iArr3);
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat.isZero(17, iArr)) {
            Nat.zero(17, iArr2);
        } else {
            Nat.sub(17, f154543P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i7 = iArr[32];
        int iShiftDownBits = (Nat.shiftDownBits(16, iArr, 16, 9, i7, iArr2, 0) >>> 23) + (i7 >>> 9) + Nat.addTo(16, iArr, iArr2);
        if (iShiftDownBits > 511 || (iShiftDownBits == 511 && Nat.eq(16, iArr2, f154543P))) {
            iShiftDownBits = (iShiftDownBits + Nat.inc(16, iArr2)) & 511;
        }
        iArr2[16] = iShiftDownBits;
    }

    public static void reduce23(int[] iArr) {
        int i7 = iArr[16];
        int iAddWordTo = Nat.addWordTo(16, i7 >>> 9, iArr) + (i7 & 511);
        if (iAddWordTo > 511 || (iAddWordTo == 511 && Nat.eq(16, iArr, f154543P))) {
            iAddWordTo = (iAddWordTo + Nat.inc(16, iArr)) & 511;
        }
        iArr[16] = iAddWordTo;
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreate = Nat.create(33);
        implSquare(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
    }

    public static void squareN(int[] iArr, int i7, int[] iArr2) {
        int[] iArrCreate = Nat.create(33);
        implSquare(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            implSquare(iArr2, iArrCreate);
            reduce(iArrCreate, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        int iSub = (Nat.sub(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iSub < 0) {
            iSub = (iSub + Nat.dec(16, iArr3)) & 511;
        }
        iArr3[16] = iSub;
    }

    public static void twice(int[] iArr, int[] iArr2) {
        int i7 = iArr[16];
        iArr2[16] = (Nat.shiftUpBit(16, iArr, i7 << 23, iArr2) | (i7 << 1)) & 511;
    }
}
