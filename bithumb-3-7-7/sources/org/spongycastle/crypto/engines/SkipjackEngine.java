package org.spongycastle.crypto.engines;

import com.raon.fido.uaf.exception.ErrorCode;
import com.raonsecure.common.error.OPResultCode;
import com.raonsecure.oms.asm.command.StatusCode;
import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.tls.AlertDescription;

/* JADX INFO: loaded from: classes6.dex */
public class SkipjackEngine implements BlockCipher {
    static final int BLOCK_SIZE = 8;
    static short[] ftable = {163, 215, 9, 131, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyNotFoundPrivateKey, 72, StatusCode.UAF_ASM_Status_Custom_KeystoreInvalidKey, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyGenFail, 179, 33, 21, 120, 153, 177, 175, StatusCode.UAF_ASM_Status_Custom_KeystoreUnrecoverableKey, 231, 45, 77, 138, 206, 76, 202, 46, 82, 149, 217, 30, 78, 56, 68, 40, 10, 223, 2, 160, 23, 241, 96, OPResultCode.UNKNOWN_SVC_ID, 18, 183, 122, 195, 233, StatusCode.UAF_ASM_Status_Custom_KeystoreException, 61, 83, 150, 132, OPResultCode.NO_EXCT_POLICY, 186, ErrorCode.UAF_ASM_STATUS_ERROR_LICENSE, 99, 154, 25, 124, 174, 229, StatusCode.UAF_ASM_Status_Custom_KeystoreNoSuchAlgorithm, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyPermanentlyInvalidated, 22, OPResultCode.NO_TIMEOUT_POLICY, 162, 57, 182, 123, 15, 193, 147, 129, 27, StatusCode.UAF_ASM_Status_Custom_KeystoreSignatureException, 180, 26, 234, 208, 145, 47, 184, 85, 185, 218, 133, 63, 65, 191, 224, 90, 88, 128, 95, OPResultCode.NO_TR_ID, 11, 216, 144, 53, 213, 192, 167, 51, 6, OPResultCode.NOT_REGISTERED, OPResultCode.NO_SVC_POLICY, 69, 0, 148, 86, 109, 152, 155, 118, 151, StatusCode.UAF_ASM_Status_Custom_LicensRerror, 178, 194, 176, StatusCode.UAF_ASM_Status_Custom_TryOvered, 219, 32, 225, 235, 214, 228, 221, 71, 74, 29, 66, 237, 158, AlertDescription.unsupported_extension, 73, 60, 205, 67, 39, 210, 7, 212, 222, 199, OPResultCode.UNKNOWN_SITE_ID, 24, 137, 203, 48, 31, 141, 198, 143, 170, 200, 116, 220, 201, 93, 92, 49, 164, AlertDescription.unrecognized_name, 136, 97, 44, 159, 13, 43, 135, 80, 130, 84, 100, 38, 125, 3, 64, 52, 75, 28, AlertDescription.unknown_psk_identity, 209, 196, StatusCode.UAF_ASM_Status_Custom_WrapKey, 59, 204, StatusCode.UAF_ASM_Status_Custom_DbHError, 127, 171, 230, 62, 91, 165, 173, 4, 35, 156, 20, 81, 34, ErrorCode.UAF_ASM_STATUS_CUSTOM_WRAPKEY, 41, 121, AlertDescription.bad_certificate_status_response, 126, 255, 140, 14, 226, 12, 239, 188, AlertDescription.bad_certificate_hash_value, 117, AlertDescription.certificate_unobtainable, 55, 161, 236, 211, 142, 98, 139, 134, 16, 232, 8, 119, 17, 190, 146, 79, 36, 197, 50, 54, 157, 207, 243, 166, 187, 172, 94, OPResultCode.UNKNOWN_USER, 169, 19, 87, 37, 181, 227, 189, 168, 58, 1, 5, 89, 42, 70};
    private boolean encrypting;
    private int[] key0;
    private int[] key1;
    private int[] key2;
    private int[] key3;

    private int g(int i7, int i8) {
        int i9 = (i8 >> 8) & 255;
        int i10 = i8 & 255;
        short[] sArr = ftable;
        int i11 = i9 ^ sArr[this.key0[i7] ^ i10];
        int i12 = i10 ^ sArr[this.key1[i7] ^ i11];
        int i13 = i11 ^ sArr[this.key2[i7] ^ i12];
        return (i13 << 8) + (sArr[this.key3[i7] ^ i13] ^ i12);
    }

    private int h(int i7, int i8) {
        int i9 = i8 & 255;
        int i10 = (i8 >> 8) & 255;
        short[] sArr = ftable;
        int i11 = i9 ^ sArr[this.key3[i7] ^ i10];
        int i12 = i10 ^ sArr[this.key2[i7] ^ i11];
        int i13 = i11 ^ sArr[this.key1[i7] ^ i12];
        return ((sArr[this.key0[i7] ^ i13] ^ i12) << 8) + i13;
    }

    public int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int i9 = (bArr[i7] << 8) + (bArr[i7 + 1] & w0.f144910d);
        int i10 = (bArr[i7 + 2] << 8) + (bArr[i7 + 3] & w0.f144910d);
        int i11 = (bArr[i7 + 4] << 8) + (bArr[i7 + 5] & w0.f144910d);
        int i12 = (bArr[i7 + 6] << 8) + (bArr[i7 + 7] & w0.f144910d);
        int i13 = 31;
        for (int i14 = 0; i14 < 2; i14++) {
            int i15 = 0;
            while (i15 < 8) {
                int iH = h(i13, i10);
                int i16 = (i11 ^ iH) ^ (i13 + 1);
                i13--;
                i15++;
                int i17 = i12;
                i12 = i9;
                i9 = iH;
                i10 = i16;
                i11 = i17;
            }
            int i18 = 0;
            while (i18 < 8) {
                int i19 = (i9 ^ i10) ^ (i13 + 1);
                int iH2 = h(i13, i10);
                i13--;
                i18++;
                int i20 = i12;
                i12 = i19;
                i9 = iH2;
                i10 = i11;
                i11 = i20;
            }
        }
        bArr2[i8] = (byte) (i9 >> 8);
        bArr2[i8 + 1] = (byte) i9;
        bArr2[i8 + 2] = (byte) (i10 >> 8);
        bArr2[i8 + 3] = (byte) i10;
        bArr2[i8 + 4] = (byte) (i11 >> 8);
        bArr2[i8 + 5] = (byte) i11;
        bArr2[i8 + 6] = (byte) (i12 >> 8);
        bArr2[i8 + 7] = (byte) i12;
        return 8;
    }

    public int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int i9 = (bArr[i7] << 8) + (bArr[i7 + 1] & w0.f144910d);
        int i10 = (bArr[i7 + 2] << 8) + (bArr[i7 + 3] & w0.f144910d);
        int i11 = (bArr[i7 + 4] << 8) + (bArr[i7 + 5] & w0.f144910d);
        int i12 = (bArr[i7 + 6] << 8) + (bArr[i7 + 7] & w0.f144910d);
        int i13 = 0;
        for (int i14 = 0; i14 < 2; i14++) {
            int i15 = 0;
            while (i15 < 8) {
                int iG = g(i13, i9);
                i13++;
                i15++;
                int i16 = i10;
                i10 = iG;
                i9 = (i12 ^ iG) ^ i13;
                i12 = i11;
                i11 = i16;
            }
            int i17 = 0;
            while (i17 < 8) {
                int i18 = i13 + 1;
                int i19 = (i10 ^ i9) ^ i18;
                int iG2 = g(i13, i9);
                i17++;
                i13 = i18;
                i10 = iG2;
                i9 = i12;
                i12 = i11;
                i11 = i19;
            }
        }
        bArr2[i8] = (byte) (i9 >> 8);
        bArr2[i8 + 1] = (byte) i9;
        bArr2[i8 + 2] = (byte) (i10 >> 8);
        bArr2[i8 + 3] = (byte) i10;
        bArr2[i8 + 4] = (byte) (i11 >> 8);
        bArr2[i8 + 5] = (byte) i11;
        bArr2[i8 + 6] = (byte) (i12 >> 8);
        bArr2[i8 + 7] = (byte) i12;
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "SKIPJACK";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("invalid parameter passed to SKIPJACK init - " + cipherParameters.getClass().getName());
        }
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        this.encrypting = z7;
        this.key0 = new int[32];
        this.key1 = new int[32];
        this.key2 = new int[32];
        this.key3 = new int[32];
        for (int i7 = 0; i7 < 32; i7++) {
            int i8 = i7 * 4;
            this.key0[i7] = key[i8 % 10] & w0.f144910d;
            this.key1[i7] = key[(i8 + 1) % 10] & w0.f144910d;
            this.key2[i7] = key[(i8 + 2) % 10] & w0.f144910d;
            this.key3[i7] = key[(i8 + 3) % 10] & w0.f144910d;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (this.key1 == null) {
            throw new IllegalStateException("SKIPJACK engine not initialised");
        }
        if (i7 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.encrypting) {
            encryptBlock(bArr, i7, bArr2, i8);
            return 8;
        }
        decryptBlock(bArr, i7, bArr2, i8);
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
