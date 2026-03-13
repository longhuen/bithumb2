package org.spongycastle.math.raw;

import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Mod {
    public static void add(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (Nat.add(length, iArr2, iArr3, iArr4) != 0) {
            Nat.subFrom(length, iArr, iArr4);
        }
    }

    private static int getTrailingZeroes(int i7) {
        int i8 = 0;
        while ((i7 & 1) == 0) {
            i7 >>>= 1;
            i8++;
        }
        return i8;
    }

    public static int inverse32(int i7) {
        int i8 = (2 - (i7 * i7)) * i7;
        int i9 = i8 * (2 - (i7 * i8));
        int i10 = i9 * (2 - (i7 * i9));
        return i10 * (2 - (i7 * i10));
    }

    private static void inversionResult(int[] iArr, int i7, int[] iArr2, int[] iArr3) {
        if (i7 < 0) {
            Nat.add(iArr.length, iArr2, iArr, iArr3);
        } else {
            System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    private static int inversionStep(int[] iArr, int[] iArr2, int i7, int[] iArr3, int i8) {
        int i9;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            i9 = iArr2[0];
            if (i9 != 0) {
                break;
            }
            Nat.shiftDownWord(i7, iArr2, 0);
            i10 += 32;
        }
        int trailingZeroes = getTrailingZeroes(i9);
        if (trailingZeroes > 0) {
            Nat.shiftDownBits(i7, iArr2, trailingZeroes, 0);
            i10 += trailingZeroes;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if ((iArr3[0] & 1) != 0) {
                i8 += i8 < 0 ? Nat.addTo(length, iArr, iArr3) : Nat.subFrom(length, iArr, iArr3);
            }
            Nat.shiftDownBit(length, iArr3, i8);
        }
        return i8;
    }

    public static void invert(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (Nat.isZero(length, iArr2)) {
            throw new IllegalArgumentException("'x' cannot be 0");
        }
        int iInversionStep = 0;
        if (Nat.isOne(length, iArr2)) {
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            return;
        }
        int[] iArrCopy = Nat.copy(length, iArr2);
        int[] iArrCreate = Nat.create(length);
        iArrCreate[0] = 1;
        int iInversionStep2 = (1 & iArrCopy[0]) == 0 ? inversionStep(iArr, iArrCopy, length, iArrCreate, 0) : 0;
        if (Nat.isOne(length, iArrCopy)) {
            inversionResult(iArr, iInversionStep2, iArrCreate, iArr3);
            return;
        }
        int[] iArrCopy2 = Nat.copy(length, iArr);
        int[] iArrCreate2 = Nat.create(length);
        int i7 = length;
        while (true) {
            int i8 = i7 - 1;
            if (iArrCopy[i8] == 0 && iArrCopy2[i8] == 0) {
                i7--;
            } else if (Nat.gte(i7, iArrCopy, iArrCopy2)) {
                Nat.subFrom(i7, iArrCopy2, iArrCopy);
                iInversionStep2 = inversionStep(iArr, iArrCopy, i7, iArrCreate, iInversionStep2 + (Nat.subFrom(length, iArrCreate2, iArrCreate) - iInversionStep));
                if (Nat.isOne(i7, iArrCopy)) {
                    inversionResult(iArr, iInversionStep2, iArrCreate, iArr3);
                    return;
                }
            } else {
                Nat.subFrom(i7, iArrCopy, iArrCopy2);
                iInversionStep = inversionStep(iArr, iArrCopy2, i7, iArrCreate2, iInversionStep + (Nat.subFrom(length, iArrCreate, iArrCreate2) - iInversionStep2));
                if (Nat.isOne(i7, iArrCopy2)) {
                    inversionResult(iArr, iInversionStep, iArrCreate2, iArr3);
                    return;
                }
            }
        }
    }

    public static int[] random(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] iArrCreate = Nat.create(length);
        int i7 = length - 1;
        int i8 = iArr[i7];
        int i9 = i8 | (i8 >>> 1);
        int i10 = i9 | (i9 >>> 2);
        int i11 = i10 | (i10 >>> 4);
        int i12 = i11 | (i11 >>> 8);
        int i13 = i12 | (i12 >>> 16);
        do {
            for (int i14 = 0; i14 != length; i14++) {
                iArrCreate[i14] = random.nextInt();
            }
            iArrCreate[i7] = iArrCreate[i7] & i13;
        } while (Nat.gte(length, iArrCreate, iArr));
        return iArrCreate;
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (Nat.sub(length, iArr2, iArr3, iArr4) != 0) {
            Nat.addTo(length, iArr, iArr4);
        }
    }
}
