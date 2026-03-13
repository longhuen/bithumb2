package org.spongycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class Permutation {
    private int[] perm;

    public Permutation(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("invalid length");
        }
        this.perm = new int[i7];
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            this.perm[i8] = i8;
        }
    }

    private boolean isPermutation(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i7 : iArr) {
            if (i7 < 0 || i7 >= length || zArr[i7]) {
                return false;
            }
            zArr[i7] = true;
        }
        return true;
    }

    public Permutation computeInverse() {
        Permutation permutation = new Permutation(this.perm.length);
        for (int length = this.perm.length - 1; length >= 0; length--) {
            permutation.perm[this.perm[length]] = length;
        }
        return permutation;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Permutation) {
            return IntUtils.equals(this.perm, ((Permutation) obj).perm);
        }
        return false;
    }

    public byte[] getEncoded() {
        int length = this.perm.length;
        int iCeilLog256 = IntegerFunctions.ceilLog256(length - 1);
        byte[] bArr = new byte[(length * iCeilLog256) + 4];
        LittleEndianConversions.I2OSP(length, bArr, 0);
        for (int i7 = 0; i7 < length; i7++) {
            LittleEndianConversions.I2OSP(this.perm[i7], bArr, (i7 * iCeilLog256) + 4, iCeilLog256);
        }
        return bArr;
    }

    public int[] getVector() {
        return IntUtils.clone(this.perm);
    }

    public int hashCode() {
        return this.perm.hashCode();
    }

    public Permutation rightMultiply(Permutation permutation) {
        int length = permutation.perm.length;
        int[] iArr = this.perm;
        if (length != iArr.length) {
            throw new IllegalArgumentException("length mismatch");
        }
        Permutation permutation2 = new Permutation(iArr.length);
        for (int length2 = this.perm.length - 1; length2 >= 0; length2--) {
            permutation2.perm[length2] = this.perm[permutation.perm[length2]];
        }
        return permutation2;
    }

    public String toString() {
        String str = "[" + this.perm[0];
        for (int i7 = 1; i7 < this.perm.length; i7++) {
            str = str + ", " + this.perm[i7];
        }
        return str + "]";
    }

    public Permutation(int[] iArr) {
        if (isPermutation(iArr)) {
            this.perm = IntUtils.clone(iArr);
            return;
        }
        throw new IllegalArgumentException("array is not a permutation vector");
    }

    public Permutation(byte[] bArr) {
        if (bArr.length > 4) {
            int iOS2IP = LittleEndianConversions.OS2IP(bArr, 0);
            int iCeilLog256 = IntegerFunctions.ceilLog256(iOS2IP - 1);
            if (bArr.length == (iOS2IP * iCeilLog256) + 4) {
                this.perm = new int[iOS2IP];
                for (int i7 = 0; i7 < iOS2IP; i7++) {
                    this.perm[i7] = LittleEndianConversions.OS2IP(bArr, (i7 * iCeilLog256) + 4, iCeilLog256);
                }
                if (!isPermutation(this.perm)) {
                    throw new IllegalArgumentException("invalid encoding");
                }
                return;
            }
            throw new IllegalArgumentException("invalid encoding");
        }
        throw new IllegalArgumentException("invalid encoding");
    }

    public Permutation(int i7, SecureRandom secureRandom) {
        if (i7 > 0) {
            this.perm = new int[i7];
            int[] iArr = new int[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                iArr[i8] = i8;
            }
            int i9 = i7;
            for (int i10 = 0; i10 < i7; i10++) {
                int iNextInt = RandUtils.nextInt(secureRandom, i9);
                i9--;
                this.perm[i10] = iArr[iNextInt];
                iArr[iNextInt] = iArr[i9];
            }
            return;
        }
        throw new IllegalArgumentException("invalid length");
    }
}
