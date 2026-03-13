package org.spongycastle.crypto.generators;

import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.params.GOST3410Parameters;
import org.spongycastle.crypto.params.GOST3410ValidationParameters;

/* JADX INFO: loaded from: classes6.dex */
public class GOST3410ParametersGenerator {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private SecureRandom init_random;
    private int size;
    private int typeproc;

    private int procedure_A(int i7, int i8, BigInteger[] bigIntegerArr, int i9) {
        BigInteger[] bigIntegerArr2;
        BigInteger bigInteger;
        BigInteger bigInteger2;
        int i10;
        int i11;
        int iNextInt = i7;
        while (true) {
            if (iNextInt >= 0 && iNextInt <= 65536) {
                break;
            }
            iNextInt = this.init_random.nextInt() / 32768;
        }
        int iNextInt2 = i8;
        while (true) {
            if (iNextInt2 >= 0 && iNextInt2 <= 65536 && iNextInt2 / 2 != 0) {
                break;
            }
            iNextInt2 = (this.init_random.nextInt() / 32768) + 1;
        }
        BigInteger bigInteger3 = new BigInteger(Integer.toString(iNextInt2));
        BigInteger bigInteger4 = new BigInteger("19381");
        BigInteger bigInteger5 = new BigInteger(Integer.toString(iNextInt));
        int i12 = 0;
        BigInteger[] bigIntegerArr3 = {bigInteger5};
        int[] iArr = {i9};
        int i13 = 0;
        int i14 = 0;
        while (iArr[i13] >= 17) {
            int length = iArr.length + 1;
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            iArr = new int[length];
            System.arraycopy(iArr2, 0, iArr, 0, length);
            i14 = i13 + 1;
            iArr[i14] = iArr[i13] / 2;
            i13 = i14;
        }
        BigInteger[] bigIntegerArr4 = new BigInteger[i14 + 1];
        int i15 = 16;
        bigIntegerArr4[i14] = new BigInteger("8003", 16);
        int i16 = i14 - 1;
        int i17 = 0;
        while (i17 < i14) {
            int i18 = iArr[i16] / i15;
            while (true) {
                int length2 = bigIntegerArr3.length;
                BigInteger[] bigIntegerArr5 = new BigInteger[length2];
                System.arraycopy(bigIntegerArr3, i12, bigIntegerArr5, i12, bigIntegerArr3.length);
                bigIntegerArr2 = new BigInteger[i18 + 1];
                System.arraycopy(bigIntegerArr5, i12, bigIntegerArr2, i12, length2);
                int i19 = 0;
                while (i19 < i18) {
                    int i20 = i19 + 1;
                    bigIntegerArr2[i20] = bigIntegerArr2[i19].multiply(bigInteger4).add(bigInteger3).mod(TWO.pow(i15));
                    i19 = i20;
                }
                BigInteger bigInteger6 = new BigInteger("0");
                for (int i21 = 0; i21 < i18; i21++) {
                    bigInteger6 = bigInteger6.add(bigIntegerArr2[i21].multiply(TWO.pow(i21 * 16)));
                }
                bigIntegerArr2[i12] = bigIntegerArr2[i18];
                BigInteger bigInteger7 = TWO;
                int i22 = i16 + 1;
                BigInteger bigIntegerAdd = bigInteger7.pow(iArr[i16] - 1).divide(bigIntegerArr4[i22]).add(bigInteger7.pow(iArr[i16] - 1).multiply(bigInteger6).divide(bigIntegerArr4[i22].multiply(bigInteger7.pow(i18 * 16))));
                BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger7);
                BigInteger bigInteger8 = ONE;
                if (bigIntegerMod.compareTo(bigInteger8) == 0) {
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger8);
                }
                int i23 = 0;
                while (true) {
                    bigInteger = bigInteger3;
                    bigInteger2 = bigInteger4;
                    long j7 = i23;
                    i10 = i14;
                    BigInteger bigIntegerMultiply = bigIntegerArr4[i22].multiply(bigIntegerAdd.add(BigInteger.valueOf(j7)));
                    BigInteger bigInteger9 = ONE;
                    BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger9);
                    bigIntegerArr4[i16] = bigIntegerAdd2;
                    BigInteger bigInteger10 = TWO;
                    i11 = i18;
                    if (bigIntegerAdd2.compareTo(bigInteger10.pow(iArr[i16])) == 1) {
                        break;
                    }
                    if (bigInteger10.modPow(bigIntegerArr4[i22].multiply(bigIntegerAdd.add(BigInteger.valueOf(j7))), bigIntegerArr4[i16]).compareTo(bigInteger9) == 0 && bigInteger10.modPow(bigIntegerAdd.add(BigInteger.valueOf(j7)), bigIntegerArr4[i16]).compareTo(bigInteger9) != 0) {
                        break;
                    }
                    i23 += 2;
                    i14 = i10;
                    bigInteger4 = bigInteger2;
                    bigInteger3 = bigInteger;
                    i18 = i11;
                }
                i14 = i10;
                bigInteger4 = bigInteger2;
                bigIntegerArr3 = bigIntegerArr2;
                bigInteger3 = bigInteger;
                i18 = i11;
                i12 = 0;
                i15 = 16;
            }
            i16--;
            if (i16 < 0) {
                bigIntegerArr[0] = bigIntegerArr4[0];
                bigIntegerArr[1] = bigIntegerArr4[1];
                return bigIntegerArr2[0].intValue();
            }
            i17++;
            i14 = i10;
            bigInteger4 = bigInteger2;
            bigIntegerArr3 = bigIntegerArr2;
            bigInteger3 = bigInteger;
            i12 = 0;
            i15 = 16;
        }
        return bigIntegerArr3[0].intValue();
    }

    private long procedure_Aa(long j7, long j8, BigInteger[] bigIntegerArr, int i7) {
        BigInteger[] bigIntegerArr2;
        BigInteger bigInteger;
        BigInteger bigInteger2;
        int i8;
        long jNextInt = j7;
        while (true) {
            if (jNextInt >= 0 && jNextInt <= 4294967296L) {
                break;
            }
            jNextInt = this.init_random.nextInt() * 2;
        }
        long jNextInt2 = j8;
        while (true) {
            if (jNextInt2 >= 0 && jNextInt2 <= 4294967296L && jNextInt2 / 2 != 0) {
                break;
            }
            jNextInt2 = (this.init_random.nextInt() * 2) + 1;
        }
        BigInteger bigInteger3 = new BigInteger(Long.toString(jNextInt2));
        BigInteger bigInteger4 = new BigInteger("97781173");
        BigInteger bigInteger5 = new BigInteger(Long.toString(jNextInt));
        int i9 = 0;
        BigInteger[] bigIntegerArr3 = {bigInteger5};
        int[] iArr = {i7};
        int i10 = 0;
        int i11 = 0;
        while (iArr[i10] >= 33) {
            int length = iArr.length + 1;
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            iArr = new int[length];
            System.arraycopy(iArr2, 0, iArr, 0, length);
            i11 = i10 + 1;
            iArr[i11] = iArr[i10] / 2;
            i10 = i11;
        }
        BigInteger[] bigIntegerArr4 = new BigInteger[i11 + 1];
        bigIntegerArr4[i11] = new BigInteger("8000000B", 16);
        int i12 = i11 - 1;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = 32;
            int i15 = iArr[i12] / 32;
            while (true) {
                int length2 = bigIntegerArr3.length;
                BigInteger[] bigIntegerArr5 = new BigInteger[length2];
                System.arraycopy(bigIntegerArr3, i9, bigIntegerArr5, i9, bigIntegerArr3.length);
                bigIntegerArr2 = new BigInteger[i15 + 1];
                System.arraycopy(bigIntegerArr5, i9, bigIntegerArr2, i9, length2);
                int i16 = 0;
                while (i16 < i15) {
                    int i17 = i16 + 1;
                    bigIntegerArr2[i17] = bigIntegerArr2[i16].multiply(bigInteger4).add(bigInteger3).mod(TWO.pow(i14));
                    i16 = i17;
                }
                BigInteger bigInteger6 = new BigInteger("0");
                for (int i18 = 0; i18 < i15; i18++) {
                    bigInteger6 = bigInteger6.add(bigIntegerArr2[i18].multiply(TWO.pow(i18 * 32)));
                }
                bigIntegerArr2[i9] = bigIntegerArr2[i15];
                BigInteger bigInteger7 = TWO;
                int i19 = i12 + 1;
                BigInteger bigIntegerAdd = bigInteger7.pow(iArr[i12] - 1).divide(bigIntegerArr4[i19]).add(bigInteger7.pow(iArr[i12] - 1).multiply(bigInteger6).divide(bigIntegerArr4[i19].multiply(bigInteger7.pow(i15 * 32))));
                BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger7);
                BigInteger bigInteger8 = ONE;
                if (bigIntegerMod.compareTo(bigInteger8) == 0) {
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger8);
                }
                int i20 = 0;
                while (true) {
                    long j9 = i20;
                    bigInteger = bigInteger3;
                    BigInteger bigIntegerMultiply = bigIntegerArr4[i19].multiply(bigIntegerAdd.add(BigInteger.valueOf(j9)));
                    BigInteger bigInteger9 = ONE;
                    BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger9);
                    bigIntegerArr4[i12] = bigIntegerAdd2;
                    bigInteger2 = bigInteger4;
                    BigInteger bigInteger10 = TWO;
                    i8 = i11;
                    if (bigIntegerAdd2.compareTo(bigInteger10.pow(iArr[i12])) == 1) {
                        break;
                    }
                    if (bigInteger10.modPow(bigIntegerArr4[i19].multiply(bigIntegerAdd.add(BigInteger.valueOf(j9))), bigIntegerArr4[i12]).compareTo(bigInteger9) == 0 && bigInteger10.modPow(bigIntegerAdd.add(BigInteger.valueOf(j9)), bigIntegerArr4[i12]).compareTo(bigInteger9) != 0) {
                        break;
                    }
                    i20 += 2;
                    bigInteger3 = bigInteger;
                    i11 = i8;
                    bigInteger4 = bigInteger2;
                }
                bigInteger3 = bigInteger;
                i11 = i8;
                bigIntegerArr3 = bigIntegerArr2;
                bigInteger4 = bigInteger2;
                i9 = 0;
                i14 = 32;
            }
            i12--;
            if (i12 < 0) {
                bigIntegerArr[0] = bigIntegerArr4[0];
                bigIntegerArr[1] = bigIntegerArr4[1];
                return bigIntegerArr2[0].longValue();
            }
            i13++;
            bigInteger3 = bigInteger;
            i11 = i8;
            bigIntegerArr3 = bigIntegerArr2;
            bigInteger4 = bigInteger2;
            i9 = 0;
        }
        return bigIntegerArr3[0].longValue();
    }

    private void procedure_B(int i7, int i8, BigInteger[] bigIntegerArr) {
        int iNextInt = i7;
        while (true) {
            if (iNextInt >= 0 && iNextInt <= 65536) {
                break;
            } else {
                iNextInt = this.init_random.nextInt() / 32768;
            }
        }
        int iNextInt2 = i8;
        while (true) {
            if (iNextInt2 >= 0 && iNextInt2 <= 65536 && iNextInt2 / 2 != 0) {
                break;
            } else {
                iNextInt2 = (this.init_random.nextInt() / 32768) + 1;
            }
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        BigInteger bigInteger = new BigInteger(Integer.toString(iNextInt2));
        BigInteger bigInteger2 = new BigInteger("19381");
        int iProcedure_A = procedure_A(iNextInt, iNextInt2, bigIntegerArr2, 256);
        char c7 = 0;
        BigInteger bigInteger3 = bigIntegerArr2[0];
        int iProcedure_A2 = procedure_A(iProcedure_A, iNextInt2, bigIntegerArr2, 512);
        BigInteger bigInteger4 = bigIntegerArr2[0];
        BigInteger[] bigIntegerArr3 = new BigInteger[65];
        bigIntegerArr3[0] = new BigInteger(Integer.toString(iProcedure_A2));
        while (true) {
            int i9 = 0;
            while (i9 < 64) {
                int i10 = i9 + 1;
                bigIntegerArr3[i10] = bigIntegerArr3[i9].multiply(bigInteger2).add(bigInteger).mod(TWO.pow(16));
                i9 = i10;
            }
            BigInteger bigInteger5 = new BigInteger("0");
            for (int i11 = 0; i11 < 64; i11++) {
                bigInteger5 = bigInteger5.add(bigIntegerArr3[i11].multiply(TWO.pow(i11 * 16)));
            }
            bigIntegerArr3[c7] = bigIntegerArr3[64];
            BigInteger bigInteger6 = TWO;
            int i12 = 1024;
            BigInteger bigIntegerAdd = bigInteger6.pow(SPassError.SAMSUNGACCOUNT_FAIL).divide(bigInteger3.multiply(bigInteger4)).add(bigInteger6.pow(SPassError.SAMSUNGACCOUNT_FAIL).multiply(bigInteger5).divide(bigInteger3.multiply(bigInteger4).multiply(bigInteger6.pow(1024))));
            BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger6);
            BigInteger bigInteger7 = ONE;
            if (bigIntegerMod.compareTo(bigInteger7) == 0) {
                bigIntegerAdd = bigIntegerAdd.add(bigInteger7);
            }
            BigInteger bigInteger8 = bigIntegerAdd;
            int i13 = 0;
            while (true) {
                long j7 = i13;
                BigInteger bigIntegerMultiply = bigInteger3.multiply(bigInteger4).multiply(bigInteger8.add(BigInteger.valueOf(j7)));
                BigInteger bigInteger9 = ONE;
                BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger9);
                BigInteger bigInteger10 = TWO;
                if (bigIntegerAdd2.compareTo(bigInteger10.pow(i12)) == 1) {
                    break;
                }
                if (bigInteger10.modPow(bigInteger3.multiply(bigInteger4).multiply(bigInteger8.add(BigInteger.valueOf(j7))), bigIntegerAdd2).compareTo(bigInteger9) == 0 && bigInteger10.modPow(bigInteger3.multiply(bigInteger8.add(BigInteger.valueOf(j7))), bigIntegerAdd2).compareTo(bigInteger9) != 0) {
                    bigIntegerArr[0] = bigIntegerAdd2;
                    bigIntegerArr[1] = bigInteger3;
                    return;
                } else {
                    i13 += 2;
                    i12 = 1024;
                }
            }
            c7 = 0;
        }
    }

    private void procedure_Bb(long j7, long j8, BigInteger[] bigIntegerArr) {
        long jNextInt = j7;
        while (true) {
            if (jNextInt >= 0 && jNextInt <= 4294967296L) {
                break;
            } else {
                jNextInt = this.init_random.nextInt() * 2;
            }
        }
        long jNextInt2 = j8;
        while (true) {
            if (jNextInt2 >= 0 && jNextInt2 <= 4294967296L && jNextInt2 / 2 != 0) {
                break;
            } else {
                jNextInt2 = (this.init_random.nextInt() * 2) + 1;
            }
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        BigInteger bigInteger = new BigInteger(Long.toString(jNextInt2));
        BigInteger bigInteger2 = new BigInteger("97781173");
        long j9 = jNextInt2;
        long jProcedure_Aa = procedure_Aa(jNextInt, j9, bigIntegerArr2, 256);
        char c7 = 0;
        BigInteger bigInteger3 = bigIntegerArr2[0];
        long jProcedure_Aa2 = procedure_Aa(jProcedure_Aa, j9, bigIntegerArr2, 512);
        BigInteger bigInteger4 = bigIntegerArr2[0];
        BigInteger[] bigIntegerArr3 = new BigInteger[33];
        bigIntegerArr3[0] = new BigInteger(Long.toString(jProcedure_Aa2));
        while (true) {
            int i7 = 0;
            while (i7 < 32) {
                int i8 = i7 + 1;
                bigIntegerArr3[i8] = bigIntegerArr3[i7].multiply(bigInteger2).add(bigInteger).mod(TWO.pow(32));
                i7 = i8;
            }
            BigInteger bigInteger5 = new BigInteger("0");
            for (int i9 = 0; i9 < 32; i9++) {
                bigInteger5 = bigInteger5.add(bigIntegerArr3[i9].multiply(TWO.pow(i9 * 32)));
            }
            bigIntegerArr3[c7] = bigIntegerArr3[32];
            BigInteger bigInteger6 = TWO;
            int i10 = 1024;
            BigInteger bigIntegerAdd = bigInteger6.pow(SPassError.SAMSUNGACCOUNT_FAIL).divide(bigInteger3.multiply(bigInteger4)).add(bigInteger6.pow(SPassError.SAMSUNGACCOUNT_FAIL).multiply(bigInteger5).divide(bigInteger3.multiply(bigInteger4).multiply(bigInteger6.pow(1024))));
            BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger6);
            BigInteger bigInteger7 = ONE;
            if (bigIntegerMod.compareTo(bigInteger7) == 0) {
                bigIntegerAdd = bigIntegerAdd.add(bigInteger7);
            }
            int i11 = 0;
            while (true) {
                long j10 = i11;
                BigInteger bigIntegerMultiply = bigInteger3.multiply(bigInteger4).multiply(bigIntegerAdd.add(BigInteger.valueOf(j10)));
                BigInteger bigInteger8 = ONE;
                BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger8);
                BigInteger bigInteger9 = TWO;
                if (bigIntegerAdd2.compareTo(bigInteger9.pow(i10)) == 1) {
                    break;
                }
                if (bigInteger9.modPow(bigInteger3.multiply(bigInteger4).multiply(bigIntegerAdd.add(BigInteger.valueOf(j10))), bigIntegerAdd2).compareTo(bigInteger8) == 0 && bigInteger9.modPow(bigInteger3.multiply(bigIntegerAdd.add(BigInteger.valueOf(j10))), bigIntegerAdd2).compareTo(bigInteger8) != 0) {
                    bigIntegerArr[0] = bigIntegerAdd2;
                    bigIntegerArr[1] = bigInteger3;
                    return;
                } else {
                    i11 += 2;
                    i10 = 1024;
                }
            }
            c7 = 0;
        }
    }

    private BigInteger procedure_C(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerSubtract = bigInteger.subtract(ONE);
        BigInteger bigIntegerDivide = bigIntegerSubtract.divide(bigInteger2);
        int iBitLength = bigInteger.bitLength();
        while (true) {
            BigInteger bigInteger3 = new BigInteger(iBitLength, this.init_random);
            BigInteger bigInteger4 = ONE;
            if (bigInteger3.compareTo(bigInteger4) > 0 && bigInteger3.compareTo(bigIntegerSubtract) < 0) {
                BigInteger bigIntegerModPow = bigInteger3.modPow(bigIntegerDivide, bigInteger);
                if (bigIntegerModPow.compareTo(bigInteger4) != 0) {
                    return bigIntegerModPow;
                }
            }
        }
    }

    public GOST3410Parameters generateParameters() {
        BigInteger[] bigIntegerArr = new BigInteger[2];
        if (this.typeproc == 1) {
            int iNextInt = this.init_random.nextInt();
            int iNextInt2 = this.init_random.nextInt();
            int i7 = this.size;
            if (i7 == 512) {
                procedure_A(iNextInt, iNextInt2, bigIntegerArr, 512);
            } else {
                if (i7 != 1024) {
                    throw new IllegalArgumentException("Ooops! key size 512 or 1024 bit.");
                }
                procedure_B(iNextInt, iNextInt2, bigIntegerArr);
            }
            BigInteger bigInteger = bigIntegerArr[0];
            BigInteger bigInteger2 = bigIntegerArr[1];
            return new GOST3410Parameters(bigInteger, bigInteger2, procedure_C(bigInteger, bigInteger2), new GOST3410ValidationParameters(iNextInt, iNextInt2));
        }
        long jNextLong = this.init_random.nextLong();
        long jNextLong2 = this.init_random.nextLong();
        int i8 = this.size;
        if (i8 == 512) {
            procedure_Aa(jNextLong, jNextLong2, bigIntegerArr, 512);
        } else {
            if (i8 != 1024) {
                throw new IllegalStateException("Ooops! key size 512 or 1024 bit.");
            }
            procedure_Bb(jNextLong, jNextLong2, bigIntegerArr);
        }
        BigInteger bigInteger3 = bigIntegerArr[0];
        BigInteger bigInteger4 = bigIntegerArr[1];
        return new GOST3410Parameters(bigInteger3, bigInteger4, procedure_C(bigInteger3, bigInteger4), new GOST3410ValidationParameters(jNextLong, jNextLong2));
    }

    public void init(int i7, int i8, SecureRandom secureRandom) {
        this.size = i7;
        this.typeproc = i8;
        this.init_random = secureRandom;
    }
}
