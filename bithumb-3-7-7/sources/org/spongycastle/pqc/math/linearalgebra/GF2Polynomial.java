package org.spongycastle.pqc.math.linearalgebra;

import R4.a;
import androidx.core.app.C1607o;
import androidx.core.view.T;
import com.raon.lockmodule.core.PatternSvrResultCode;
import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.math.BigInteger;
import java.util.Random;
import kotlin.w0;
import kotlinx.coroutines.internal.C;
import org.spongycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: classes6.dex */
public class GF2Polynomial {
    private int blocks;
    private int len;
    private int[] value;
    private static Random rand = new Random();
    private static final boolean[] parity = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private static final short[] squaringTable = {0, 1, 4, 5, 16, 17, 20, 21, 64, 65, 68, 69, 80, 81, 84, 85, 256, 257, 260, 261, 272, 273, 276, 277, 320, 321, 324, 325, 336, 337, 340, 341, 1024, 1025, 1028, 1029, 1040, 1041, 1044, 1045, 1088, 1089, 1092, 1093, 1104, 1105, 1108, 1109, 1280, 1281, 1284, 1285, 1296, 1297, 1300, 1301, 1344, 1345, 1348, 1349, 1360, 1361, 1364, 1365, 4096, 4097, 4100, 4101, 4112, 4113, 4116, 4117, 4160, 4161, 4164, 4165, 4176, 4177, 4180, 4181, 4352, 4353, 4356, 4357, 4368, 4369, 4372, 4373, 4416, 4417, 4420, 4421, 4432, 4433, 4436, 4437, 5120, 5121, 5124, 5125, 5136, 5137, 5140, 5141, 5184, 5185, 5188, 5189, 5200, 5201, 5204, 5205, 5376, 5377, 5380, 5381, 5392, 5393, 5396, 5397, 5440, 5441, 5444, 5445, 5456, 5457, 5460, 5461, 16384, 16385, 16388, 16389, 16400, 16401, 16404, 16405, 16448, 16449, 16452, 16453, 16464, 16465, 16468, 16469, 16640, 16641, 16644, 16645, 16656, 16657, 16660, 16661, 16704, 16705, 16708, 16709, 16720, 16721, 16724, 16725, 17408, 17409, 17412, 17413, 17424, 17425, 17428, 17429, 17472, 17473, 17476, 17477, 17488, 17489, 17492, 17493, 17664, 17665, 17668, 17669, 17680, 17681, 17684, 17685, 17728, 17729, 17732, 17733, 17744, 17745, 17748, 17749, 20480, 20481, 20484, 20485, 20496, 20497, 20500, 20501, 20544, 20545, 20548, 20549, 20560, 20561, 20564, 20565, 20736, 20737, 20740, 20741, 20752, 20753, 20756, 20757, 20800, 20801, 20804, 20805, 20816, 20817, 20820, 20821, 21504, 21505, 21508, 21509, 21520, 21521, 21524, 21525, 21568, 21569, 21572, 21573, 21584, 21585, 21588, 21589, 21760, 21761, 21764, 21765, 21776, 21777, 21780, 21781, 21824, 21825, 21828, 21829, 21840, 21841, 21844, 21845};
    private static final int[] bitMask = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, 1048576, 2097152, 4194304, 8388608, 16777216, 33554432, 67108864, 134217728, a.f7193d, PKIFailureInfo.duplicateCertReq, 1073741824, Integer.MIN_VALUE, 0};
    private static final int[] reverseRightMask = {0, 1, 3, 7, 15, 31, 63, 127, 255, C1607o.f17911u, SPassError.SAMSUNGACCOUNT_FAIL, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, C.f146426j, Integer.MAX_VALUE, -1};

    public GF2Polynomial(int i7) {
        i7 = i7 < 1 ? 1 : i7;
        int i8 = ((i7 - 1) >> 5) + 1;
        this.blocks = i8;
        this.value = new int[i8];
        this.len = i7;
    }

    private void doShiftBlocksLeft(int i7) {
        int i8 = this.blocks;
        int[] iArr = this.value;
        if (i8 > iArr.length) {
            int[] iArr2 = new int[i8];
            System.arraycopy(iArr, 0, iArr2, i7, i8 - i7);
            this.value = iArr2;
            return;
        }
        for (int i9 = i8 - 1; i9 >= i7; i9--) {
            int[] iArr3 = this.value;
            iArr3[i9] = iArr3[i9 - i7];
        }
        for (int i10 = 0; i10 < i7; i10++) {
            this.value[i10] = 0;
        }
    }

    private GF2Polynomial karaMult(GF2Polynomial gF2Polynomial) {
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this.len << 1);
        int i7 = this.len;
        if (i7 <= 32) {
            gF2Polynomial2.value = mult32(this.value[0], gF2Polynomial.value[0]);
            return gF2Polynomial2;
        }
        if (i7 <= 64) {
            gF2Polynomial2.value = mult64(this.value, gF2Polynomial.value);
            return gF2Polynomial2;
        }
        if (i7 <= 128) {
            gF2Polynomial2.value = mult128(this.value, gF2Polynomial.value);
            return gF2Polynomial2;
        }
        if (i7 <= 256) {
            gF2Polynomial2.value = mult256(this.value, gF2Polynomial.value);
            return gF2Polynomial2;
        }
        if (i7 <= 512) {
            gF2Polynomial2.value = mult512(this.value, gF2Polynomial.value);
            return gF2Polynomial2;
        }
        int i8 = bitMask[IntegerFunctions.floorLog(i7 - 1)];
        int i9 = ((i8 - 1) >> 5) + 1;
        GF2Polynomial gF2PolynomialLower = lower(i9);
        GF2Polynomial gF2PolynomialUpper = upper(i9);
        GF2Polynomial gF2PolynomialLower2 = gF2Polynomial.lower(i9);
        GF2Polynomial gF2PolynomialUpper2 = gF2Polynomial.upper(i9);
        GF2Polynomial gF2PolynomialKaraMult = gF2PolynomialUpper.karaMult(gF2PolynomialUpper2);
        GF2Polynomial gF2PolynomialKaraMult2 = gF2PolynomialLower.karaMult(gF2PolynomialLower2);
        gF2PolynomialLower.addToThis(gF2PolynomialUpper);
        gF2PolynomialLower2.addToThis(gF2PolynomialUpper2);
        GF2Polynomial gF2PolynomialKaraMult3 = gF2PolynomialLower.karaMult(gF2PolynomialLower2);
        gF2Polynomial2.shiftLeftAddThis(gF2PolynomialKaraMult, i8 << 1);
        gF2Polynomial2.shiftLeftAddThis(gF2PolynomialKaraMult, i8);
        gF2Polynomial2.shiftLeftAddThis(gF2PolynomialKaraMult3, i8);
        gF2Polynomial2.shiftLeftAddThis(gF2PolynomialKaraMult2, i8);
        gF2Polynomial2.addToThis(gF2PolynomialKaraMult2);
        return gF2Polynomial2;
    }

    private GF2Polynomial lower(int i7) {
        GF2Polynomial gF2Polynomial = new GF2Polynomial(i7 << 5);
        System.arraycopy(this.value, 0, gF2Polynomial.value, 0, Math.min(i7, this.blocks));
        return gF2Polynomial;
    }

    private static int[] mult128(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[2];
        System.arraycopy(iArr, 0, iArr4, 0, Math.min(2, iArr.length));
        int[] iArr5 = new int[2];
        if (iArr.length > 2) {
            System.arraycopy(iArr, 2, iArr5, 0, Math.min(2, iArr.length - 2));
        }
        int[] iArr6 = new int[2];
        System.arraycopy(iArr2, 0, iArr6, 0, Math.min(2, iArr2.length));
        int[] iArr7 = new int[2];
        if (iArr2.length > 2) {
            System.arraycopy(iArr2, 2, iArr7, 0, Math.min(2, iArr2.length - 2));
        }
        if (iArr5[1] == 0 && iArr7[1] == 0) {
            int i7 = iArr5[0];
            if (i7 != 0 || iArr7[0] != 0) {
                int[] iArrMult32 = mult32(i7, iArr7[0]);
                int i8 = iArr3[5];
                int i9 = iArrMult32[1];
                iArr3[5] = i8 ^ i9;
                int i10 = iArr3[4];
                int i11 = iArrMult32[0];
                iArr3[4] = i10 ^ i11;
                iArr3[3] = iArr3[3] ^ i9;
                iArr3[2] = i11 ^ iArr3[2];
            }
        } else {
            int[] iArrMult64 = mult64(iArr5, iArr7);
            int i12 = iArr3[7];
            int i13 = iArrMult64[3];
            iArr3[7] = i12 ^ i13;
            int i14 = iArr3[6];
            int i15 = iArrMult64[2];
            iArr3[6] = i14 ^ i15;
            int i16 = iArr3[5];
            int i17 = iArrMult64[1];
            iArr3[5] = i16 ^ (i13 ^ i17);
            int i18 = iArr3[4];
            int i19 = iArrMult64[0];
            iArr3[4] = i18 ^ (i19 ^ i15);
            iArr3[3] = iArr3[3] ^ i17;
            iArr3[2] = i19 ^ iArr3[2];
        }
        iArr5[0] = iArr5[0] ^ iArr4[0];
        iArr5[1] = iArr5[1] ^ iArr4[1];
        int i20 = iArr7[0] ^ iArr6[0];
        iArr7[0] = i20;
        int i21 = iArr7[1] ^ iArr6[1];
        iArr7[1] = i21;
        if (iArr5[1] == 0 && i21 == 0) {
            int[] iArrMult322 = mult32(iArr5[0], i20);
            iArr3[3] = iArr3[3] ^ iArrMult322[1];
            iArr3[2] = iArrMult322[0] ^ iArr3[2];
        } else {
            int[] iArrMult642 = mult64(iArr5, iArr7);
            iArr3[5] = iArr3[5] ^ iArrMult642[3];
            iArr3[4] = iArr3[4] ^ iArrMult642[2];
            iArr3[3] = iArr3[3] ^ iArrMult642[1];
            iArr3[2] = iArrMult642[0] ^ iArr3[2];
        }
        if (iArr4[1] == 0 && iArr6[1] == 0) {
            int[] iArrMult323 = mult32(iArr4[0], iArr6[0]);
            int i22 = iArr3[3];
            int i23 = iArrMult323[1];
            iArr3[3] = i22 ^ i23;
            int i24 = iArr3[2];
            int i25 = iArrMult323[0];
            iArr3[2] = i24 ^ i25;
            iArr3[1] = iArr3[1] ^ i23;
            iArr3[0] = i25 ^ iArr3[0];
        } else {
            int[] iArrMult643 = mult64(iArr4, iArr6);
            int i26 = iArr3[5];
            int i27 = iArrMult643[3];
            iArr3[5] = i26 ^ i27;
            int i28 = iArr3[4];
            int i29 = iArrMult643[2];
            iArr3[4] = i28 ^ i29;
            int i30 = iArr3[3];
            int i31 = iArrMult643[1];
            iArr3[3] = i30 ^ (i27 ^ i31);
            int i32 = iArr3[2];
            int i33 = iArrMult643[0];
            iArr3[2] = i32 ^ (i33 ^ i29);
            iArr3[1] = iArr3[1] ^ i31;
            iArr3[0] = i33 ^ iArr3[0];
        }
        return iArr3;
    }

    private static int[] mult256(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[4];
        System.arraycopy(iArr, 0, iArr4, 0, Math.min(4, iArr.length));
        int[] iArr5 = new int[4];
        if (iArr.length > 4) {
            System.arraycopy(iArr, 4, iArr5, 0, Math.min(4, iArr.length - 4));
        }
        int[] iArr6 = new int[4];
        System.arraycopy(iArr2, 0, iArr6, 0, Math.min(4, iArr2.length));
        int[] iArr7 = new int[4];
        if (iArr2.length > 4) {
            System.arraycopy(iArr2, 4, iArr7, 0, Math.min(4, iArr2.length - 4));
        }
        if (iArr5[3] != 0 || iArr5[2] != 0 || iArr7[3] != 0 || iArr7[2] != 0) {
            int[] iArrMult128 = mult128(iArr5, iArr7);
            int i7 = iArr3[15];
            int i8 = iArrMult128[7];
            iArr3[15] = i7 ^ i8;
            int i9 = iArr3[14];
            int i10 = iArrMult128[6];
            iArr3[14] = i9 ^ i10;
            int i11 = iArr3[13];
            int i12 = iArrMult128[5];
            iArr3[13] = i11 ^ i12;
            int i13 = iArr3[12];
            int i14 = iArrMult128[4];
            iArr3[12] = i13 ^ i14;
            int i15 = iArr3[11];
            int i16 = iArrMult128[3];
            iArr3[11] = i15 ^ (i16 ^ i8);
            int i17 = iArr3[10];
            int i18 = iArrMult128[2];
            iArr3[10] = i17 ^ (i18 ^ i10);
            int i19 = iArr3[9];
            int i20 = iArrMult128[1];
            iArr3[9] = i19 ^ (i20 ^ i12);
            int i21 = iArr3[8];
            int i22 = iArrMult128[0];
            iArr3[8] = i21 ^ (i22 ^ i14);
            iArr3[7] = iArr3[7] ^ i16;
            iArr3[6] = iArr3[6] ^ i18;
            iArr3[5] = iArr3[5] ^ i20;
            iArr3[4] = i22 ^ iArr3[4];
        } else if (iArr5[1] == 0 && iArr7[1] == 0) {
            int i23 = iArr5[0];
            if (i23 != 0 || iArr7[0] != 0) {
                int[] iArrMult32 = mult32(i23, iArr7[0]);
                int i24 = iArr3[9];
                int i25 = iArrMult32[1];
                iArr3[9] = i24 ^ i25;
                int i26 = iArr3[8];
                int i27 = iArrMult32[0];
                iArr3[8] = i26 ^ i27;
                iArr3[5] = iArr3[5] ^ i25;
                iArr3[4] = i27 ^ iArr3[4];
            }
        } else {
            int[] iArrMult64 = mult64(iArr5, iArr7);
            int i28 = iArr3[11];
            int i29 = iArrMult64[3];
            iArr3[11] = i28 ^ i29;
            int i30 = iArr3[10];
            int i31 = iArrMult64[2];
            iArr3[10] = i30 ^ i31;
            int i32 = iArr3[9];
            int i33 = iArrMult64[1];
            iArr3[9] = i32 ^ i33;
            int i34 = iArr3[8];
            int i35 = iArrMult64[0];
            iArr3[8] = i34 ^ i35;
            iArr3[7] = iArr3[7] ^ i29;
            iArr3[6] = iArr3[6] ^ i31;
            iArr3[5] = iArr3[5] ^ i33;
            iArr3[4] = i35 ^ iArr3[4];
        }
        iArr5[0] = iArr5[0] ^ iArr4[0];
        iArr5[1] = iArr5[1] ^ iArr4[1];
        iArr5[2] = iArr5[2] ^ iArr4[2];
        iArr5[3] = iArr5[3] ^ iArr4[3];
        iArr7[0] = iArr7[0] ^ iArr6[0];
        iArr7[1] = iArr7[1] ^ iArr6[1];
        iArr7[2] = iArr7[2] ^ iArr6[2];
        iArr7[3] = iArr7[3] ^ iArr6[3];
        int[] iArrMult1282 = mult128(iArr5, iArr7);
        iArr3[11] = iArr3[11] ^ iArrMult1282[7];
        iArr3[10] = iArr3[10] ^ iArrMult1282[6];
        iArr3[9] = iArr3[9] ^ iArrMult1282[5];
        iArr3[8] = iArr3[8] ^ iArrMult1282[4];
        iArr3[7] = iArr3[7] ^ iArrMult1282[3];
        iArr3[6] = iArr3[6] ^ iArrMult1282[2];
        iArr3[5] = iArr3[5] ^ iArrMult1282[1];
        iArr3[4] = iArrMult1282[0] ^ iArr3[4];
        int[] iArrMult1283 = mult128(iArr4, iArr6);
        int i36 = iArr3[11];
        int i37 = iArrMult1283[7];
        iArr3[11] = i36 ^ i37;
        int i38 = iArr3[10];
        int i39 = iArrMult1283[6];
        iArr3[10] = i38 ^ i39;
        int i40 = iArr3[9];
        int i41 = iArrMult1283[5];
        iArr3[9] = i40 ^ i41;
        int i42 = iArr3[8];
        int i43 = iArrMult1283[4];
        iArr3[8] = i42 ^ i43;
        int i44 = iArr3[7];
        int i45 = iArrMult1283[3];
        iArr3[7] = i44 ^ (i37 ^ i45);
        int i46 = iArr3[6];
        int i47 = iArrMult1283[2];
        iArr3[6] = i46 ^ (i39 ^ i47);
        int i48 = iArr3[5];
        int i49 = iArrMult1283[1];
        iArr3[5] = i48 ^ (i41 ^ i49);
        int i50 = iArr3[4];
        int i51 = iArrMult1283[0];
        iArr3[4] = i50 ^ (i51 ^ i43);
        iArr3[3] = iArr3[3] ^ i45;
        iArr3[2] = iArr3[2] ^ i47;
        iArr3[1] = iArr3[1] ^ i49;
        iArr3[0] = i51 ^ iArr3[0];
        return iArr3;
    }

    private static int[] mult32(int i7, int i8) {
        int[] iArr = new int[2];
        if (i7 != 0 && i8 != 0) {
            long j7 = ((long) i8) & 4294967295L;
            long j8 = 0;
            for (int i9 = 1; i9 <= 32; i9++) {
                if ((bitMask[i9 - 1] & i7) != 0) {
                    j8 ^= j7;
                }
                j7 <<= 1;
            }
            iArr[1] = (int) (j8 >>> 32);
            iArr[0] = (int) (j8 & 4294967295L);
        }
        return iArr;
    }

    private static int[] mult512(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[32];
        int[] iArr4 = new int[8];
        System.arraycopy(iArr, 0, iArr4, 0, Math.min(8, iArr.length));
        int[] iArr5 = new int[8];
        if (iArr.length > 8) {
            System.arraycopy(iArr, 8, iArr5, 0, Math.min(8, iArr.length - 8));
        }
        int[] iArr6 = new int[8];
        System.arraycopy(iArr2, 0, iArr6, 0, Math.min(8, iArr2.length));
        int[] iArr7 = new int[8];
        if (iArr2.length > 8) {
            System.arraycopy(iArr2, 8, iArr7, 0, Math.min(8, iArr2.length - 8));
        }
        int[] iArrMult256 = mult256(iArr5, iArr7);
        int i7 = iArr3[31];
        int i8 = iArrMult256[15];
        iArr3[31] = i7 ^ i8;
        int i9 = iArr3[30];
        int i10 = iArrMult256[14];
        iArr3[30] = i9 ^ i10;
        int i11 = iArr3[29];
        int i12 = iArrMult256[13];
        iArr3[29] = i11 ^ i12;
        int i13 = iArr3[28];
        int i14 = iArrMult256[12];
        iArr3[28] = i13 ^ i14;
        int i15 = iArr3[27];
        int i16 = iArrMult256[11];
        iArr3[27] = i15 ^ i16;
        int i17 = iArr3[26];
        int i18 = iArrMult256[10];
        iArr3[26] = i17 ^ i18;
        int i19 = iArr3[25];
        int i20 = iArrMult256[9];
        iArr3[25] = i19 ^ i20;
        int i21 = iArr3[24];
        int i22 = iArrMult256[8];
        iArr3[24] = i21 ^ i22;
        int i23 = iArr3[23];
        int i24 = iArrMult256[7];
        iArr3[23] = i23 ^ (i24 ^ i8);
        int i25 = iArr3[22];
        int i26 = iArrMult256[6];
        iArr3[22] = i25 ^ (i26 ^ i10);
        int i27 = iArr3[21];
        int i28 = iArrMult256[5];
        iArr3[21] = i27 ^ (i28 ^ i12);
        int i29 = iArr3[20];
        int i30 = iArrMult256[4];
        iArr3[20] = i29 ^ (i30 ^ i14);
        int i31 = iArr3[19];
        int i32 = iArrMult256[3];
        iArr3[19] = i31 ^ (i32 ^ i16);
        int i33 = iArr3[18];
        int i34 = iArrMult256[2];
        iArr3[18] = i33 ^ (i34 ^ i18);
        int i35 = iArr3[17];
        int i36 = iArrMult256[1];
        iArr3[17] = i35 ^ (i36 ^ i20);
        int i37 = iArr3[16];
        int i38 = iArrMult256[0];
        iArr3[16] = i37 ^ (i38 ^ i22);
        iArr3[15] = iArr3[15] ^ i24;
        iArr3[14] = iArr3[14] ^ i26;
        iArr3[13] = iArr3[13] ^ i28;
        iArr3[12] = iArr3[12] ^ i30;
        iArr3[11] = iArr3[11] ^ i32;
        iArr3[10] = iArr3[10] ^ i34;
        iArr3[9] = iArr3[9] ^ i36;
        iArr3[8] = iArr3[8] ^ i38;
        iArr5[0] = iArr5[0] ^ iArr4[0];
        iArr5[1] = iArr5[1] ^ iArr4[1];
        iArr5[2] = iArr5[2] ^ iArr4[2];
        iArr5[3] = iArr5[3] ^ iArr4[3];
        iArr5[4] = iArr5[4] ^ iArr4[4];
        iArr5[5] = iArr5[5] ^ iArr4[5];
        iArr5[6] = iArr5[6] ^ iArr4[6];
        iArr5[7] = iArr5[7] ^ iArr4[7];
        iArr7[0] = iArr7[0] ^ iArr6[0];
        iArr7[1] = iArr7[1] ^ iArr6[1];
        iArr7[2] = iArr7[2] ^ iArr6[2];
        iArr7[3] = iArr7[3] ^ iArr6[3];
        iArr7[4] = iArr7[4] ^ iArr6[4];
        iArr7[5] = iArr7[5] ^ iArr6[5];
        iArr7[6] = iArr7[6] ^ iArr6[6];
        iArr7[7] = iArr7[7] ^ iArr6[7];
        int[] iArrMult2562 = mult256(iArr5, iArr7);
        iArr3[23] = iArr3[23] ^ iArrMult2562[15];
        iArr3[22] = iArr3[22] ^ iArrMult2562[14];
        iArr3[21] = iArr3[21] ^ iArrMult2562[13];
        iArr3[20] = iArr3[20] ^ iArrMult2562[12];
        iArr3[19] = iArr3[19] ^ iArrMult2562[11];
        iArr3[18] = iArr3[18] ^ iArrMult2562[10];
        iArr3[17] = iArr3[17] ^ iArrMult2562[9];
        iArr3[16] = iArr3[16] ^ iArrMult2562[8];
        iArr3[15] = iArr3[15] ^ iArrMult2562[7];
        iArr3[14] = iArr3[14] ^ iArrMult2562[6];
        iArr3[13] = iArr3[13] ^ iArrMult2562[5];
        iArr3[12] = iArr3[12] ^ iArrMult2562[4];
        iArr3[11] = iArr3[11] ^ iArrMult2562[3];
        iArr3[10] = iArr3[10] ^ iArrMult2562[2];
        iArr3[9] = iArr3[9] ^ iArrMult2562[1];
        iArr3[8] = iArrMult2562[0] ^ iArr3[8];
        int[] iArrMult2563 = mult256(iArr4, iArr6);
        int i39 = iArr3[23];
        int i40 = iArrMult2563[15];
        iArr3[23] = i39 ^ i40;
        int i41 = iArr3[22];
        int i42 = iArrMult2563[14];
        iArr3[22] = i41 ^ i42;
        int i43 = iArr3[21];
        int i44 = iArrMult2563[13];
        iArr3[21] = i43 ^ i44;
        int i45 = iArr3[20];
        int i46 = iArrMult2563[12];
        iArr3[20] = i45 ^ i46;
        int i47 = iArr3[19];
        int i48 = iArrMult2563[11];
        iArr3[19] = i47 ^ i48;
        int i49 = iArr3[18];
        int i50 = iArrMult2563[10];
        iArr3[18] = i49 ^ i50;
        int i51 = iArr3[17];
        int i52 = iArrMult2563[9];
        iArr3[17] = i51 ^ i52;
        int i53 = iArr3[16];
        int i54 = iArrMult2563[8];
        iArr3[16] = i53 ^ i54;
        int i55 = iArr3[15];
        int i56 = iArrMult2563[7];
        iArr3[15] = i55 ^ (i40 ^ i56);
        int i57 = iArr3[14];
        int i58 = iArrMult2563[6];
        iArr3[14] = i57 ^ (i42 ^ i58);
        int i59 = iArr3[13];
        int i60 = iArrMult2563[5];
        iArr3[13] = i59 ^ (i44 ^ i60);
        int i61 = iArr3[12];
        int i62 = iArrMult2563[4];
        iArr3[12] = i61 ^ (i46 ^ i62);
        int i63 = iArr3[11];
        int i64 = iArrMult2563[3];
        iArr3[11] = i63 ^ (i48 ^ i64);
        int i65 = iArr3[10];
        int i66 = iArrMult2563[2];
        iArr3[10] = i65 ^ (i66 ^ i50);
        int i67 = iArr3[9];
        int i68 = iArrMult2563[1];
        iArr3[9] = i67 ^ (i68 ^ i52);
        int i69 = iArr3[8];
        int i70 = iArrMult2563[0];
        iArr3[8] = i69 ^ (i70 ^ i54);
        iArr3[7] = iArr3[7] ^ i56;
        iArr3[6] = iArr3[6] ^ i58;
        iArr3[5] = iArr3[5] ^ i60;
        iArr3[4] = iArr3[4] ^ i62;
        iArr3[3] = iArr3[3] ^ i64;
        iArr3[2] = iArr3[2] ^ i66;
        iArr3[1] = iArr3[1] ^ i68;
        iArr3[0] = i70 ^ iArr3[0];
        return iArr3;
    }

    private static int[] mult64(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[4];
        int i7 = iArr[0];
        int i8 = iArr.length > 1 ? iArr[1] : 0;
        int i9 = iArr2[0];
        int i10 = iArr2.length > 1 ? iArr2[1] : 0;
        if (i8 != 0 || i10 != 0) {
            int[] iArrMult32 = mult32(i8, i10);
            int i11 = iArr3[3];
            int i12 = iArrMult32[1];
            iArr3[3] = i11 ^ i12;
            int i13 = iArr3[2];
            int i14 = iArrMult32[0];
            iArr3[2] = i13 ^ (i14 ^ i12);
            iArr3[1] = i14 ^ iArr3[1];
        }
        int[] iArrMult322 = mult32(i8 ^ i7, i10 ^ i9);
        iArr3[2] = iArr3[2] ^ iArrMult322[1];
        iArr3[1] = iArrMult322[0] ^ iArr3[1];
        int[] iArrMult323 = mult32(i7, i9);
        int i15 = iArr3[2];
        int i16 = iArrMult323[1];
        iArr3[2] = i15 ^ i16;
        int i17 = iArr3[1];
        int i18 = iArrMult323[0];
        iArr3[1] = i17 ^ (i16 ^ i18);
        iArr3[0] = i18 ^ iArr3[0];
        return iArr3;
    }

    private GF2Polynomial upper(int i7) {
        int iMin = Math.min(i7, this.blocks - i7);
        GF2Polynomial gF2Polynomial = new GF2Polynomial(iMin << 5);
        if (this.blocks >= i7) {
            System.arraycopy(this.value, i7, gF2Polynomial.value, 0, iMin);
        }
        return gF2Polynomial;
    }

    private void zeroUnusedBits() {
        int i7 = this.len;
        if ((i7 & 31) != 0) {
            int[] iArr = this.value;
            int i8 = this.blocks - 1;
            iArr[i8] = reverseRightMask[i7 & 31] & iArr[i8];
        }
    }

    public GF2Polynomial add(GF2Polynomial gF2Polynomial) {
        return xor(gF2Polynomial);
    }

    public void addToThis(GF2Polynomial gF2Polynomial) {
        expandN(gF2Polynomial.len);
        xorThisBy(gF2Polynomial);
    }

    public void assignAll() {
        for (int i7 = 0; i7 < this.blocks; i7++) {
            this.value[i7] = -1;
        }
        zeroUnusedBits();
    }

    public void assignOne() {
        for (int i7 = 1; i7 < this.blocks; i7++) {
            this.value[i7] = 0;
        }
        this.value[0] = 1;
    }

    public void assignX() {
        for (int i7 = 1; i7 < this.blocks; i7++) {
            this.value[i7] = 0;
        }
        this.value[0] = 2;
    }

    public void assignZero() {
        for (int i7 = 0; i7 < this.blocks; i7++) {
            this.value[i7] = 0;
        }
    }

    public Object clone() {
        return new GF2Polynomial(this);
    }

    public GF2Polynomial[] divide(GF2Polynomial gF2Polynomial) throws RuntimeException {
        GF2Polynomial[] gF2PolynomialArr = new GF2Polynomial[2];
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this.len);
        GF2Polynomial gF2Polynomial3 = new GF2Polynomial(this);
        GF2Polynomial gF2Polynomial4 = new GF2Polynomial(gF2Polynomial);
        if (gF2Polynomial4.isZero()) {
            throw new RuntimeException();
        }
        gF2Polynomial3.reduceN();
        gF2Polynomial4.reduceN();
        int i7 = gF2Polynomial3.len;
        int i8 = gF2Polynomial4.len;
        if (i7 < i8) {
            gF2PolynomialArr[0] = new GF2Polynomial(0);
            gF2PolynomialArr[1] = gF2Polynomial3;
            return gF2PolynomialArr;
        }
        int i9 = i7 - i8;
        gF2Polynomial2.expandN(i9 + 1);
        while (i9 >= 0) {
            gF2Polynomial3.subtractFromThis(gF2Polynomial4.shiftLeft(i9));
            gF2Polynomial3.reduceN();
            gF2Polynomial2.xorBit(i9);
            i9 = gF2Polynomial3.len - gF2Polynomial4.len;
        }
        gF2PolynomialArr[0] = gF2Polynomial2;
        gF2PolynomialArr[1] = gF2Polynomial3;
        return gF2PolynomialArr;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GF2Polynomial)) {
            return false;
        }
        GF2Polynomial gF2Polynomial = (GF2Polynomial) obj;
        if (this.len != gF2Polynomial.len) {
            return false;
        }
        for (int i7 = 0; i7 < this.blocks; i7++) {
            if (this.value[i7] != gF2Polynomial.value[i7]) {
                return false;
            }
        }
        return true;
    }

    public void expandN(int i7) {
        if (this.len >= i7) {
            return;
        }
        this.len = i7;
        int i8 = ((i7 - 1) >>> 5) + 1;
        int i9 = this.blocks;
        if (i9 >= i8) {
            return;
        }
        int[] iArr = this.value;
        if (iArr.length >= i8) {
            while (i9 < i8) {
                this.value[i9] = 0;
                i9++;
            }
            this.blocks = i8;
            return;
        }
        int[] iArr2 = new int[i8];
        System.arraycopy(iArr, 0, iArr2, 0, i9);
        this.blocks = i8;
        this.value = iArr2;
    }

    public GF2Polynomial gcd(GF2Polynomial gF2Polynomial) throws RuntimeException {
        if (isZero() && gF2Polynomial.isZero()) {
            throw new ArithmeticException("Both operands of gcd equal zero.");
        }
        if (isZero()) {
            return new GF2Polynomial(gF2Polynomial);
        }
        if (gF2Polynomial.isZero()) {
            return new GF2Polynomial(this);
        }
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this);
        GF2Polynomial gF2Polynomial3 = new GF2Polynomial(gF2Polynomial);
        GF2Polynomial gF2Polynomial4 = gF2Polynomial2;
        GF2Polynomial gF2PolynomialRemainder = gF2Polynomial3;
        while (!gF2PolynomialRemainder.isZero()) {
            GF2Polynomial gF2Polynomial5 = gF2PolynomialRemainder;
            gF2PolynomialRemainder = gF2Polynomial4.remainder(gF2PolynomialRemainder);
            gF2Polynomial4 = gF2Polynomial5;
        }
        return gF2Polynomial4;
    }

    public int getBit(int i7) {
        if (i7 < 0) {
            throw new RuntimeException();
        }
        if (i7 > this.len - 1) {
            return 0;
        }
        return (bitMask[i7 & 31] & this.value[i7 >>> 5]) != 0 ? 1 : 0;
    }

    public int getLength() {
        return this.len;
    }

    public int hashCode() {
        return this.len + this.value.hashCode();
    }

    public GF2Polynomial increase() {
        GF2Polynomial gF2Polynomial = new GF2Polynomial(this);
        gF2Polynomial.increaseThis();
        return gF2Polynomial;
    }

    public void increaseThis() {
        xorBit(0);
    }

    public boolean isIrreducible() {
        if (isZero()) {
            return false;
        }
        GF2Polynomial gF2Polynomial = new GF2Polynomial(this);
        gF2Polynomial.reduceN();
        int i7 = gF2Polynomial.len;
        int i8 = i7 - 1;
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(i7, "X");
        for (int i9 = 1; i9 <= (i8 >> 1); i9++) {
            gF2Polynomial2.squareThisPreCalc();
            gF2Polynomial2 = gF2Polynomial2.remainder(gF2Polynomial);
            GF2Polynomial gF2PolynomialAdd = gF2Polynomial2.add(new GF2Polynomial(32, "X"));
            if (gF2PolynomialAdd.isZero() || !gF2Polynomial.gcd(gF2PolynomialAdd).isOne()) {
                return false;
            }
        }
        return true;
    }

    public boolean isOne() {
        for (int i7 = 1; i7 < this.blocks; i7++) {
            if (this.value[i7] != 0) {
                return false;
            }
        }
        return this.value[0] == 1;
    }

    public boolean isZero() {
        if (this.len == 0) {
            return true;
        }
        for (int i7 = 0; i7 < this.blocks; i7++) {
            if (this.value[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public GF2Polynomial multiply(GF2Polynomial gF2Polynomial) {
        int iMax = Math.max(this.len, gF2Polynomial.len);
        expandN(iMax);
        gF2Polynomial.expandN(iMax);
        return karaMult(gF2Polynomial);
    }

    public GF2Polynomial multiplyClassic(GF2Polynomial gF2Polynomial) {
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(Math.max(this.len, gF2Polynomial.len) << 1);
        GF2Polynomial[] gF2PolynomialArr = new GF2Polynomial[32];
        gF2PolynomialArr[0] = new GF2Polynomial(this);
        for (int i7 = 1; i7 <= 31; i7++) {
            gF2PolynomialArr[i7] = gF2PolynomialArr[i7 - 1].shiftLeft();
        }
        for (int i8 = 0; i8 < gF2Polynomial.blocks; i8++) {
            for (int i9 = 0; i9 <= 31; i9++) {
                if ((gF2Polynomial.value[i8] & bitMask[i9]) != 0) {
                    gF2Polynomial2.xorThisBy(gF2PolynomialArr[i9]);
                }
            }
            for (int i10 = 0; i10 <= 31; i10++) {
                gF2PolynomialArr[i10].shiftBlocksLeft();
            }
        }
        return gF2Polynomial2;
    }

    public GF2Polynomial quotient(GF2Polynomial gF2Polynomial) throws RuntimeException {
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this.len);
        GF2Polynomial gF2Polynomial3 = new GF2Polynomial(this);
        GF2Polynomial gF2Polynomial4 = new GF2Polynomial(gF2Polynomial);
        if (gF2Polynomial4.isZero()) {
            throw new RuntimeException();
        }
        gF2Polynomial3.reduceN();
        gF2Polynomial4.reduceN();
        int i7 = gF2Polynomial3.len;
        int i8 = gF2Polynomial4.len;
        if (i7 < i8) {
            return new GF2Polynomial(0);
        }
        int i9 = i7 - i8;
        gF2Polynomial2.expandN(i9 + 1);
        while (i9 >= 0) {
            gF2Polynomial3.subtractFromThis(gF2Polynomial4.shiftLeft(i9));
            gF2Polynomial3.reduceN();
            gF2Polynomial2.xorBit(i9);
            i9 = gF2Polynomial3.len - gF2Polynomial4.len;
        }
        return gF2Polynomial2;
    }

    public void randomize() {
        for (int i7 = 0; i7 < this.blocks; i7++) {
            this.value[i7] = rand.nextInt();
        }
        zeroUnusedBits();
    }

    public void reduceN() {
        int i7;
        int i8 = this.blocks;
        do {
            i8--;
            i7 = this.value[i8];
            if (i7 != 0) {
                break;
            }
        } while (i8 > 0);
        int i9 = 0;
        while (i7 != 0) {
            i7 >>>= 1;
            i9++;
        }
        this.len = (i8 << 5) + i9;
        this.blocks = i8 + 1;
    }

    void reducePentanomial(int i7, int[] iArr) {
        GF2Polynomial gF2Polynomial = this;
        int i8 = i7 >>> 5;
        int i9 = i7 & 31;
        int i10 = 32 - i9;
        int i11 = iArr[0];
        int i12 = (i7 - i11) >>> 5;
        int i13 = 32 - ((i7 - i11) & 31);
        int i14 = iArr[1];
        int i15 = (i7 - i14) >>> 5;
        int i16 = 32 - ((i7 - i14) & 31);
        int i17 = iArr[2];
        int i18 = (i7 - i17) >>> 5;
        int i19 = 32 - ((i7 - i17) & 31);
        int i20 = ((i7 << 1) - 2) >>> 5;
        while (i20 > i8) {
            int[] iArr2 = gF2Polynomial.value;
            long j7 = ((long) iArr2[i20]) & 4294967295L;
            int i21 = i20 - i8;
            int i22 = i21 - 1;
            int i23 = i8;
            int i24 = i9;
            iArr2[i22] = iArr2[i22] ^ ((int) (j7 << i10));
            iArr2[i21] = (int) (((long) iArr2[i21]) ^ (j7 >>> (32 - i10)));
            int i25 = i20 - i12;
            int i26 = i25 - 1;
            iArr2[i26] = iArr2[i26] ^ ((int) (j7 << i13));
            iArr2[i25] = (int) (((long) iArr2[i25]) ^ (j7 >>> (32 - i13)));
            int i27 = i20 - i15;
            int i28 = i27 - 1;
            iArr2[i28] = iArr2[i28] ^ ((int) (j7 << i16));
            iArr2[i27] = (int) (((long) iArr2[i27]) ^ (j7 >>> (32 - i16)));
            int i29 = i20 - i18;
            int i30 = i29 - 1;
            iArr2[i30] = iArr2[i30] ^ ((int) (j7 << i19));
            iArr2[i29] = (int) ((j7 >>> (32 - i19)) ^ ((long) iArr2[i29]));
            iArr2[i20] = 0;
            i20--;
            gF2Polynomial = this;
            i8 = i23;
            i9 = i24;
        }
        int i31 = i8;
        int i32 = i9;
        int[] iArr3 = gF2Polynomial.value;
        long j8 = ((long) iArr3[i31]) & 4294967295L & (4294967295 << i32);
        iArr3[0] = (int) ((j8 >>> (32 - i10)) ^ ((long) iArr3[0]));
        int i33 = i31 - i12;
        int i34 = i33 - 1;
        if (i34 >= 0) {
            iArr3[i34] = iArr3[i34] ^ ((int) (j8 << i13));
        }
        iArr3[i33] = (int) (((long) iArr3[i33]) ^ (j8 >>> (32 - i13)));
        int i35 = i31 - i15;
        int i36 = i35 - 1;
        if (i36 >= 0) {
            iArr3[i36] = iArr3[i36] ^ ((int) (j8 << i16));
        }
        iArr3[i35] = (int) (((long) iArr3[i35]) ^ (j8 >>> (32 - i16)));
        int i37 = i31 - i18;
        int i38 = i37 - 1;
        if (i38 >= 0) {
            iArr3[i38] = iArr3[i38] ^ ((int) (j8 << i19));
        }
        iArr3[i37] = (int) ((j8 >>> (32 - i19)) ^ ((long) iArr3[i37]));
        iArr3[i31] = iArr3[i31] & reverseRightMask[i32];
        this.blocks = ((i7 - 1) >>> 5) + 1;
        this.len = i7;
    }

    void reduceTrinomial(int i7, int i8) {
        int i9 = i7 >>> 5;
        int i10 = i7 & 31;
        int i11 = 32 - i10;
        int i12 = i7 - i8;
        int i13 = i12 >>> 5;
        int i14 = 32 - (i12 & 31);
        int i15 = ((i7 << 1) - 2) >>> 5;
        while (i15 > i9) {
            int[] iArr = this.value;
            long j7 = 4294967295L & ((long) iArr[i15]);
            int i16 = i15 - i9;
            int i17 = i16 - 1;
            int i18 = i9;
            iArr[i17] = iArr[i17] ^ ((int) (j7 << i11));
            iArr[i16] = (int) (((long) iArr[i16]) ^ (j7 >>> (32 - i11)));
            int i19 = i15 - i13;
            int i20 = i19 - 1;
            iArr[i20] = iArr[i20] ^ ((int) (j7 << i14));
            iArr[i19] = (int) ((j7 >>> (32 - i14)) ^ ((long) iArr[i19]));
            iArr[i15] = 0;
            i15--;
            i9 = i18;
        }
        int i21 = i9;
        int[] iArr2 = this.value;
        long j8 = (4294967295 << i10) & ((long) iArr2[i21]) & 4294967295L;
        iArr2[0] = (int) (((long) iArr2[0]) ^ (j8 >>> (32 - i11)));
        int i22 = i21 - i13;
        int i23 = i22 - 1;
        if (i23 >= 0) {
            iArr2[i23] = iArr2[i23] ^ ((int) (j8 << i14));
        }
        iArr2[i22] = (int) ((j8 >>> (32 - i14)) ^ ((long) iArr2[i22]));
        iArr2[i21] = iArr2[i21] & reverseRightMask[i10];
        this.blocks = ((i7 - 1) >>> 5) + 1;
        this.len = i7;
    }

    public GF2Polynomial remainder(GF2Polynomial gF2Polynomial) throws RuntimeException {
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this);
        GF2Polynomial gF2Polynomial3 = new GF2Polynomial(gF2Polynomial);
        if (gF2Polynomial3.isZero()) {
            throw new RuntimeException();
        }
        gF2Polynomial2.reduceN();
        gF2Polynomial3.reduceN();
        int i7 = gF2Polynomial2.len;
        int i8 = gF2Polynomial3.len;
        if (i7 < i8) {
            return gF2Polynomial2;
        }
        while (true) {
            int i9 = i7 - i8;
            if (i9 < 0) {
                return gF2Polynomial2;
            }
            gF2Polynomial2.subtractFromThis(gF2Polynomial3.shiftLeft(i9));
            gF2Polynomial2.reduceN();
            i7 = gF2Polynomial2.len;
            i8 = gF2Polynomial3.len;
        }
    }

    public void resetBit(int i7) throws RuntimeException {
        if (i7 < 0) {
            throw new RuntimeException();
        }
        if (i7 > this.len - 1) {
            return;
        }
        int[] iArr = this.value;
        int i8 = i7 >>> 5;
        iArr[i8] = (~bitMask[i7 & 31]) & iArr[i8];
    }

    public void setBit(int i7) throws RuntimeException {
        if (i7 < 0 || i7 > this.len - 1) {
            throw new RuntimeException();
        }
        int[] iArr = this.value;
        int i8 = i7 >>> 5;
        iArr[i8] = bitMask[i7 & 31] | iArr[i8];
    }

    void shiftBlocksLeft() {
        int i7 = this.blocks;
        int i8 = i7 + 1;
        this.blocks = i8;
        this.len += 32;
        int[] iArr = this.value;
        if (i8 > iArr.length) {
            int[] iArr2 = new int[i8];
            System.arraycopy(iArr, 0, iArr2, 1, i7);
            this.value = iArr2;
        } else {
            while (i7 >= 1) {
                int[] iArr3 = this.value;
                iArr3[i7] = iArr3[i7 - 1];
                i7--;
            }
            this.value[0] = 0;
        }
    }

    public GF2Polynomial shiftLeft() {
        GF2Polynomial gF2Polynomial = new GF2Polynomial(this.len + 1, this.value);
        for (int i7 = gF2Polynomial.blocks - 1; i7 >= 1; i7--) {
            int[] iArr = gF2Polynomial.value;
            int i8 = iArr[i7] << 1;
            iArr[i7] = i8;
            iArr[i7] = i8 | (iArr[i7 - 1] >>> 31);
        }
        int[] iArr2 = gF2Polynomial.value;
        iArr2[0] = iArr2[0] << 1;
        return gF2Polynomial;
    }

    public void shiftLeftAddThis(GF2Polynomial gF2Polynomial, int i7) {
        int i8;
        if (i7 == 0) {
            addToThis(gF2Polynomial);
            return;
        }
        expandN(gF2Polynomial.len + i7);
        int i9 = i7 >>> 5;
        for (int i10 = gF2Polynomial.blocks - 1; i10 >= 0; i10--) {
            int i11 = i10 + i9;
            int i12 = i11 + 1;
            if (i12 < this.blocks && (i8 = i7 & 31) != 0) {
                int[] iArr = this.value;
                iArr[i12] = (gF2Polynomial.value[i10] >>> (32 - i8)) ^ iArr[i12];
            }
            int[] iArr2 = this.value;
            iArr2[i11] = iArr2[i11] ^ (gF2Polynomial.value[i10] << (i7 & 31));
        }
    }

    public void shiftLeftThis() {
        int i7 = this.len;
        if ((i7 & 31) != 0) {
            this.len = i7 + 1;
            for (int i8 = this.blocks - 1; i8 >= 1; i8--) {
                int[] iArr = this.value;
                int i9 = iArr[i8] << 1;
                iArr[i8] = i9;
                iArr[i8] = i9 | (iArr[i8 - 1] >>> 31);
            }
            int[] iArr2 = this.value;
            iArr2[0] = iArr2[0] << 1;
            return;
        }
        this.len = i7 + 1;
        int i10 = this.blocks + 1;
        this.blocks = i10;
        int[] iArr3 = this.value;
        if (i10 > iArr3.length) {
            int[] iArr4 = new int[i10];
            System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            this.value = iArr4;
        }
        for (int i11 = this.blocks - 1; i11 >= 1; i11--) {
            int[] iArr5 = this.value;
            int i12 = i11 - 1;
            iArr5[i11] = iArr5[i11] | (iArr5[i12] >>> 31);
            iArr5[i12] = iArr5[i12] << 1;
        }
    }

    public GF2Polynomial shiftRight() {
        int i7;
        GF2Polynomial gF2Polynomial = new GF2Polynomial(this.len - 1);
        int i8 = 0;
        System.arraycopy(this.value, 0, gF2Polynomial.value, 0, gF2Polynomial.blocks);
        while (true) {
            i7 = gF2Polynomial.blocks;
            if (i8 > i7 - 2) {
                break;
            }
            int[] iArr = gF2Polynomial.value;
            int i9 = iArr[i8] >>> 1;
            iArr[i8] = i9;
            int i10 = i8 + 1;
            iArr[i8] = i9 | (iArr[i10] << 31);
            i8 = i10;
        }
        int[] iArr2 = gF2Polynomial.value;
        int i11 = i7 - 1;
        iArr2[i11] = iArr2[i11] >>> 1;
        if (i7 < this.blocks) {
            int i12 = i7 - 1;
            iArr2[i12] = (this.value[i7] << 31) | iArr2[i12];
        }
        return gF2Polynomial;
    }

    public void shiftRightThis() {
        int i7;
        int i8 = this.len;
        this.len = i8 - 1;
        this.blocks = ((i8 - 2) >>> 5) + 1;
        int i9 = 0;
        while (true) {
            i7 = this.blocks;
            if (i9 > i7 - 2) {
                break;
            }
            int[] iArr = this.value;
            int i10 = iArr[i9] >>> 1;
            iArr[i9] = i10;
            int i11 = i9 + 1;
            iArr[i9] = i10 | (iArr[i11] << 31);
            i9 = i11;
        }
        int[] iArr2 = this.value;
        int i12 = i7 - 1;
        iArr2[i12] = iArr2[i12] >>> 1;
        if ((this.len & 31) == 0) {
            int i13 = i7 - 1;
            iArr2[i13] = (iArr2[i7] << 31) | iArr2[i13];
        }
    }

    public void squareThisBitwise() {
        if (isZero()) {
            return;
        }
        int i7 = this.blocks;
        int i8 = i7 << 1;
        int[] iArr = new int[i8];
        for (int i9 = i7 - 1; i9 >= 0; i9--) {
            int i10 = this.value[i9];
            int i11 = 1;
            for (int i12 = 0; i12 < 16; i12++) {
                if ((i10 & 1) != 0) {
                    int i13 = i9 << 1;
                    iArr[i13] = iArr[i13] | i11;
                }
                if ((65536 & i10) != 0) {
                    int i14 = (i9 << 1) + 1;
                    iArr[i14] = iArr[i14] | i11;
                }
                i11 <<= 2;
                i10 >>>= 1;
            }
        }
        this.value = iArr;
        this.blocks = i8;
        this.len = (this.len << 1) - 1;
    }

    public void squareThisPreCalc() {
        if (isZero()) {
            return;
        }
        int length = this.value.length;
        int i7 = this.blocks;
        if (length >= (i7 << 1)) {
            for (int i8 = i7 - 1; i8 >= 0; i8--) {
                int[] iArr = this.value;
                int i9 = i8 << 1;
                short[] sArr = squaringTable;
                int i10 = iArr[i8];
                iArr[i9 + 1] = (sArr[(i10 & (-16777216)) >>> 24] << 16) | sArr[(i10 & 16711680) >>> 16];
                int i11 = iArr[i8];
                iArr[i9] = (sArr[(i11 & T.f19215f) >>> 8] << 16) | sArr[i11 & 255];
            }
            this.blocks <<= 1;
            this.len = (this.len << 1) - 1;
            return;
        }
        int[] iArr2 = new int[i7 << 1];
        int i12 = 0;
        while (true) {
            int i13 = this.blocks;
            if (i12 >= i13) {
                this.value = iArr2;
                this.blocks = i13 << 1;
                this.len = (this.len << 1) - 1;
                return;
            }
            int i14 = i12 << 1;
            short[] sArr2 = squaringTable;
            int[] iArr3 = this.value;
            int i15 = iArr3[i12];
            iArr2[i14] = (sArr2[(i15 & T.f19215f) >>> 8] << 16) | sArr2[i15 & 255];
            int i16 = iArr3[i12];
            iArr2[i14 + 1] = (sArr2[(i16 & (-16777216)) >>> 24] << 16) | sArr2[(i16 & 16711680) >>> 16];
            i12++;
        }
    }

    public GF2Polynomial subtract(GF2Polynomial gF2Polynomial) {
        return xor(gF2Polynomial);
    }

    public void subtractFromThis(GF2Polynomial gF2Polynomial) {
        expandN(gF2Polynomial.len);
        xorThisBy(gF2Polynomial);
    }

    public boolean testBit(int i7) {
        if (i7 < 0) {
            throw new RuntimeException();
        }
        if (i7 > this.len - 1) {
            return false;
        }
        return (bitMask[i7 & 31] & this.value[i7 >>> 5]) != 0;
    }

    public byte[] toByteArray() {
        int i7 = ((this.len - 1) >> 3) + 1;
        int i8 = i7 & 3;
        byte[] bArr = new byte[i7];
        for (int i9 = 0; i9 < (i7 >> 2); i9++) {
            int i10 = i7 - (i9 << 2);
            int i11 = this.value[i9];
            bArr[i10 - 1] = (byte) (i11 & 255);
            bArr[i10 - 2] = (byte) ((65280 & i11) >>> 8);
            bArr[i10 - 3] = (byte) ((16711680 & i11) >>> 16);
            bArr[i10 - 4] = (byte) (((-16777216) & i11) >>> 24);
        }
        for (int i12 = 0; i12 < i8; i12++) {
            int i13 = ((i8 - i12) - 1) << 3;
            bArr[i12] = (byte) ((this.value[this.blocks - 1] & (255 << i13)) >>> i13);
        }
        return bArr;
    }

    public BigInteger toFlexiBigInt() {
        return (this.len == 0 || isZero()) ? new BigInteger(0, new byte[0]) : new BigInteger(1, toByteArray());
    }

    public int[] toIntegerArray() {
        int i7 = this.blocks;
        int[] iArr = new int[i7];
        System.arraycopy(this.value, 0, iArr, 0, i7);
        return iArr;
    }

    public String toString(int i7) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        String[] strArr = {PatternSvrResultCode.SUCCESS, "0001", "0010", "0011", "0100", "0101", "0110", "0111", "1000", "1001", "1010", "1011", PatternSvrResultCode.UNDEFINED_COMMAND, PatternSvrResultCode.DOSE_NOT_EXIST_KEY_INFO, "1110", "1111"};
        String str = new String();
        if (i7 == 16) {
            for (int i8 = this.blocks - 1; i8 >= 0; i8--) {
                str = ((((((((str + cArr[(this.value[i8] >>> 28) & 15]) + cArr[(this.value[i8] >>> 24) & 15]) + cArr[(this.value[i8] >>> 20) & 15]) + cArr[(this.value[i8] >>> 16) & 15]) + cArr[(this.value[i8] >>> 12) & 15]) + cArr[(this.value[i8] >>> 8) & 15]) + cArr[(this.value[i8] >>> 4) & 15]) + cArr[this.value[i8] & 15]) + " ";
            }
        } else {
            for (int i9 = this.blocks - 1; i9 >= 0; i9--) {
                str = ((((((((str + strArr[(this.value[i9] >>> 28) & 15]) + strArr[(this.value[i9] >>> 24) & 15]) + strArr[(this.value[i9] >>> 20) & 15]) + strArr[(this.value[i9] >>> 16) & 15]) + strArr[(this.value[i9] >>> 12) & 15]) + strArr[(this.value[i9] >>> 8) & 15]) + strArr[(this.value[i9] >>> 4) & 15]) + strArr[this.value[i9] & 15]) + " ";
            }
        }
        return str;
    }

    public boolean vectorMult(GF2Polynomial gF2Polynomial) throws RuntimeException {
        if (this.len != gF2Polynomial.len) {
            throw new RuntimeException();
        }
        boolean z7 = false;
        for (int i7 = 0; i7 < this.blocks; i7++) {
            int i8 = this.value[i7] & gF2Polynomial.value[i7];
            boolean[] zArr = parity;
            z7 = (((z7 ^ zArr[i8 & 255]) ^ zArr[(i8 >>> 8) & 255]) ^ zArr[(i8 >>> 16) & 255]) ^ zArr[(i8 >>> 24) & 255];
        }
        return z7;
    }

    public GF2Polynomial xor(GF2Polynomial gF2Polynomial) {
        GF2Polynomial gF2Polynomial2;
        int iMin = Math.min(this.blocks, gF2Polynomial.blocks);
        int i7 = 0;
        if (this.len >= gF2Polynomial.len) {
            gF2Polynomial2 = new GF2Polynomial(this);
            while (i7 < iMin) {
                int[] iArr = gF2Polynomial2.value;
                iArr[i7] = iArr[i7] ^ gF2Polynomial.value[i7];
                i7++;
            }
        } else {
            gF2Polynomial2 = new GF2Polynomial(gF2Polynomial);
            while (i7 < iMin) {
                int[] iArr2 = gF2Polynomial2.value;
                iArr2[i7] = iArr2[i7] ^ this.value[i7];
                i7++;
            }
        }
        gF2Polynomial2.zeroUnusedBits();
        return gF2Polynomial2;
    }

    public void xorBit(int i7) throws RuntimeException {
        if (i7 < 0 || i7 > this.len - 1) {
            throw new RuntimeException();
        }
        int[] iArr = this.value;
        int i8 = i7 >>> 5;
        iArr[i8] = bitMask[i7 & 31] ^ iArr[i8];
    }

    public void xorThisBy(GF2Polynomial gF2Polynomial) {
        for (int i7 = 0; i7 < Math.min(this.blocks, gF2Polynomial.blocks); i7++) {
            int[] iArr = this.value;
            iArr[i7] = iArr[i7] ^ gF2Polynomial.value[i7];
        }
        zeroUnusedBits();
    }

    public void randomize(Random random) {
        for (int i7 = 0; i7 < this.blocks; i7++) {
            this.value[i7] = random.nextInt();
        }
        zeroUnusedBits();
    }

    public GF2Polynomial(int i7, Random random) {
        i7 = i7 < 1 ? 1 : i7;
        int i8 = ((i7 - 1) >> 5) + 1;
        this.blocks = i8;
        this.value = new int[i8];
        this.len = i7;
        randomize(random);
    }

    public GF2Polynomial shiftLeft(int i7) {
        GF2Polynomial gF2Polynomial = new GF2Polynomial(this.len + i7, this.value);
        if (i7 >= 32) {
            gF2Polynomial.doShiftBlocksLeft(i7 >>> 5);
        }
        int i8 = i7 & 31;
        if (i8 != 0) {
            for (int i9 = gF2Polynomial.blocks - 1; i9 >= 1; i9--) {
                int[] iArr = gF2Polynomial.value;
                int i10 = iArr[i9] << i8;
                iArr[i9] = i10;
                iArr[i9] = i10 | (iArr[i9 - 1] >>> (32 - i8));
            }
            int[] iArr2 = gF2Polynomial.value;
            iArr2[0] = iArr2[0] << i8;
        }
        return gF2Polynomial;
    }

    public GF2Polynomial(int i7, String str) {
        i7 = i7 < 1 ? 1 : i7;
        int i8 = ((i7 - 1) >> 5) + 1;
        this.blocks = i8;
        this.value = new int[i8];
        this.len = i7;
        if (str.equalsIgnoreCase("ZERO")) {
            assignZero();
            return;
        }
        if (str.equalsIgnoreCase("ONE")) {
            assignOne();
            return;
        }
        if (str.equalsIgnoreCase("RANDOM")) {
            randomize();
            return;
        }
        if (str.equalsIgnoreCase("X")) {
            assignX();
            return;
        }
        if (str.equalsIgnoreCase("ALL")) {
            assignAll();
            return;
        }
        throw new IllegalArgumentException("Error: GF2Polynomial was called using " + str + " as value!");
    }

    public GF2Polynomial(int i7, int[] iArr) {
        i7 = i7 < 1 ? 1 : i7;
        int i8 = ((i7 - 1) >> 5) + 1;
        this.blocks = i8;
        this.value = new int[i8];
        this.len = i7;
        System.arraycopy(iArr, 0, this.value, 0, Math.min(i8, iArr.length));
        zeroUnusedBits();
    }

    public GF2Polynomial(int i7, byte[] bArr) {
        int i8;
        i7 = i7 < 1 ? 1 : i7;
        int i9 = ((i7 - 1) >> 5) + 1;
        this.blocks = i9;
        this.value = new int[i9];
        this.len = i7;
        int iMin = Math.min(((bArr.length - 1) >> 2) + 1, i9);
        int i10 = 0;
        while (true) {
            i8 = iMin - 1;
            if (i10 >= i8) {
                break;
            }
            int length = bArr.length - (i10 << 2);
            int[] iArr = this.value;
            int i11 = bArr[length - 1] & w0.f144910d;
            iArr[i10] = i11;
            int i12 = (65280 & (bArr[length - 2] << 8)) | i11;
            iArr[i10] = i12;
            int i13 = (16711680 & (bArr[length - 3] << 16)) | i12;
            iArr[i10] = i13;
            iArr[i10] = ((bArr[length - 4] << oms_ab.f122600i) & (-16777216)) | i13;
            i10++;
        }
        int length2 = bArr.length - (i8 << 2);
        int i14 = length2 - 1;
        int[] iArr2 = this.value;
        int i15 = bArr[i14] & w0.f144910d;
        iArr2[i8] = i15;
        if (i14 > 0) {
            iArr2[i8] = (65280 & (bArr[length2 - 2] << 8)) | i15;
        }
        if (i14 > 1) {
            iArr2[i8] = iArr2[i8] | (16711680 & (bArr[length2 - 3] << 16));
        }
        if (i14 > 2) {
            iArr2[i8] = ((bArr[length2 - 4] << oms_ab.f122600i) & (-16777216)) | iArr2[i8];
        }
        zeroUnusedBits();
        reduceN();
    }

    public GF2Polynomial(int i7, BigInteger bigInteger) {
        i7 = i7 < 1 ? 1 : i7;
        int i8 = ((i7 - 1) >> 5) + 1;
        this.blocks = i8;
        this.value = new int[i8];
        this.len = i7;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0) {
            int length = byteArray.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(byteArray, 1, bArr, 0, length);
            byteArray = bArr;
        }
        int length2 = byteArray.length & 3;
        int length3 = (byteArray.length - 1) >> 2;
        for (int i9 = 0; i9 < length2; i9++) {
            int[] iArr = this.value;
            iArr[length3] = iArr[length3] | ((byteArray[i9] & w0.f144910d) << (((length2 - 1) - i9) << 3));
        }
        for (int i10 = 0; i10 <= ((byteArray.length - 4) >> 2); i10++) {
            int length4 = (byteArray.length - 1) - (i10 << 2);
            int[] iArr2 = this.value;
            int i11 = byteArray[length4] & w0.f144910d;
            iArr2[i10] = i11;
            int i12 = i11 | ((byteArray[length4 - 1] << 8) & T.f19215f);
            iArr2[i10] = i12;
            int i13 = i12 | ((byteArray[length4 - 2] << 16) & 16711680);
            iArr2[i10] = i13;
            iArr2[i10] = ((byteArray[length4 - 3] << oms_ab.f122600i) & (-16777216)) | i13;
        }
        int i14 = this.len;
        if ((i14 & 31) != 0) {
            int[] iArr3 = this.value;
            int i15 = this.blocks - 1;
            iArr3[i15] = reverseRightMask[i14 & 31] & iArr3[i15];
        }
        reduceN();
    }

    public GF2Polynomial(GF2Polynomial gF2Polynomial) {
        this.len = gF2Polynomial.len;
        this.blocks = gF2Polynomial.blocks;
        this.value = IntUtils.clone(gF2Polynomial.value);
    }
}
