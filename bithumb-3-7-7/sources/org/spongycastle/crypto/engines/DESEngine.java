package org.spongycastle.crypto.engines;

import android.R;
import androidx.core.view.E;
import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.io.encoding.a;
import kotlin.w0;
import org.spongycastle.asn1.cmp.PKIFailureInfo;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class DESEngine implements BlockCipher {
    protected static final int BLOCK_SIZE = 8;
    private int[] workingKey = null;
    private static final short[] bytebit = {128, 64, 32, 16, 8, 4, 2, 1};
    private static final int[] bigbyte = {8388608, 4194304, 2097152, 1048576, 524288, 262144, 131072, 65536, 32768, 16384, 8192, 4096, 2048, 1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1};
    private static final byte[] pc1 = {56, oms_ab.f122604t, 40, 32, oms_ab.f122600i, 16, 8, 0, 57, oms_ab.f122601o, 41, 33, 25, 17, 9, 1, 58, 50, 42, 34, 26, 18, 10, 2, 59, 51, 43, 35, 62, 54, 46, 38, 30, oms_ab.f122602r, 14, 6, a.f140210i, 53, 45, 37, 29, 21, 13, 5, 60, 52, 44, 36, 28, 20, oms_ab.f122597c, 4, 27, oms_ab.f122599f, 11, 3};
    private static final byte[] totrot = {1, 2, 4, 6, 8, 10, oms_ab.f122597c, 14, 15, 17, oms_ab.f122599f, 21, oms_ab.f122609y, 25, 27, 28};
    private static final byte[] pc2 = {13, 16, 10, oms_ab.f122609y, 0, 4, 2, 27, 14, 5, 20, 9, oms_ab.f122602r, 18, 11, 3, 25, 7, 15, 6, 26, oms_ab.f122599f, oms_ab.f122597c, 1, 40, 51, 30, 36, 46, 54, 29, 39, 50, 44, 32, 47, 43, oms_ab.f122604t, 38, 55, 33, 52, 45, 41, oms_ab.f122601o, 35, 28, 31};
    private static final int[] SP1 = {R.attr.transitionName, 0, 65536, R.attr.fillColor, R.attr.manageSpaceActivity, 66564, 4, 65536, 1024, R.attr.transitionName, R.attr.fillColor, 1024, 16778244, R.attr.manageSpaceActivity, 16777216, 4, SPassError.NO_ADDITIONAL_INFO, 16778240, 16778240, 66560, 66560, R.attr.theme, R.attr.theme, 16778244, E.f19076o, 16777220, 16777220, E.f19076o, 0, SPassError.NO_ADDITIONAL_INFO, 66564, 16777216, 65536, R.attr.fillColor, 4, R.attr.theme, R.attr.transitionName, 16777216, 16777216, 1024, R.attr.manageSpaceActivity, 65536, 66560, 16777220, 1024, 4, 16778244, 66564, R.attr.fillColor, E.f19076o, R.attr.theme, 16778244, 16777220, SPassError.NO_ADDITIONAL_INFO, 66564, R.attr.transitionName, SPassError.NO_ADDITIONAL_INFO, 16778240, 16778240, 0, E.f19076o, 66560, 0, R.attr.manageSpaceActivity};
    private static final int[] SP2 = {-2146402272, -2147450880, 32768, 1081376, 1048576, 32, -2146435040, -2147450848, -2147483616, -2146402272, -2146402304, Integer.MIN_VALUE, -2147450880, 1048576, 32, -2146435040, 1081344, 1048608, -2147450848, 0, Integer.MIN_VALUE, 32768, 1081376, -2146435072, 1048608, -2147483616, 0, 1081344, 32800, -2146402304, -2146435072, 32800, 0, 1081376, -2146435040, 1048576, -2147450848, -2146435072, -2146402304, 32768, -2146435072, -2147450880, 32, -2146402272, 1081376, 32, 32768, Integer.MIN_VALUE, 32800, -2146402304, 1048576, -2147483616, 1048608, -2147450848, -2147483616, 1048608, 1081344, 0, -2147450880, 32800, Integer.MIN_VALUE, -2146435040, -2146402272, 1081344};
    private static final int[] SP3 = {520, 134349312, 0, 134348808, 134218240, 0, 131592, 134218240, 131080, 134217736, 134217736, 131072, 134349320, 131080, 134348800, 520, 134217728, 8, 134349312, 512, 131584, 134348800, 134348808, 131592, 134218248, 131584, 131072, 134218248, 8, 134349320, 512, 134217728, 134349312, 134217728, 131080, 520, 131072, 134349312, 134218240, 0, 512, 131080, 134349320, 134218240, 134217736, 512, 0, 134348808, 134218248, 131072, 134217728, 134349320, 8, 131592, 131584, 134217736, 134348800, 134218248, 520, 134348800, 131592, 8, 134348808, 131584};
    private static final int[] SP4 = {8396801, 8321, 8321, 128, 8396928, 8388737, 8388609, 8193, 0, 8396800, 8396800, 8396929, 129, 0, 8388736, 8388609, 1, 8192, 8388608, 8396801, 128, 8388608, 8193, 8320, 8388737, 1, 8320, 8388736, 8192, 8396928, 8396929, 129, 8388736, 8388609, 8396800, 8396929, 129, 0, 0, 8396800, 8320, 8388736, 8388737, 1, 8396801, 8321, 8321, 128, 8396929, 129, 1, 8192, 8388609, 8193, 8396928, 8388737, 8193, 8320, 8388608, 8396801, 128, 8388608, 8192, 8396928};
    private static final int[] SP5 = {256, 34078976, 34078720, 1107296512, 524288, 256, 1073741824, 34078720, 1074266368, 524288, 33554688, 1074266368, 1107296512, 1107820544, 524544, 1073741824, 33554432, 1074266112, 1074266112, 0, 1073742080, 1107820800, 1107820800, 33554688, 1107820544, 1073742080, 0, 1107296256, 34078976, 33554432, 1107296256, 524544, 524288, 1107296512, 256, 33554432, 1073741824, 34078720, 1107296512, 1074266368, 33554688, 1073741824, 1107820544, 34078976, 1074266368, 256, 33554432, 1107820544, 1107820800, 524544, 1107296256, 1107820800, 34078720, 0, 1074266112, 1107296256, 524544, 33554688, 1073742080, 524288, 0, 1074266112, 34078976, 1073742080};
    private static final int[] SP6 = {536870928, 541065216, 16384, 541081616, 541065216, 16, 541081616, 4194304, 536887296, 4210704, 4194304, 536870928, 4194320, 536887296, PKIFailureInfo.duplicateCertReq, 16400, 0, 4194320, 536887312, 16384, 4210688, 536887312, 16, 541065232, 541065232, 0, 4210704, 541081600, 16400, 4210688, 541081600, PKIFailureInfo.duplicateCertReq, 536887296, 16, 541065232, 4210688, 541081616, 4194304, 16400, 536870928, 4194304, 536887296, PKIFailureInfo.duplicateCertReq, 16400, 536870928, 541081616, 4210688, 541065216, 4210704, 541081600, 0, 541065232, 16, 16384, 541065216, 4210704, 16384, 4194320, 536887312, 0, 541081600, PKIFailureInfo.duplicateCertReq, 4194320, 536887312};
    private static final int[] SP7 = {2097152, 69206018, 67110914, 0, 2048, 67110914, 2099202, 69208064, 69208066, 2097152, 0, 67108866, 2, 67108864, 69206018, 2050, 67110912, 2099202, 2097154, 67110912, 67108866, 69206016, 69208064, 2097154, 69206016, 2048, 2050, 69208066, 2099200, 2, 67108864, 2099200, 67108864, 2099200, 2097152, 67110914, 67110914, 69206018, 69206018, 2, 2097154, 67108864, 67110912, 2097152, 69208064, 2050, 2099202, 69208064, 2050, 67108866, 69208066, 69206016, 2099200, 0, 2, 69208066, 0, 2099202, 69206016, 2048, 67108866, 67110912, 2048, 2097154};
    private static final int[] SP8 = {268439616, 4096, 262144, 268701760, R4.a.f7193d, 268439616, 64, R4.a.f7193d, 262208, 268697600, 268701760, 266240, 268701696, 266304, 4096, 64, 268697600, 268435520, 268439552, 4160, 266240, 262208, 268697664, 268701696, 4160, 0, 0, 268697664, 268435520, 268439552, 266304, 262144, 266304, 262144, 268701696, 4096, 64, 268697664, 4096, 266304, 268439552, 64, 268435520, 268697600, 268697664, R4.a.f7193d, 262144, 268439616, 0, 268701760, 262208, 268435520, 268697600, 268439552, 268439616, 0, 268701760, 266240, 266240, 4160, 4160, 262208, R4.a.f7193d, 268701696};

    protected void desFunc(int[] iArr, byte[] bArr, int i7, byte[] bArr2, int i8) {
        int i9 = ((bArr[i7] & w0.f144910d) << 24) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8) | (bArr[i7 + 3] & w0.f144910d);
        int i10 = ((bArr[i7 + 4] & w0.f144910d) << 24) | ((bArr[i7 + 5] & w0.f144910d) << 16) | ((bArr[i7 + 6] & w0.f144910d) << 8) | (bArr[i7 + 7] & w0.f144910d);
        int i11 = ((i9 >>> 4) ^ i10) & 252645135;
        int i12 = i10 ^ i11;
        int i13 = i9 ^ (i11 << 4);
        int i14 = ((i13 >>> 16) ^ i12) & 65535;
        int i15 = i12 ^ i14;
        int i16 = i13 ^ (i14 << 16);
        int i17 = ((i15 >>> 2) ^ i16) & 858993459;
        int i18 = i16 ^ i17;
        int i19 = i15 ^ (i17 << 2);
        int i20 = ((i19 >>> 8) ^ i18) & 16711935;
        int i21 = i18 ^ i20;
        int i22 = i19 ^ (i20 << 8);
        int i23 = ((i22 >>> 31) & 1) | (i22 << 1);
        int i24 = (i21 ^ i23) & (-1431655766);
        int i25 = i21 ^ i24;
        int i26 = i23 ^ i24;
        int i27 = ((i25 >>> 31) & 1) | (i25 << 1);
        for (int i28 = 0; i28 < 8; i28++) {
            int i29 = i28 * 4;
            int i30 = ((i26 << 28) | (i26 >>> 4)) ^ iArr[i29];
            int[] iArr2 = SP7;
            int i31 = iArr2[i30 & 63];
            int[] iArr3 = SP5;
            int i32 = i31 | iArr3[(i30 >>> 8) & 63];
            int[] iArr4 = SP3;
            int i33 = i32 | iArr4[(i30 >>> 16) & 63];
            int[] iArr5 = SP1;
            int i34 = iArr5[(i30 >>> 24) & 63] | i33;
            int i35 = iArr[i29 + 1] ^ i26;
            int[] iArr6 = SP8;
            int i36 = i34 | iArr6[i35 & 63];
            int[] iArr7 = SP6;
            int i37 = i36 | iArr7[(i35 >>> 8) & 63];
            int[] iArr8 = SP4;
            int i38 = i37 | iArr8[(i35 >>> 16) & 63];
            int[] iArr9 = SP2;
            i27 ^= i38 | iArr9[(i35 >>> 24) & 63];
            int i39 = ((i27 << 28) | (i27 >>> 4)) ^ iArr[i29 + 2];
            int i40 = iArr5[(i39 >>> 24) & 63] | iArr2[i39 & 63] | iArr3[(i39 >>> 8) & 63] | iArr4[(i39 >>> 16) & 63];
            int i41 = iArr[i29 + 3] ^ i27;
            i26 ^= (((i40 | iArr6[i41 & 63]) | iArr7[(i41 >>> 8) & 63]) | iArr8[(i41 >>> 16) & 63]) | iArr9[(i41 >>> 24) & 63];
        }
        int i42 = (i26 >>> 1) | (i26 << 31);
        int i43 = (i27 ^ i42) & (-1431655766);
        int i44 = i27 ^ i43;
        int i45 = i42 ^ i43;
        int i46 = (i44 >>> 1) | (i44 << 31);
        int i47 = ((i46 >>> 8) ^ i45) & 16711935;
        int i48 = i45 ^ i47;
        int i49 = i46 ^ (i47 << 8);
        int i50 = ((i49 >>> 2) ^ i48) & 858993459;
        int i51 = i48 ^ i50;
        int i52 = i49 ^ (i50 << 2);
        int i53 = ((i51 >>> 16) ^ i52) & 65535;
        int i54 = i52 ^ i53;
        int i55 = i51 ^ (i53 << 16);
        int i56 = ((i55 >>> 4) ^ i54) & 252645135;
        int i57 = i54 ^ i56;
        int i58 = i55 ^ (i56 << 4);
        bArr2[i8] = (byte) ((i58 >>> 24) & 255);
        bArr2[i8 + 1] = (byte) ((i58 >>> 16) & 255);
        bArr2[i8 + 2] = (byte) ((i58 >>> 8) & 255);
        bArr2[i8 + 3] = (byte) (i58 & 255);
        bArr2[i8 + 4] = (byte) ((i57 >>> 24) & 255);
        bArr2[i8 + 5] = (byte) ((i57 >>> 16) & 255);
        bArr2[i8 + 6] = (byte) ((i57 >>> 8) & 255);
        bArr2[i8 + 7] = (byte) (i57 & 255);
    }

    protected int[] generateWorkingKey(boolean z7, byte[] bArr) {
        int i7;
        int[] iArr = new int[32];
        boolean[] zArr = new boolean[56];
        boolean[] zArr2 = new boolean[56];
        int i8 = 0;
        while (true) {
            boolean z8 = true;
            if (i8 >= 56) {
                break;
            }
            byte b7 = pc1[i8];
            if ((bytebit[b7 & 7] & bArr[b7 >>> 3]) == 0) {
                z8 = false;
            }
            zArr[i8] = z8;
            i8++;
        }
        for (int i9 = 0; i9 < 16; i9++) {
            int i10 = z7 ? i9 << 1 : (15 - i9) << 1;
            int i11 = i10 + 1;
            iArr[i11] = 0;
            iArr[i10] = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= 28) {
                    break;
                }
                int i13 = totrot[i9] + i12;
                if (i13 < 28) {
                    zArr2[i12] = zArr[i13];
                } else {
                    zArr2[i12] = zArr[i13 - 28];
                }
                i12++;
            }
            for (i7 = 28; i7 < 56; i7++) {
                int i14 = totrot[i9] + i7;
                if (i14 < 56) {
                    zArr2[i7] = zArr[i14];
                } else {
                    zArr2[i7] = zArr[i14 - 28];
                }
            }
            for (int i15 = 0; i15 < 24; i15++) {
                byte[] bArr2 = pc2;
                if (zArr2[bArr2[i15]]) {
                    iArr[i10] = iArr[i10] | bigbyte[i15];
                }
                if (zArr2[bArr2[i15 + 24]]) {
                    iArr[i11] = iArr[i11] | bigbyte[i15];
                }
            }
        }
        for (int i16 = 0; i16 != 32; i16 += 2) {
            int i17 = iArr[i16];
            int i18 = i16 + 1;
            int i19 = iArr[i18];
            iArr[i16] = ((16515072 & i19) >>> 10) | ((i17 & 16515072) << 6) | ((i17 & 4032) << 10) | ((i19 & 4032) >>> 6);
            iArr[i18] = ((i17 & 63) << 16) | ((i17 & 258048) << 12) | ((258048 & i19) >>> 4) | (i19 & 63);
        }
        return iArr;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "DES";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("invalid parameter passed to DES init - " + cipherParameters.getClass().getName());
        }
        KeyParameter keyParameter = (KeyParameter) cipherParameters;
        if (keyParameter.getKey().length > 8) {
            throw new IllegalArgumentException("DES key too long - should be 8 bytes");
        }
        this.workingKey = generateWorkingKey(z7, keyParameter.getKey());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int[] iArr = this.workingKey;
        if (iArr == null) {
            throw new IllegalStateException("DES engine not initialised");
        }
        if (i7 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        desFunc(iArr, bArr, i7, bArr2, i8);
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
