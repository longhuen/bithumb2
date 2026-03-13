package org.spongycastle.crypto.engines;

import androidx.core.view.E;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.io.encoding.a;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;
import okio.k0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.signers.PSSSigner;
import org.spongycastle.crypto.tls.CipherSuite;

/* JADX INFO: loaded from: classes6.dex */
public final class TwofishEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int GF256_FDBK = 361;
    private static final int GF256_FDBK_2 = 180;
    private static final int GF256_FDBK_4 = 90;
    private static final int INPUT_WHITEN = 0;
    private static final int MAX_KEY_BITS = 256;
    private static final int MAX_ROUNDS = 16;
    private static final int OUTPUT_WHITEN = 4;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final byte[][] f154271P = {new byte[]{-87, 103, -77, -24, 4, -3, -93, 118, -102, -110, C7394o.f140444b, 120, -28, -35, -47, 56, 13, -58, 53, -104, oms_ab.f122600i, -9, -20, 108, 67, 117, 55, 38, -6, oms_ab.f122599f, -108, 72, -14, -48, -117, oms_ab.f122604t, -124, 84, -33, 35, 25, 91, a.f140210i, 89, -13, -82, -94, -126, 99, 1, -125, 46, -39, 81, -101, 124, -90, -21, -91, -66, oms_ab.f122602r, oms_ab.f122597c, -29, 97, -64, -116, 58, -11, 115, 44, 37, 11, -69, 78, -119, 107, 83, 106, -76, -15, -31, -26, -67, 69, -30, -12, -74, 102, -52, -107, 3, 86, -44, 28, 30, -41, -5, -61, -114, -75, -23, -49, -65, -70, -22, 119, 57, -81, 51, -55, 98, 113, -127, 121, 9, -83, 36, -51, -7, -40, -27, -59, -71, 77, 68, 8, -122, -25, -95, 29, -86, -19, 6, 112, -78, -46, 65, 123, oms_ab.f122607w, 17, oms_ab.f122601o, -62, 39, -112, 32, -10, 96, -1, -106, 92, -79, -85, -98, -100, 82, 27, 95, -109, 10, -17, -111, -123, 73, -18, 45, 79, -113, 59, 71, -121, 109, 70, -42, 62, 105, 100, 42, -50, -53, 47, -4, -105, 5, 122, -84, C7394o.f140445c, -43, 26, 75, 14, -89, 90, 40, 20, k0.f150821a, 41, -120, 60, 76, 2, -72, -38, -80, oms_ab.f122609y, 85, 31, -118, 125, 87, -57, -115, 116, -73, -60, -97, 114, 126, 21, 34, 18, 88, 7, -103, 52, 110, 80, -34, 104, 101, PSSSigner.TRAILER_IMPLICIT, -37, -8, -56, -88, 43, 64, -36, -2, 50, -92, -54, 16, 33, -16, -45, 93, 15, 0, 111, -99, 54, 66, 74, 94, -63, -32}, new byte[]{117, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, -42, 50, -40, -3, 55, 113, -15, -31, oms_ab.f122604t, 15, -8, 27, -121, -6, 6, k0.f150821a, 94, -70, -82, 91, -118, 0, PSSSigner.TRAILER_IMPLICIT, -99, 109, -63, -79, 14, C7394o.f140444b, 93, -46, -43, oms_ab.f122607w, -124, 7, 20, -75, -112, 44, -93, -78, 115, 76, 84, -110, 116, 54, 81, 56, -80, -67, 90, -4, 96, 98, -106, 108, 66, -9, 16, 124, 40, 39, -116, oms_ab.f122599f, -107, -100, -57, 36, 70, 59, 112, -54, -29, -123, -53, 17, -48, -109, -72, -90, -125, 32, -1, -97, 119, -61, -52, 3, 111, 8, -65, 64, -25, 43, -30, 121, oms_ab.f122597c, -86, -126, 65, 58, -22, -71, -28, -102, -92, -105, 126, -38, 122, oms_ab.f122609y, 102, -108, -95, 29, a.f140210i, -16, -34, -77, 11, 114, -89, 28, -17, -47, 83, 62, -113, 51, 38, 95, -20, 118, 42, 73, -127, -120, -18, 33, -60, 26, -21, -39, -59, 57, -103, -51, -83, oms_ab.f122601o, -117, 1, oms_ab.f122600i, 35, -35, 31, 78, 45, -7, 72, 79, -14, 101, -114, 120, 92, 88, 25, -115, -27, -104, 87, 103, C7394o.f140445c, 5, 100, -81, 99, -74, -2, -11, -73, 60, -91, -50, -23, 104, 68, -32, 77, 67, 105, 41, 46, -84, 21, 89, -88, 10, -98, 110, 71, -33, 52, 53, 106, -49, -36, 34, -55, -64, -101, -119, -44, -19, -85, 18, -94, 13, 82, -69, 2, 47, -87, -41, 97, 30, -76, 80, 4, -10, -62, oms_ab.f122602r, 37, -122, 86, 85, 9, -66, -111}};
    private static final int P_00 = 1;
    private static final int P_01 = 0;
    private static final int P_02 = 0;
    private static final int P_03 = 1;
    private static final int P_04 = 1;
    private static final int P_10 = 0;
    private static final int P_11 = 0;
    private static final int P_12 = 1;
    private static final int P_13 = 1;
    private static final int P_14 = 0;
    private static final int P_20 = 1;
    private static final int P_21 = 1;
    private static final int P_22 = 0;
    private static final int P_23 = 0;
    private static final int P_24 = 0;
    private static final int P_30 = 0;
    private static final int P_31 = 1;
    private static final int P_32 = 1;
    private static final int P_33 = 0;
    private static final int P_34 = 1;
    private static final int ROUNDS = 16;
    private static final int ROUND_SUBKEYS = 8;
    private static final int RS_GF_FDBK = 333;
    private static final int SK_BUMP = 16843009;
    private static final int SK_ROTL = 9;
    private static final int SK_STEP = 33686018;
    private static final int TOTAL_SUBKEYS = 40;
    private int[] gSBox;
    private int[] gSubKeys;
    private boolean encrypting = false;
    private int[] gMDS0 = new int[256];
    private int[] gMDS1 = new int[256];
    private int[] gMDS2 = new int[256];
    private int[] gMDS3 = new int[256];
    private int k64Cnt = 0;
    private byte[] workingKey = null;

    public TwofishEngine() {
        for (int i7 = 0; i7 < 256; i7++) {
            byte[][] bArr = f154271P;
            int i8 = bArr[0][i7] & w0.f144910d;
            int iMx_X = Mx_X(i8) & 255;
            int iMx_Y = Mx_Y(i8) & 255;
            int i9 = bArr[1][i7] & 255;
            int[] iArr = {i8, i9};
            int[] iArr2 = {iMx_X, Mx_X(i9) & 255};
            int[] iArr3 = {iMx_Y, Mx_Y(i9) & 255};
            int[] iArr4 = this.gMDS0;
            int i10 = iArr[1] | (iArr2[1] << 8);
            int i11 = iArr3[1];
            iArr4[i7] = i10 | (i11 << 16) | (i11 << 24);
            int[] iArr5 = this.gMDS1;
            int i12 = iArr3[0];
            iArr5[i7] = i12 | (i12 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr6 = this.gMDS2;
            int i13 = iArr2[1];
            int i14 = iArr3[1];
            iArr6[i7] = (iArr[1] << 16) | i13 | (i14 << 8) | (i14 << 24);
            int[] iArr7 = this.gMDS3;
            int i15 = iArr2[0];
            iArr7[i7] = (iArr3[0] << 16) | (iArr[0] << 8) | i15 | (i15 << 24);
        }
    }

    private void Bits32ToBytes(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) i7;
        bArr[i8 + 1] = (byte) (i7 >> 8);
        bArr[i8 + 2] = (byte) (i7 >> 16);
        bArr[i8 + 3] = (byte) (i7 >> 24);
    }

    private int BytesTo32Bits(byte[] bArr, int i7) {
        return ((bArr[i7 + 3] & w0.f144910d) << 24) | (bArr[i7] & w0.f144910d) | ((bArr[i7 + 1] & w0.f144910d) << 8) | ((bArr[i7 + 2] & w0.f144910d) << 16);
    }

    private int F32(int i7, int[] iArr) {
        int i8;
        int i9;
        int iB0 = b0(i7);
        int iB1 = b1(i7);
        int iB2 = b2(i7);
        int iB3 = b3(i7);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = this.k64Cnt & 3;
        if (i14 != 0) {
            if (i14 == 1) {
                int[] iArr2 = this.gMDS0;
                byte[][] bArr = f154271P;
                i8 = (iArr2[(bArr[0][iB0] & w0.f144910d) ^ b0(i10)] ^ this.gMDS1[(bArr[0][iB1] & w0.f144910d) ^ b1(i10)]) ^ this.gMDS2[(bArr[1][iB2] & w0.f144910d) ^ b2(i10)];
                i9 = this.gMDS3[(bArr[1][iB3] & w0.f144910d) ^ b3(i10)];
                return i8 ^ i9;
            }
            if (i14 != 2) {
                if (i14 != 3) {
                    return 0;
                }
            }
            int[] iArr3 = this.gMDS0;
            byte[][] bArr2 = f154271P;
            byte[] bArr3 = bArr2[0];
            i8 = (iArr3[(bArr3[(bArr3[iB0] & w0.f144910d) ^ b0(i11)] & w0.f144910d) ^ b0(i10)] ^ this.gMDS1[(bArr2[0][(bArr2[1][iB1] & w0.f144910d) ^ b1(i11)] & w0.f144910d) ^ b1(i10)]) ^ this.gMDS2[(bArr2[1][(bArr2[0][iB2] & w0.f144910d) ^ b2(i11)] & w0.f144910d) ^ b2(i10)];
            int[] iArr4 = this.gMDS3;
            byte[] bArr4 = bArr2[1];
            i9 = iArr4[(bArr4[(bArr4[iB3] & w0.f144910d) ^ b3(i11)] & w0.f144910d) ^ b3(i10)];
            return i8 ^ i9;
        }
        byte[][] bArr5 = f154271P;
        iB0 = (bArr5[1][iB0] & w0.f144910d) ^ b0(i13);
        iB1 = (bArr5[0][iB1] & w0.f144910d) ^ b1(i13);
        iB2 = (bArr5[0][iB2] & w0.f144910d) ^ b2(i13);
        iB3 = (bArr5[1][iB3] & w0.f144910d) ^ b3(i13);
        byte[][] bArr6 = f154271P;
        iB0 = (bArr6[1][iB0] & w0.f144910d) ^ b0(i12);
        iB1 = (bArr6[1][iB1] & w0.f144910d) ^ b1(i12);
        iB2 = (bArr6[0][iB2] & w0.f144910d) ^ b2(i12);
        iB3 = (bArr6[0][iB3] & w0.f144910d) ^ b3(i12);
        int[] iArr32 = this.gMDS0;
        byte[][] bArr22 = f154271P;
        byte[] bArr32 = bArr22[0];
        i8 = (iArr32[(bArr32[(bArr32[iB0] & w0.f144910d) ^ b0(i11)] & w0.f144910d) ^ b0(i10)] ^ this.gMDS1[(bArr22[0][(bArr22[1][iB1] & w0.f144910d) ^ b1(i11)] & w0.f144910d) ^ b1(i10)]) ^ this.gMDS2[(bArr22[1][(bArr22[0][iB2] & w0.f144910d) ^ b2(i11)] & w0.f144910d) ^ b2(i10)];
        int[] iArr42 = this.gMDS3;
        byte[] bArr42 = bArr22[1];
        i9 = iArr42[(bArr42[(bArr42[iB3] & w0.f144910d) ^ b3(i11)] & w0.f144910d) ^ b3(i10)];
        return i8 ^ i9;
    }

    private int Fe32_0(int i7) {
        int[] iArr = this.gSBox;
        return iArr[(((i7 >>> 24) & 255) * 2) + E.f19071j] ^ ((iArr[(i7 & 255) * 2] ^ iArr[(((i7 >>> 8) & 255) * 2) + 1]) ^ iArr[(((i7 >>> 16) & 255) * 2) + 512]);
    }

    private int Fe32_3(int i7) {
        int[] iArr = this.gSBox;
        return iArr[(((i7 >>> 16) & 255) * 2) + E.f19071j] ^ ((iArr[((i7 >>> 24) & 255) * 2] ^ iArr[((i7 & 255) * 2) + 1]) ^ iArr[(((i7 >>> 8) & 255) * 2) + 512]);
    }

    private int LFSR1(int i7) {
        return ((i7 & 1) != 0 ? 180 : 0) ^ (i7 >> 1);
    }

    private int LFSR2(int i7) {
        return ((i7 >> 2) ^ ((i7 & 2) != 0 ? 180 : 0)) ^ ((i7 & 1) != 0 ? 90 : 0);
    }

    private int Mx_X(int i7) {
        return i7 ^ LFSR2(i7);
    }

    private int Mx_Y(int i7) {
        return LFSR2(i7) ^ (LFSR1(i7) ^ i7);
    }

    private int RS_MDS_Encode(int i7, int i8) {
        for (int i9 = 0; i9 < 4; i9++) {
            i8 = RS_rem(i8);
        }
        int iRS_rem = i7 ^ i8;
        for (int i10 = 0; i10 < 4; i10++) {
            iRS_rem = RS_rem(iRS_rem);
        }
        return iRS_rem;
    }

    private int RS_rem(int i7) {
        int i8 = i7 >>> 24;
        int i9 = i8 & 255;
        int i10 = ((i9 << 1) ^ ((i8 & 128) != 0 ? RS_GF_FDBK : 0)) & 255;
        int i11 = ((i9 >>> 1) ^ ((i8 & 1) != 0 ? CipherSuite.TLS_DH_anon_WITH_AES_128_GCM_SHA256 : 0)) ^ i10;
        return ((((i7 << 8) ^ (i11 << 24)) ^ (i10 << 16)) ^ (i11 << 8)) ^ i9;
    }

    private int b0(int i7) {
        return i7 & 255;
    }

    private int b1(int i7) {
        return (i7 >>> 8) & 255;
    }

    private int b2(int i7) {
        return (i7 >>> 16) & 255;
    }

    private int b3(int i7) {
        return (i7 >>> 24) & 255;
    }

    private void decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesTo32Bits = BytesTo32Bits(bArr, i7) ^ this.gSubKeys[4];
        int iBytesTo32Bits2 = BytesTo32Bits(bArr, i7 + 4) ^ this.gSubKeys[5];
        int iBytesTo32Bits3 = BytesTo32Bits(bArr, i7 + 8) ^ this.gSubKeys[6];
        int iBytesTo32Bits4 = BytesTo32Bits(bArr, i7 + 12) ^ this.gSubKeys[7];
        int i9 = 39;
        for (int i10 = 0; i10 < 16; i10 += 2) {
            int iFe32_0 = Fe32_0(iBytesTo32Bits);
            int iFe32_3 = Fe32_3(iBytesTo32Bits2);
            int[] iArr = this.gSubKeys;
            int i11 = iBytesTo32Bits4 ^ (((iFe32_3 * 2) + iFe32_0) + iArr[i9]);
            iBytesTo32Bits3 = ((iBytesTo32Bits3 >>> 31) | (iBytesTo32Bits3 << 1)) ^ ((iFe32_0 + iFe32_3) + iArr[i9 - 1]);
            iBytesTo32Bits4 = (i11 << 31) | (i11 >>> 1);
            int iFe32_02 = Fe32_0(iBytesTo32Bits3);
            int iFe32_32 = Fe32_3(iBytesTo32Bits4);
            int[] iArr2 = this.gSubKeys;
            int i12 = i9 - 3;
            int i13 = iBytesTo32Bits2 ^ (((iFe32_32 * 2) + iFe32_02) + iArr2[i9 - 2]);
            i9 -= 4;
            iBytesTo32Bits = ((iBytesTo32Bits >>> 31) | (iBytesTo32Bits << 1)) ^ ((iFe32_02 + iFe32_32) + iArr2[i12]);
            iBytesTo32Bits2 = (i13 << 31) | (i13 >>> 1);
        }
        Bits32ToBytes(this.gSubKeys[0] ^ iBytesTo32Bits3, bArr2, i8);
        Bits32ToBytes(iBytesTo32Bits4 ^ this.gSubKeys[1], bArr2, i8 + 4);
        Bits32ToBytes(this.gSubKeys[2] ^ iBytesTo32Bits, bArr2, i8 + 8);
        Bits32ToBytes(this.gSubKeys[3] ^ iBytesTo32Bits2, bArr2, i8 + 12);
    }

    private void encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesTo32Bits = BytesTo32Bits(bArr, i7) ^ this.gSubKeys[0];
        int iBytesTo32Bits2 = BytesTo32Bits(bArr, i7 + 4) ^ this.gSubKeys[1];
        int iBytesTo32Bits3 = BytesTo32Bits(bArr, i7 + 8) ^ this.gSubKeys[2];
        int iBytesTo32Bits4 = BytesTo32Bits(bArr, i7 + 12) ^ this.gSubKeys[3];
        int i9 = 8;
        for (int i10 = 0; i10 < 16; i10 += 2) {
            int iFe32_0 = Fe32_0(iBytesTo32Bits);
            int iFe32_3 = Fe32_3(iBytesTo32Bits2);
            int[] iArr = this.gSubKeys;
            int i11 = iBytesTo32Bits3 ^ ((iFe32_0 + iFe32_3) + iArr[i9]);
            iBytesTo32Bits3 = (i11 << 31) | (i11 >>> 1);
            iBytesTo32Bits4 = ((iBytesTo32Bits4 >>> 31) | (iBytesTo32Bits4 << 1)) ^ ((iFe32_0 + (iFe32_3 * 2)) + iArr[i9 + 1]);
            int iFe32_02 = Fe32_0(iBytesTo32Bits3);
            int iFe32_32 = Fe32_3(iBytesTo32Bits4);
            int[] iArr2 = this.gSubKeys;
            int i12 = i9 + 3;
            int i13 = iBytesTo32Bits ^ ((iFe32_02 + iFe32_32) + iArr2[i9 + 2]);
            iBytesTo32Bits = (i13 << 31) | (i13 >>> 1);
            i9 += 4;
            iBytesTo32Bits2 = ((iBytesTo32Bits2 >>> 31) | (iBytesTo32Bits2 << 1)) ^ ((iFe32_02 + (iFe32_32 * 2)) + iArr2[i12]);
        }
        Bits32ToBytes(this.gSubKeys[4] ^ iBytesTo32Bits3, bArr2, i8);
        Bits32ToBytes(iBytesTo32Bits4 ^ this.gSubKeys[5], bArr2, i8 + 4);
        Bits32ToBytes(this.gSubKeys[6] ^ iBytesTo32Bits, bArr2, i8 + 8);
        Bits32ToBytes(this.gSubKeys[7] ^ iBytesTo32Bits2, bArr2, i8 + 12);
    }

    private void setKey(byte[] bArr) {
        int iB0;
        int iB1;
        int iB2;
        int iB3;
        int iB22;
        int iB12;
        int iB02;
        int iB32;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.gSubKeys = new int[40];
        int i7 = this.k64Cnt;
        if (i7 < 1) {
            throw new IllegalArgumentException("Key size less than 64 bits");
        }
        if (i7 > 4) {
            throw new IllegalArgumentException("Key size larger than 256 bits");
        }
        for (int i8 = 0; i8 < this.k64Cnt; i8++) {
            int i9 = i8 * 8;
            iArr[i8] = BytesTo32Bits(bArr, i9);
            int iBytesTo32Bits = BytesTo32Bits(bArr, i9 + 4);
            iArr2[i8] = iBytesTo32Bits;
            iArr3[(this.k64Cnt - 1) - i8] = RS_MDS_Encode(iArr[i8], iBytesTo32Bits);
        }
        for (int i10 = 0; i10 < 20; i10++) {
            int i11 = SK_STEP * i10;
            int iF32 = F32(i11, iArr);
            int iF322 = F32(i11 + 16843009, iArr2);
            int i12 = (iF322 >>> 24) | (iF322 << 8);
            int i13 = iF32 + i12;
            int[] iArr4 = this.gSubKeys;
            int i14 = i10 * 2;
            iArr4[i14] = i13;
            int i15 = i13 + i12;
            iArr4[i14 + 1] = (i15 << 9) | (i15 >>> 23);
        }
        int i16 = iArr3[0];
        int i17 = iArr3[1];
        int i18 = 2;
        int i19 = iArr3[2];
        int i20 = iArr3[3];
        this.gSBox = new int[1024];
        int i21 = 0;
        while (i21 < 256) {
            int i22 = this.k64Cnt & 3;
            if (i22 != 0) {
                if (i22 == 1) {
                    int[] iArr5 = this.gSBox;
                    int i23 = i21 * 2;
                    int[] iArr6 = this.gMDS0;
                    byte[][] bArr2 = f154271P;
                    iArr5[i23] = iArr6[(bArr2[0][i21] & w0.f144910d) ^ b0(i16)];
                    this.gSBox[i23 + 1] = this.gMDS1[(bArr2[0][i21] & w0.f144910d) ^ b1(i16)];
                    this.gSBox[i23 + 512] = this.gMDS2[(bArr2[1][i21] & w0.f144910d) ^ b2(i16)];
                    this.gSBox[i23 + E.f19071j] = this.gMDS3[(bArr2[1][i21] & w0.f144910d) ^ b3(i16)];
                } else if (i22 == i18) {
                    iB32 = i21;
                    iB02 = iB32;
                    iB12 = iB02;
                    iB22 = iB12;
                    int[] iArr7 = this.gSBox;
                    int i24 = i21 * 2;
                    int[] iArr8 = this.gMDS0;
                    byte[][] bArr3 = f154271P;
                    byte[] bArr4 = bArr3[0];
                    iArr7[i24] = iArr8[(bArr4[(bArr4[iB02] & w0.f144910d) ^ b0(i17)] & w0.f144910d) ^ b0(i16)];
                    this.gSBox[i24 + 1] = this.gMDS1[(bArr3[0][(bArr3[1][iB12] & w0.f144910d) ^ b1(i17)] & w0.f144910d) ^ b1(i16)];
                    this.gSBox[i24 + 512] = this.gMDS2[(bArr3[1][(bArr3[0][iB22] & w0.f144910d) ^ b2(i17)] & w0.f144910d) ^ b2(i16)];
                    int[] iArr9 = this.gSBox;
                    int i25 = i24 + E.f19071j;
                    int[] iArr10 = this.gMDS3;
                    byte[] bArr5 = bArr3[1];
                    iArr9[i25] = iArr10[(bArr5[(bArr5[iB32] & w0.f144910d) ^ b3(i17)] & w0.f144910d) ^ b3(i16)];
                } else if (i22 == 3) {
                    iB3 = i21;
                    iB0 = iB3;
                    iB1 = iB0;
                    iB2 = iB1;
                }
                i21++;
                i18 = 2;
            } else {
                byte[][] bArr6 = f154271P;
                iB0 = (bArr6[1][i21] & w0.f144910d) ^ b0(i20);
                iB1 = (bArr6[0][i21] & w0.f144910d) ^ b1(i20);
                iB2 = (bArr6[0][i21] & w0.f144910d) ^ b2(i20);
                iB3 = (bArr6[1][i21] & w0.f144910d) ^ b3(i20);
            }
            byte[][] bArr7 = f154271P;
            iB02 = (bArr7[1][iB0] & w0.f144910d) ^ b0(i19);
            iB12 = (bArr7[1][iB1] & w0.f144910d) ^ b1(i19);
            iB22 = (bArr7[0][iB2] & w0.f144910d) ^ b2(i19);
            iB32 = (bArr7[0][iB3] & w0.f144910d) ^ b3(i19);
            int[] iArr72 = this.gSBox;
            int i242 = i21 * 2;
            int[] iArr82 = this.gMDS0;
            byte[][] bArr32 = f154271P;
            byte[] bArr42 = bArr32[0];
            iArr72[i242] = iArr82[(bArr42[(bArr42[iB02] & w0.f144910d) ^ b0(i17)] & w0.f144910d) ^ b0(i16)];
            this.gSBox[i242 + 1] = this.gMDS1[(bArr32[0][(bArr32[1][iB12] & w0.f144910d) ^ b1(i17)] & w0.f144910d) ^ b1(i16)];
            this.gSBox[i242 + 512] = this.gMDS2[(bArr32[1][(bArr32[0][iB22] & w0.f144910d) ^ b2(i17)] & w0.f144910d) ^ b2(i16)];
            int[] iArr92 = this.gSBox;
            int i252 = i242 + E.f19071j;
            int[] iArr102 = this.gMDS3;
            byte[] bArr52 = bArr32[1];
            iArr92[i252] = iArr102[(bArr52[(bArr52[iB32] & w0.f144910d) ^ b3(i17)] & w0.f144910d) ^ b3(i16)];
            i21++;
            i18 = 2;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Twofish";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("invalid parameter passed to Twofish init - " + cipherParameters.getClass().getName());
        }
        this.encrypting = z7;
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        this.workingKey = key;
        this.k64Cnt = key.length / 8;
        setKey(key);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (this.workingKey == null) {
            throw new IllegalStateException("Twofish not initialised");
        }
        if (i7 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.encrypting) {
            encryptBlock(bArr, i7, bArr2, i8);
            return 16;
        }
        decryptBlock(bArr, i7, bArr2, i8);
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
        byte[] bArr = this.workingKey;
        if (bArr != null) {
            setKey(bArr);
        }
    }
}
