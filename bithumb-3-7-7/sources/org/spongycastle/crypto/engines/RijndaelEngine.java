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

/* JADX INFO: loaded from: classes6.dex */
public class RijndaelEngine implements BlockCipher {
    private static final int MAXKC = 64;
    private static final int MAXROUNDS = 14;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private long f154258A0;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    private long f154259A1;

    /* JADX INFO: renamed from: A2, reason: collision with root package name */
    private long f154260A2;

    /* JADX INFO: renamed from: A3, reason: collision with root package name */
    private long f154261A3;
    private int BC;
    private long BC_MASK;
    private int ROUNDS;
    private int blockBits;
    private boolean forEncryption;
    private byte[] shifts0SC;
    private byte[] shifts1SC;
    private long[][] workingKey;
    private static final byte[] logtable = {0, 0, 25, 1, 50, 2, 26, -58, 75, -57, 27, 104, 51, -18, -33, 3, 100, 4, -32, 14, 52, -115, -127, -17, 76, 113, 8, -56, -8, 105, 28, -63, 125, -62, 29, -75, -7, -71, 39, 106, 77, -28, -90, 114, -102, -55, 9, 120, 101, 47, -118, 5, 33, 15, -31, 36, 18, -16, -126, 69, 53, -109, -38, -114, -106, -113, -37, -67, 54, -48, -50, -108, oms_ab.f122599f, 92, -46, -15, 64, 70, -125, 56, 102, -35, -3, oms_ab.f122604t, -65, 6, -117, 98, -77, 37, -30, -104, 34, -120, -111, 16, 126, 110, 72, -61, -93, -74, 30, 66, 58, 107, 40, 84, -6, -123, a.f140210i, -70, 43, 121, 10, 21, -101, -97, 94, -54, 78, -44, -84, -27, -13, 115, -89, 87, -81, 88, -88, 80, -12, -22, -42, 116, 79, -82, -23, -43, -25, -26, -83, -24, 44, -41, 117, 122, -21, oms_ab.f122602r, 11, -11, 89, -53, 95, -80, -100, -87, 81, oms_ab.f122607w, C7394o.f140445c, oms_ab.f122597c, -10, 111, oms_ab.f122609y, -60, 73, -20, -40, 67, 31, 45, -92, 118, 123, -73, -52, -69, 62, 90, -5, 96, -79, -122, 59, 82, -95, 108, -86, 85, 41, -99, -105, -78, -121, -112, 97, -66, -36, -4, PSSSigner.TRAILER_IMPLICIT, -107, -49, -51, 55, k0.f150821a, 91, -47, 83, 57, -124, 60, 65, -94, 109, 71, 20, 42, -98, 93, 86, -14, -45, -85, 68, 17, -110, -39, 35, 32, 46, -119, -76, 124, -72, 38, 119, -103, -29, -91, 103, 74, -19, -34, -59, oms_ab.f122601o, -2, oms_ab.f122600i, 13, 99, -116, C7394o.f140444b, -64, -9, 112, 7};
    private static final byte[] aLogtable = {0, 3, 5, 15, 17, 51, 85, -1, 26, 46, 114, -106, -95, -8, oms_ab.f122599f, 53, 95, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, oms_ab.f122601o, 83, -11, 4, oms_ab.f122597c, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, 59, 77, -41, 98, -90, -15, 8, oms_ab.f122600i, 40, 120, -120, -125, -98, -71, -48, 107, -67, -36, C7394o.f140445c, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, oms_ab.f122604t, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, 32, 96, oms_ab.f122607w, -5, oms_ab.f122602r, 58, 78, -46, 109, -73, -62, 93, -25, 50, 86, -6, 21, k0.f150821a, 65, -61, 94, -30, a.f140210i, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, PSSSigner.TRAILER_IMPLICIT, -33, 122, -114, -119, C7394o.f140444b, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, 33, 99, -91, -12, 7, 9, 27, 45, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, 14, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, oms_ab.f122609y, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1, 3, 5, 15, 17, 51, 85, -1, 26, 46, 114, -106, -95, -8, oms_ab.f122599f, 53, 95, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, oms_ab.f122601o, 83, -11, 4, oms_ab.f122597c, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, 59, 77, -41, 98, -90, -15, 8, oms_ab.f122600i, 40, 120, -120, -125, -98, -71, -48, 107, -67, -36, C7394o.f140445c, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, oms_ab.f122604t, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, 32, 96, oms_ab.f122607w, -5, oms_ab.f122602r, 58, 78, -46, 109, -73, -62, 93, -25, 50, 86, -6, 21, k0.f150821a, 65, -61, 94, -30, a.f140210i, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, PSSSigner.TRAILER_IMPLICIT, -33, 122, -114, -119, C7394o.f140444b, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, 33, 99, -91, -12, 7, 9, 27, 45, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, 14, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, oms_ab.f122609y, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1};

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final byte[] f154257S = {99, 124, 119, 123, -14, 107, 111, -59, oms_ab.f122604t, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, k0.f150821a, -9, -52, 52, -91, -27, -15, 113, -40, oms_ab.f122601o, 21, 4, -57, 35, -61, oms_ab.f122600i, -106, 5, -102, 7, 18, C7394o.f140444b, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, oms_ab.f122607w, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, C7394o.f140445c, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, PSSSigner.TRAILER_IMPLICIT, -74, -38, 33, 16, -1, -13, -46, -51, oms_ab.f122597c, oms_ab.f122599f, -20, 95, -105, 68, oms_ab.f122609y, -60, -89, 126, a.f140210i, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, oms_ab.f122602r};
    private static final byte[] Si = {82, 9, 106, -43, oms_ab.f122604t, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, a.f140210i, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, oms_ab.f122602r, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, k0.f150821a, 15, 2, -63, -81, -67, 3, 1, oms_ab.f122599f, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, oms_ab.f122600i, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, oms_ab.f122601o, -79, 18, 16, 89, 39, C7394o.f140444b, -20, 95, 96, 81, C7394o.f140445c, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, oms_ab.f122607w, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, oms_ab.f122609y, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, oms_ab.f122597c, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 125, o.f.f26872c, 239, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 145};
    static byte[][] shifts0 = {new byte[]{0, 8, 16, oms_ab.f122600i}, new byte[]{0, 8, 16, oms_ab.f122600i}, new byte[]{0, 8, 16, oms_ab.f122600i}, new byte[]{0, 8, 16, 32}, new byte[]{0, 8, oms_ab.f122600i, 32}};
    static byte[][] shifts1 = {new byte[]{0, oms_ab.f122600i, 16, 8}, new byte[]{0, 32, oms_ab.f122600i, 16}, new byte[]{0, 40, 32, oms_ab.f122600i}, new byte[]{0, oms_ab.f122604t, 40, oms_ab.f122600i}, new byte[]{0, 56, 40, 32}};

    public RijndaelEngine() {
        this(128);
    }

    private void InvMixColumn() {
        long jMul0xe = 0;
        long jMul0xe2 = 0;
        long jMul0xe3 = 0;
        long jMul0xe4 = 0;
        for (int i7 = 0; i7 < this.BC; i7 += 8) {
            int i8 = (int) ((this.f154258A0 >> i7) & 255);
            int i9 = (int) ((this.f154259A1 >> i7) & 255);
            int i10 = (int) ((this.f154260A2 >> i7) & 255);
            long j7 = jMul0xe4;
            int i11 = (int) ((this.f154261A3 >> i7) & 255);
            int i12 = -1;
            int i13 = i8 != 0 ? logtable[i8 & 255] & w0.f144910d : -1;
            int i14 = i9 != 0 ? logtable[i9 & 255] & w0.f144910d : -1;
            int i15 = i10 != 0 ? logtable[i10 & 255] & w0.f144910d : -1;
            if (i11 != 0) {
                i12 = logtable[i11 & 255] & w0.f144910d;
            }
            jMul0xe |= ((long) ((((mul0xe(i13) ^ mul0xb(i14)) ^ mul0xd(i15)) ^ mul0x9(i12)) & 255)) << i7;
            jMul0xe2 |= ((long) ((((mul0xe(i14) ^ mul0xb(i15)) ^ mul0xd(i12)) ^ mul0x9(i13)) & 255)) << i7;
            jMul0xe3 |= ((long) ((((mul0xe(i15) ^ mul0xb(i12)) ^ mul0xd(i13)) ^ mul0x9(i14)) & 255)) << i7;
            jMul0xe4 = j7 | (((long) ((((mul0xe(i12) ^ mul0xb(i13)) ^ mul0xd(i14)) ^ mul0x9(i15)) & 255)) << i7);
        }
        this.f154258A0 = jMul0xe;
        this.f154259A1 = jMul0xe2;
        this.f154260A2 = jMul0xe3;
        this.f154261A3 = jMul0xe4;
    }

    private void KeyAddition(long[] jArr) {
        this.f154258A0 ^= jArr[0];
        this.f154259A1 ^= jArr[1];
        this.f154260A2 ^= jArr[2];
        this.f154261A3 ^= jArr[3];
    }

    private void MixColumn() {
        long jMul0x2 = 0;
        long jMul0x22 = 0;
        long jMul0x23 = 0;
        long jMul0x24 = 0;
        for (int i7 = 0; i7 < this.BC; i7 += 8) {
            int i8 = (int) ((this.f154258A0 >> i7) & 255);
            int i9 = (int) ((this.f154259A1 >> i7) & 255);
            int i10 = (int) ((this.f154260A2 >> i7) & 255);
            int i11 = (int) ((this.f154261A3 >> i7) & 255);
            jMul0x2 |= ((long) ((((mul0x2(i8) ^ mul0x3(i9)) ^ i10) ^ i11) & 255)) << i7;
            jMul0x22 |= ((long) ((((mul0x2(i9) ^ mul0x3(i10)) ^ i11) ^ i8) & 255)) << i7;
            jMul0x23 |= ((long) ((((mul0x2(i10) ^ mul0x3(i11)) ^ i8) ^ i9) & 255)) << i7;
            jMul0x24 |= ((long) ((((mul0x2(i11) ^ mul0x3(i8)) ^ i9) ^ i10) & 255)) << i7;
        }
        this.f154258A0 = jMul0x2;
        this.f154259A1 = jMul0x22;
        this.f154260A2 = jMul0x23;
        this.f154261A3 = jMul0x24;
    }

    private void ShiftRow(byte[] bArr) {
        this.f154259A1 = shift(this.f154259A1, bArr[1]);
        this.f154260A2 = shift(this.f154260A2, bArr[2]);
        this.f154261A3 = shift(this.f154261A3, bArr[3]);
    }

    private void Substitution(byte[] bArr) {
        this.f154258A0 = applyS(this.f154258A0, bArr);
        this.f154259A1 = applyS(this.f154259A1, bArr);
        this.f154260A2 = applyS(this.f154260A2, bArr);
        this.f154261A3 = applyS(this.f154261A3, bArr);
    }

    private long applyS(long j7, byte[] bArr) {
        long j8 = 0;
        for (int i7 = 0; i7 < this.BC; i7 += 8) {
            j8 |= ((long) (bArr[(int) ((j7 >> i7) & 255)] & w0.f144910d)) << i7;
        }
        return j8;
    }

    private void decryptBlock(long[][] jArr) {
        KeyAddition(jArr[this.ROUNDS]);
        Substitution(Si);
        ShiftRow(this.shifts1SC);
        for (int i7 = this.ROUNDS - 1; i7 > 0; i7--) {
            KeyAddition(jArr[i7]);
            InvMixColumn();
            Substitution(Si);
            ShiftRow(this.shifts1SC);
        }
        KeyAddition(jArr[0]);
    }

    private void encryptBlock(long[][] jArr) {
        KeyAddition(jArr[0]);
        for (int i7 = 1; i7 < this.ROUNDS; i7++) {
            Substitution(f154257S);
            ShiftRow(this.shifts0SC);
            MixColumn();
            KeyAddition(jArr[i7]);
        }
        Substitution(f154257S);
        ShiftRow(this.shifts0SC);
        KeyAddition(jArr[this.ROUNDS]);
    }

    private long[][] generateWorkingKey(byte[] bArr) {
        int i7;
        int i8 = 8;
        int length = bArr.length * 8;
        int i9 = 1;
        int i10 = 4;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 64);
        long[][] jArr = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 15, 4);
        if (length == 128) {
            i7 = 4;
        } else if (length == 160) {
            i7 = 5;
        } else if (length == 192) {
            i7 = 6;
        } else if (length == 224) {
            i7 = 7;
        } else {
            if (length != 256) {
                throw new IllegalArgumentException("Key length not 128/160/192/224/256 bits.");
            }
            i7 = 8;
        }
        if (length >= this.blockBits) {
            this.ROUNDS = i7 + 6;
        } else {
            this.ROUNDS = (this.BC / 8) + 6;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr.length) {
            bArr2[i11 % 4][i11 / 4] = bArr[i12];
            i11++;
            i12++;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < i7 && i14 < (this.ROUNDS + 1) * (this.BC / 8)) {
            int i15 = 0;
            while (i15 < i10) {
                int i16 = this.BC;
                long[] jArr2 = jArr[i14 / (i16 / 8)];
                jArr2[i15] = (((long) (bArr2[i15][i13] & w0.f144910d)) << ((i14 * 8) % i16)) | jArr2[i15];
                i15++;
                i10 = 4;
            }
            i13++;
            i14++;
            i10 = 4;
        }
        int i17 = 0;
        while (i14 < (this.ROUNDS + i9) * (this.BC / i8)) {
            int i18 = 0;
            for (int i19 = 4; i18 < i19; i19 = 4) {
                byte[] bArr3 = bArr2[i18];
                i18++;
                bArr3[0] = (byte) (f154257S[bArr2[i18 % 4][i7 - 1] & w0.f144910d] ^ bArr3[0]);
            }
            byte[] bArr4 = bArr2[0];
            int i20 = i17 + 1;
            bArr4[0] = (byte) (rcon[i17] ^ bArr4[0]);
            if (i7 <= 6) {
                for (int i21 = 1; i21 < i7; i21++) {
                    int i22 = 0;
                    for (int i23 = 4; i22 < i23; i23 = 4) {
                        byte[] bArr5 = bArr2[i22];
                        bArr5[i21] = (byte) (bArr5[i21] ^ bArr5[i21 - 1]);
                        i22++;
                    }
                }
            } else {
                int i24 = 4;
                int i25 = 1;
                while (i25 < i24) {
                    int i26 = 0;
                    while (i26 < i24) {
                        byte[] bArr6 = bArr2[i26];
                        bArr6[i25] = (byte) (bArr6[i25] ^ bArr6[i25 - 1]);
                        i26++;
                        i24 = 4;
                    }
                    i25++;
                    i24 = 4;
                }
                for (int i27 = 0; i27 < i24; i27++) {
                    byte[] bArr7 = bArr2[i27];
                    bArr7[i24] = (byte) (bArr7[i24] ^ f154257S[bArr7[3] & w0.f144910d]);
                }
                int i28 = 5;
                while (i28 < i7) {
                    int i29 = 0;
                    while (i29 < i24) {
                        byte[] bArr8 = bArr2[i29];
                        bArr8[i28] = (byte) (bArr8[i28] ^ bArr8[i28 - 1]);
                        i29++;
                        i24 = 4;
                    }
                    i28++;
                    i24 = 4;
                }
            }
            int i30 = 0;
            while (i30 < i7 && i14 < (this.ROUNDS + i9) * (this.BC / i8)) {
                for (int i31 = 0; i31 < 4; i31++) {
                    int i32 = this.BC;
                    long[] jArr3 = jArr[i14 / (i32 / 8)];
                    jArr3[i31] = (((long) (bArr2[i31][i30] & w0.f144910d)) << ((i14 * 8) % i32)) | jArr3[i31];
                }
                i30++;
                i14++;
                i8 = 8;
                i9 = 1;
            }
            i17 = i20;
            i8 = 8;
            i9 = 1;
        }
        return jArr;
    }

    private byte mul0x2(int i7) {
        if (i7 != 0) {
            return aLogtable[(logtable[i7] & w0.f144910d) + 25];
        }
        return (byte) 0;
    }

    private byte mul0x3(int i7) {
        if (i7 != 0) {
            return aLogtable[(logtable[i7] & w0.f144910d) + 1];
        }
        return (byte) 0;
    }

    private byte mul0x9(int i7) {
        if (i7 >= 0) {
            return aLogtable[i7 + 199];
        }
        return (byte) 0;
    }

    private byte mul0xb(int i7) {
        if (i7 >= 0) {
            return aLogtable[i7 + 104];
        }
        return (byte) 0;
    }

    private byte mul0xd(int i7) {
        if (i7 >= 0) {
            return aLogtable[i7 + 238];
        }
        return (byte) 0;
    }

    private byte mul0xe(int i7) {
        if (i7 >= 0) {
            return aLogtable[i7 + 223];
        }
        return (byte) 0;
    }

    private void packBlock(byte[] bArr, int i7) {
        for (int i8 = 0; i8 != this.BC; i8 += 8) {
            bArr[i7] = (byte) (this.f154258A0 >> i8);
            bArr[i7 + 1] = (byte) (this.f154259A1 >> i8);
            int i9 = i7 + 3;
            bArr[i7 + 2] = (byte) (this.f154260A2 >> i8);
            i7 += 4;
            bArr[i9] = (byte) (this.f154261A3 >> i8);
        }
    }

    private long shift(long j7, int i7) {
        return ((j7 << (this.BC - i7)) | (j7 >>> i7)) & this.BC_MASK;
    }

    private void unpackBlock(byte[] bArr, int i7) {
        this.f154258A0 = bArr[i7] & w0.f144910d;
        this.f154259A1 = bArr[i7 + 1] & w0.f144910d;
        int i8 = i7 + 3;
        this.f154260A2 = bArr[i7 + 2] & w0.f144910d;
        int i9 = i7 + 4;
        this.f154261A3 = bArr[i8] & w0.f144910d;
        for (int i10 = 8; i10 != this.BC; i10 += 8) {
            this.f154258A0 |= ((long) (bArr[i9] & w0.f144910d)) << i10;
            this.f154259A1 |= ((long) (bArr[i9 + 1] & w0.f144910d)) << i10;
            int i11 = i9 + 3;
            this.f154260A2 |= ((long) (bArr[i9 + 2] & w0.f144910d)) << i10;
            i9 += 4;
            this.f154261A3 |= ((long) (bArr[i11] & w0.f144910d)) << i10;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Rijndael";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.BC / 2;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey());
            this.forEncryption = z7;
        } else {
            throw new IllegalArgumentException("invalid parameter passed to Rijndael init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (this.workingKey == null) {
            throw new IllegalStateException("Rijndael engine not initialised");
        }
        int i9 = this.BC;
        if ((i9 / 2) + i7 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if ((i9 / 2) + i8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.forEncryption) {
            unpackBlock(bArr, i7);
            encryptBlock(this.workingKey);
            packBlock(bArr2, i8);
        } else {
            unpackBlock(bArr, i7);
            decryptBlock(this.workingKey);
            packBlock(bArr2, i8);
        }
        return this.BC / 2;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }

    public RijndaelEngine(int i7) {
        if (i7 == 128) {
            this.BC = 32;
            this.BC_MASK = 4294967295L;
            this.shifts0SC = shifts0[0];
            this.shifts1SC = shifts1[0];
        } else if (i7 == 160) {
            this.BC = 40;
            this.BC_MASK = 1099511627775L;
            this.shifts0SC = shifts0[1];
            this.shifts1SC = shifts1[1];
        } else if (i7 == 192) {
            this.BC = 48;
            this.BC_MASK = 281474976710655L;
            this.shifts0SC = shifts0[2];
            this.shifts1SC = shifts1[2];
        } else if (i7 == 224) {
            this.BC = 56;
            this.BC_MASK = 72057594037927935L;
            this.shifts0SC = shifts0[3];
            this.shifts1SC = shifts1[3];
        } else {
            if (i7 != 256) {
                throw new IllegalArgumentException("unknown blocksize to Rijndael");
            }
            this.BC = 64;
            this.BC_MASK = -1L;
            this.shifts0SC = shifts0[4];
            this.shifts1SC = shifts1[4];
        }
        this.blockBits = i7;
    }
}
