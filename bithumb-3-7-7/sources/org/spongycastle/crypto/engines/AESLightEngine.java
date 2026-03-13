package org.spongycastle.crypto.engines;

import androidx.recyclerview.widget.o;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.lang.reflect.Array;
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
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private static final int f154223m1 = -2139062144;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private static final int f154224m2 = 2139062143;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final int f154225m3 = 27;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final int f154226m4 = -1061109568;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private static final int f154227m5 = 1061109567;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f154228C0;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private int f154229C1;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    private int f154230C2;

    /* JADX INFO: renamed from: C3, reason: collision with root package name */
    private int f154231C3;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final byte[] f154222S = {99, 124, 119, 123, -14, 107, 111, -59, oms_ab.f122604t, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, k0.f150821a, -9, -52, 52, -91, -27, -15, 113, -40, oms_ab.f122601o, 21, 4, -57, 35, -61, oms_ab.f122600i, -106, 5, -102, 7, 18, C7394o.f140444b, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, oms_ab.f122607w, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, C7394o.f140445c, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, PSSSigner.TRAILER_IMPLICIT, -74, -38, 33, 16, -1, -13, -46, -51, oms_ab.f122597c, oms_ab.f122599f, -20, 95, -105, 68, oms_ab.f122609y, -60, -89, 126, a.f140210i, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, oms_ab.f122602r};
    private static final byte[] Si = {82, 9, 106, -43, oms_ab.f122604t, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, a.f140210i, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, oms_ab.f122602r, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, k0.f150821a, 15, 2, -63, -81, -67, 3, 1, oms_ab.f122599f, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, oms_ab.f122600i, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, oms_ab.f122601o, -79, 18, 16, 89, 39, C7394o.f140444b, -20, 95, 96, 81, C7394o.f140445c, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, oms_ab.f122607w, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, oms_ab.f122609y, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, oms_ab.f122597c, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 125, o.f.f26872c, 239, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 145};

    private static int FFmulX(int i7) {
        return (((i7 & f154223m1) >>> 7) * 27) ^ ((f154224m2 & i7) << 1);
    }

    private static int FFmulX2(int i7) {
        int i8 = (f154227m5 & i7) << 2;
        int i9 = i7 & f154226m4;
        int i10 = i9 ^ (i9 >>> 1);
        return (i10 >>> 5) ^ (i8 ^ (i10 >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i7 = this.f154228C0;
        int i8 = this.ROUNDS;
        int[] iArr2 = iArr[i8];
        int i9 = i7 ^ iArr2[0];
        int i10 = this.f154229C1 ^ iArr2[1];
        int i11 = this.f154230C2 ^ iArr2[2];
        int i12 = i8 - 1;
        int iInv_mcol = iArr2[3] ^ this.f154231C3;
        while (i12 > 1) {
            byte[] bArr = Si;
            int iInv_mcol2 = inv_mcol((((bArr[i9 & 255] & w0.f144910d) ^ ((bArr[(iInv_mcol >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i11 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i10 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][0];
            int iInv_mcol3 = inv_mcol((((bArr[i10 & 255] & w0.f144910d) ^ ((bArr[(i9 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iInv_mcol >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i11 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][1];
            int iInv_mcol4 = inv_mcol((((bArr[i11 & 255] & w0.f144910d) ^ ((bArr[(i10 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i9 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iInv_mcol >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][2];
            int iInv_mcol5 = inv_mcol((bArr[(i9 >> 24) & 255] << oms_ab.f122600i) ^ (((bArr[iInv_mcol & 255] & w0.f144910d) ^ ((bArr[(i11 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i10 >> 16) & 255] & w0.f144910d) << 16)));
            int i13 = i12 - 1;
            int i14 = iInv_mcol5 ^ iArr[i12][3];
            int iInv_mcol6 = inv_mcol((((bArr[iInv_mcol2 & 255] & w0.f144910d) ^ ((bArr[(i14 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iInv_mcol4 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iInv_mcol3 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i13][0];
            int iInv_mcol7 = inv_mcol((((bArr[iInv_mcol3 & 255] & w0.f144910d) ^ ((bArr[(iInv_mcol2 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i14 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iInv_mcol4 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i13][1];
            int iInv_mcol8 = inv_mcol((((bArr[iInv_mcol4 & 255] & w0.f144910d) ^ ((bArr[(iInv_mcol3 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iInv_mcol2 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i14 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i13][2];
            i12 -= 2;
            iInv_mcol = iArr[i13][3] ^ inv_mcol((((bArr[i14 & 255] & w0.f144910d) ^ ((bArr[(iInv_mcol4 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iInv_mcol3 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iInv_mcol2 >> 24) & 255] << oms_ab.f122600i));
            i9 = iInv_mcol6;
            i10 = iInv_mcol7;
            i11 = iInv_mcol8;
        }
        byte[] bArr2 = Si;
        int iInv_mcol9 = inv_mcol((((bArr2[i9 & 255] & w0.f144910d) ^ ((bArr2[(iInv_mcol >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(i11 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(i10 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][0];
        int iInv_mcol10 = inv_mcol((((bArr2[i10 & 255] & w0.f144910d) ^ ((bArr2[(i9 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iInv_mcol >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(i11 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][1];
        int iInv_mcol11 = inv_mcol((((bArr2[i11 & 255] & w0.f144910d) ^ ((bArr2[(i10 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(i9 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iInv_mcol >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][2];
        int iInv_mcol12 = inv_mcol((bArr2[(i9 >> 24) & 255] << oms_ab.f122600i) ^ (((bArr2[iInv_mcol & 255] & w0.f144910d) ^ ((bArr2[(i11 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(i10 >> 16) & 255] & w0.f144910d) << 16))) ^ iArr[i12][3];
        int i15 = (((bArr2[iInv_mcol9 & 255] & w0.f144910d) ^ ((bArr2[(iInv_mcol12 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iInv_mcol11 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iInv_mcol10 >> 24) & 255] << oms_ab.f122600i);
        int[] iArr3 = iArr[0];
        this.f154228C0 = i15 ^ iArr3[0];
        this.f154229C1 = ((((bArr2[iInv_mcol10 & 255] & w0.f144910d) ^ ((bArr2[(iInv_mcol9 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iInv_mcol12 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iInv_mcol11 >> 24) & 255] << oms_ab.f122600i)) ^ iArr3[1];
        this.f154230C2 = ((((bArr2[iInv_mcol11 & 255] & w0.f144910d) ^ ((bArr2[(iInv_mcol10 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iInv_mcol9 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iInv_mcol12 >> 24) & 255] << oms_ab.f122600i)) ^ iArr3[2];
        this.f154231C3 = ((((bArr2[iInv_mcol12 & 255] & w0.f144910d) ^ ((bArr2[(iInv_mcol11 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iInv_mcol10 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iInv_mcol9 >> 24) & 255] << oms_ab.f122600i)) ^ iArr3[3];
    }

    private void encryptBlock(int[][] iArr) {
        int i7 = this.f154228C0;
        int[] iArr2 = iArr[0];
        int i8 = i7 ^ iArr2[0];
        int i9 = this.f154229C1 ^ iArr2[1];
        int i10 = this.f154230C2 ^ iArr2[2];
        int iMcol = iArr2[3] ^ this.f154231C3;
        int i11 = 1;
        while (i11 < this.ROUNDS - 1) {
            byte[] bArr = f154222S;
            int iMcol2 = mcol((((bArr[i8 & 255] & w0.f144910d) ^ ((bArr[(i9 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i10 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iMcol >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][0];
            int iMcol3 = mcol((((bArr[i9 & 255] & w0.f144910d) ^ ((bArr[(i10 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iMcol >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i8 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][1];
            int iMcol4 = mcol((((bArr[i10 & 255] & w0.f144910d) ^ ((bArr[(iMcol >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i8 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i9 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][2];
            int iMcol5 = mcol(((((bArr[(i8 >> 8) & 255] & w0.f144910d) << 8) ^ (bArr[iMcol & 255] & w0.f144910d)) ^ ((bArr[(i9 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i10 >> 24) & 255] << oms_ab.f122600i));
            int i12 = i11 + 1;
            int i13 = iMcol5 ^ iArr[i11][3];
            int iMcol6 = mcol((((bArr[iMcol2 & 255] & w0.f144910d) ^ ((bArr[(iMcol3 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iMcol4 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(i13 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][0];
            int iMcol7 = mcol((((bArr[iMcol3 & 255] & w0.f144910d) ^ ((bArr[(iMcol4 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(i13 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iMcol2 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][1];
            int iMcol8 = mcol((((bArr[iMcol4 & 255] & w0.f144910d) ^ ((bArr[(i13 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iMcol2 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iMcol3 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i12][2];
            i11 += 2;
            iMcol = iArr[i12][3] ^ mcol((((bArr[i13 & 255] & w0.f144910d) ^ ((bArr[(iMcol2 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr[(iMcol3 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr[(iMcol4 >> 24) & 255] << oms_ab.f122600i));
            i8 = iMcol6;
            i9 = iMcol7;
            i10 = iMcol8;
        }
        byte[] bArr2 = f154222S;
        int iMcol9 = mcol((((bArr2[i8 & 255] & w0.f144910d) ^ ((bArr2[(i9 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(i10 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iMcol >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][0];
        int iMcol10 = mcol((((bArr2[i9 & 255] & w0.f144910d) ^ ((bArr2[(i10 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iMcol >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(i8 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][1];
        int iMcol11 = mcol((((bArr2[i10 & 255] & w0.f144910d) ^ ((bArr2[(iMcol >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(i8 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(i9 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][2];
        int iMcol12 = mcol(((((bArr2[(i8 >> 8) & 255] & w0.f144910d) << 8) ^ (bArr2[iMcol & 255] & w0.f144910d)) ^ ((bArr2[(i9 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(i10 >> 24) & 255] << oms_ab.f122600i)) ^ iArr[i11][3];
        int i14 = (((bArr2[iMcol9 & 255] & w0.f144910d) ^ ((bArr2[(iMcol10 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iMcol11 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iMcol12 >> 24) & 255] << oms_ab.f122600i);
        int[] iArr3 = iArr[i11 + 1];
        this.f154228C0 = iArr3[0] ^ i14;
        this.f154229C1 = ((((bArr2[iMcol10 & 255] & w0.f144910d) ^ ((bArr2[(iMcol11 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iMcol12 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iMcol9 >> 24) & 255] << oms_ab.f122600i)) ^ iArr3[1];
        this.f154230C2 = ((((bArr2[iMcol11 & 255] & w0.f144910d) ^ ((bArr2[(iMcol12 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iMcol9 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iMcol10 >> 24) & 255] << oms_ab.f122600i)) ^ iArr3[2];
        this.f154231C3 = ((((bArr2[iMcol12 & 255] & w0.f144910d) ^ ((bArr2[(iMcol9 >> 8) & 255] & w0.f144910d) << 8)) ^ ((bArr2[(iMcol10 >> 16) & 255] & w0.f144910d) << 16)) ^ (bArr2[(iMcol11 >> 24) & 255] << oms_ab.f122600i)) ^ iArr3[3];
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z7) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i7 = length >> 2;
        this.ROUNDS = i7 + 6;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7 + 7, 4);
        if (i7 == 4) {
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt;
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt2;
            int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt3;
            int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt4;
            for (int i8 = 1; i8 <= 10; i8++) {
                iLittleEndianToInt ^= subWord(shift(iLittleEndianToInt4, 8)) ^ rcon[i8 - 1];
                int[] iArr2 = iArr[i8];
                iArr2[0] = iLittleEndianToInt;
                iLittleEndianToInt2 ^= iLittleEndianToInt;
                iArr2[1] = iLittleEndianToInt2;
                iLittleEndianToInt3 ^= iLittleEndianToInt2;
                iArr2[2] = iLittleEndianToInt3;
                iLittleEndianToInt4 ^= iLittleEndianToInt3;
                iArr2[3] = iLittleEndianToInt4;
            }
        } else if (i7 == 6) {
            int iLittleEndianToInt5 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt5;
            int iLittleEndianToInt6 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt6;
            int iLittleEndianToInt7 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt7;
            int iLittleEndianToInt8 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt8;
            int iLittleEndianToInt9 = Pack.littleEndianToInt(bArr, 16);
            iArr[1][0] = iLittleEndianToInt9;
            int iLittleEndianToInt10 = Pack.littleEndianToInt(bArr, 20);
            iArr[1][1] = iLittleEndianToInt10;
            int iSubWord = iLittleEndianToInt5 ^ (subWord(shift(iLittleEndianToInt10, 8)) ^ 1);
            int[] iArr3 = iArr[1];
            iArr3[2] = iSubWord;
            int i9 = iLittleEndianToInt6 ^ iSubWord;
            iArr3[3] = i9;
            int i10 = iLittleEndianToInt7 ^ i9;
            int[] iArr4 = iArr[2];
            iArr4[0] = i10;
            int i11 = iLittleEndianToInt8 ^ i10;
            iArr4[1] = i11;
            int i12 = iLittleEndianToInt9 ^ i11;
            iArr4[2] = i12;
            int i13 = iLittleEndianToInt10 ^ i12;
            iArr4[3] = i13;
            int i14 = 2;
            for (int i15 = 3; i15 < 12; i15 += 3) {
                int iSubWord2 = iSubWord ^ (subWord(shift(i13, 8)) ^ i14);
                int[] iArr5 = iArr[i15];
                iArr5[0] = iSubWord2;
                int i16 = i9 ^ iSubWord2;
                iArr5[1] = i16;
                int i17 = i10 ^ i16;
                iArr5[2] = i17;
                int i18 = i11 ^ i17;
                iArr5[3] = i18;
                int i19 = i12 ^ i18;
                int i20 = i15 + 1;
                int[] iArr6 = iArr[i20];
                iArr6[0] = i19;
                int i21 = i13 ^ i19;
                iArr6[1] = i21;
                int iSubWord3 = subWord(shift(i21, 8)) ^ (i14 << 1);
                i14 <<= 2;
                iSubWord = iSubWord2 ^ iSubWord3;
                int[] iArr7 = iArr[i20];
                iArr7[2] = iSubWord;
                i9 = i16 ^ iSubWord;
                iArr7[3] = i9;
                i10 = i17 ^ i9;
                int[] iArr8 = iArr[i15 + 2];
                iArr8[0] = i10;
                i11 = i18 ^ i10;
                iArr8[1] = i11;
                i12 = i19 ^ i11;
                iArr8[2] = i12;
                i13 = i21 ^ i12;
                iArr8[3] = i13;
            }
            int iSubWord4 = (subWord(shift(i13, 8)) ^ i14) ^ iSubWord;
            int[] iArr9 = iArr[12];
            iArr9[0] = iSubWord4;
            int i22 = iSubWord4 ^ i9;
            iArr9[1] = i22;
            int i23 = i22 ^ i10;
            iArr9[2] = i23;
            iArr9[3] = i23 ^ i11;
        } else {
            if (i7 != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iLittleEndianToInt11 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt11;
            int iLittleEndianToInt12 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt12;
            int iLittleEndianToInt13 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt13;
            int iLittleEndianToInt14 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt14;
            int iLittleEndianToInt15 = Pack.littleEndianToInt(bArr, 16);
            iArr[1][0] = iLittleEndianToInt15;
            int iLittleEndianToInt16 = Pack.littleEndianToInt(bArr, 20);
            iArr[1][1] = iLittleEndianToInt16;
            int iLittleEndianToInt17 = Pack.littleEndianToInt(bArr, 24);
            iArr[1][2] = iLittleEndianToInt17;
            int iLittleEndianToInt18 = Pack.littleEndianToInt(bArr, 28);
            iArr[1][3] = iLittleEndianToInt18;
            int i24 = 1;
            for (int i25 = 2; i25 < 14; i25 += 2) {
                int iSubWord5 = subWord(shift(iLittleEndianToInt18, 8)) ^ i24;
                i24 <<= 1;
                iLittleEndianToInt11 ^= iSubWord5;
                int[] iArr10 = iArr[i25];
                iArr10[0] = iLittleEndianToInt11;
                iLittleEndianToInt12 ^= iLittleEndianToInt11;
                iArr10[1] = iLittleEndianToInt12;
                iLittleEndianToInt13 ^= iLittleEndianToInt12;
                iArr10[2] = iLittleEndianToInt13;
                iLittleEndianToInt14 ^= iLittleEndianToInt13;
                iArr10[3] = iLittleEndianToInt14;
                iLittleEndianToInt15 ^= subWord(iLittleEndianToInt14);
                int[] iArr11 = iArr[i25 + 1];
                iArr11[0] = iLittleEndianToInt15;
                iLittleEndianToInt16 ^= iLittleEndianToInt15;
                iArr11[1] = iLittleEndianToInt16;
                iLittleEndianToInt17 ^= iLittleEndianToInt16;
                iArr11[2] = iLittleEndianToInt17;
                iLittleEndianToInt18 ^= iLittleEndianToInt17;
                iArr11[3] = iLittleEndianToInt18;
            }
            int iSubWord6 = (subWord(shift(iLittleEndianToInt18, 8)) ^ i24) ^ iLittleEndianToInt11;
            int[] iArr12 = iArr[14];
            iArr12[0] = iSubWord6;
            int i26 = iSubWord6 ^ iLittleEndianToInt12;
            iArr12[1] = i26;
            int i27 = i26 ^ iLittleEndianToInt13;
            iArr12[2] = i27;
            iArr12[3] = i27 ^ iLittleEndianToInt14;
        }
        if (!z7) {
            for (int i28 = 1; i28 < this.ROUNDS; i28++) {
                for (int i29 = 0; i29 < 4; i29++) {
                    int[] iArr13 = iArr[i28];
                    iArr13[i29] = inv_mcol(iArr13[i29]);
                }
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i7) {
        int iShift = shift(i7, 8) ^ i7;
        int iFFmulX = i7 ^ FFmulX(iShift);
        int iFFmulX2 = iShift ^ FFmulX2(iFFmulX);
        return iFFmulX ^ (iFFmulX2 ^ shift(iFFmulX2, 16));
    }

    private static int mcol(int i7) {
        int iShift = shift(i7, 8);
        int i8 = i7 ^ iShift;
        return FFmulX(i8) ^ (iShift ^ shift(i8, 16));
    }

    private void packBlock(byte[] bArr, int i7) {
        int i8 = this.f154228C0;
        bArr[i7] = (byte) i8;
        bArr[i7 + 1] = (byte) (i8 >> 8);
        bArr[i7 + 2] = (byte) (i8 >> 16);
        bArr[i7 + 3] = (byte) (i8 >> 24);
        int i9 = this.f154229C1;
        bArr[i7 + 4] = (byte) i9;
        bArr[i7 + 5] = (byte) (i9 >> 8);
        bArr[i7 + 6] = (byte) (i9 >> 16);
        bArr[i7 + 7] = (byte) (i9 >> 24);
        int i10 = this.f154230C2;
        bArr[i7 + 8] = (byte) i10;
        bArr[i7 + 9] = (byte) (i10 >> 8);
        bArr[i7 + 10] = (byte) (i10 >> 16);
        bArr[i7 + 11] = (byte) (i10 >> 24);
        int i11 = this.f154231C3;
        bArr[i7 + 12] = (byte) i11;
        bArr[i7 + 13] = (byte) (i11 >> 8);
        bArr[i7 + 14] = (byte) (i11 >> 16);
        bArr[i7 + 15] = (byte) (i11 >> 24);
    }

    private static int shift(int i7, int i8) {
        return (i7 << (-i8)) | (i7 >>> i8);
    }

    private static int subWord(int i7) {
        byte[] bArr = f154222S;
        return (bArr[(i7 >> 24) & 255] << oms_ab.f122600i) | (bArr[i7 & 255] & w0.f144910d) | ((bArr[(i7 >> 8) & 255] & w0.f144910d) << 8) | ((bArr[(i7 >> 16) & 255] & w0.f144910d) << 16);
    }

    private void unpackBlock(byte[] bArr, int i7) {
        this.f154228C0 = ((bArr[i7 + 1] & w0.f144910d) << 8) | (bArr[i7] & w0.f144910d) | ((bArr[i7 + 2] & w0.f144910d) << 16) | (bArr[i7 + 3] << oms_ab.f122600i);
        this.f154229C1 = ((bArr[i7 + 5] & w0.f144910d) << 8) | (bArr[i7 + 4] & w0.f144910d) | ((bArr[i7 + 6] & w0.f144910d) << 16) | (bArr[i7 + 7] << oms_ab.f122600i);
        this.f154230C2 = ((bArr[i7 + 9] & w0.f144910d) << 8) | (bArr[i7 + 8] & w0.f144910d) | ((bArr[i7 + 10] & w0.f144910d) << 16) | (bArr[i7 + 11] << oms_ab.f122600i);
        int i8 = ((bArr[i7 + 13] & w0.f144910d) << 8) | (bArr[i7 + 12] & w0.f144910d);
        this.f154231C3 = (bArr[i7 + 15] << oms_ab.f122600i) | i8 | ((bArr[i7 + 14] & w0.f144910d) << 16);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "AES";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z7);
            this.forEncryption = z7;
        } else {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (this.WorkingKey == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        if (i7 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.forEncryption) {
            unpackBlock(bArr, i7);
            encryptBlock(this.WorkingKey);
            packBlock(bArr2, i8);
            return 16;
        }
        unpackBlock(bArr, i7);
        decryptBlock(this.WorkingKey);
        packBlock(bArr2, i8);
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
