package org.spongycastle.crypto.encodings;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.math.BigInteger;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;
import org.spongycastle.crypto.AsymmetricBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.params.ParametersWithRandom;
import org.spongycastle.crypto.params.RSAKeyParameters;

/* JADX INFO: loaded from: classes6.dex */
public class ISO9796d1Encoding implements AsymmetricBlockCipher {
    private int bitSize;
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private BigInteger modulus;
    private int padBits = 0;
    private static final BigInteger SIXTEEN = BigInteger.valueOf(16);
    private static final BigInteger SIX = BigInteger.valueOf(6);
    private static byte[] shadows = {14, 3, 5, 8, 9, 4, 2, 15, 0, 13, 11, 6, 7, 10, oms_ab.f122597c, 1};
    private static byte[] inverse = {8, 15, 6, 1, 5, 2, 11, oms_ab.f122597c, 3, 4, 13, 10, 14, 9, 0, 7};

    public ISO9796d1Encoding(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.engine = asymmetricBlockCipher;
    }

    private static byte[] convertOutputDecryptOnly(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    private byte[] decodeBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        byte[] bArrProcessBlock = this.engine.processBlock(bArr, i7, i8);
        int i9 = (this.bitSize + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, bArrProcessBlock);
        BigInteger bigInteger2 = SIXTEEN;
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = SIX;
        if (!bigIntegerMod.equals(bigInteger3)) {
            if (!this.modulus.subtract(bigInteger).mod(bigInteger2).equals(bigInteger3)) {
                throw new InvalidCipherTextException("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
            bigInteger = this.modulus.subtract(bigInteger);
        }
        byte[] bArrConvertOutputDecryptOnly = convertOutputDecryptOnly(bigInteger);
        if ((bArrConvertOutputDecryptOnly[bArrConvertOutputDecryptOnly.length - 1] & 15) != 6) {
            throw new InvalidCipherTextException("invalid forcing byte in block");
        }
        bArrConvertOutputDecryptOnly[bArrConvertOutputDecryptOnly.length - 1] = (byte) (((bArrConvertOutputDecryptOnly[bArrConvertOutputDecryptOnly.length - 1] & w0.f144910d) >>> 4) | (inverse[(bArrConvertOutputDecryptOnly[bArrConvertOutputDecryptOnly.length - 2] & w0.f144910d) >> 4] << 4));
        byte[] bArr2 = shadows;
        byte b7 = bArrConvertOutputDecryptOnly[1];
        byte b8 = (byte) (bArr2[b7 & 15] | (bArr2[(b7 & w0.f144910d) >>> 4] << 4));
        bArrConvertOutputDecryptOnly[0] = b8;
        int i10 = 0;
        boolean z7 = false;
        int i11 = 1;
        for (int length = bArrConvertOutputDecryptOnly.length - 1; length >= bArrConvertOutputDecryptOnly.length - (i9 * 2); length -= 2) {
            byte[] bArr3 = shadows;
            byte b9 = bArrConvertOutputDecryptOnly[length];
            int i12 = bArr3[b9 & 15] | (bArr3[(b9 & w0.f144910d) >>> 4] << 4);
            int i13 = length - 1;
            byte b10 = bArrConvertOutputDecryptOnly[i13];
            if (((b10 ^ i12) & 255) != 0) {
                if (z7) {
                    throw new InvalidCipherTextException("invalid tsums in block");
                }
                i11 = (b10 ^ i12) & 255;
                i10 = i13;
                z7 = true;
            }
        }
        bArrConvertOutputDecryptOnly[i10] = 0;
        int length2 = (bArrConvertOutputDecryptOnly.length - i10) / 2;
        byte[] bArr4 = new byte[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            bArr4[i14] = bArrConvertOutputDecryptOnly[(i14 * 2) + i10 + 1];
        }
        this.padBits = i11 - 1;
        return bArr4;
    }

    private byte[] encodeBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        int i9 = this.bitSize;
        int i10 = (i9 + 7) / 8;
        byte[] bArr2 = new byte[i10];
        int i11 = 1;
        int i12 = this.padBits + 1;
        int i13 = (i9 + 13) / 16;
        int i14 = 0;
        while (i14 < i13) {
            if (i14 > i13 - i8) {
                int i15 = i13 - i14;
                System.arraycopy(bArr, (i7 + i8) - i15, bArr2, i10 - i13, i15);
            } else {
                System.arraycopy(bArr, i7, bArr2, i10 - (i14 + i8), i8);
            }
            i14 += i8;
        }
        for (int i16 = i10 - (i13 * 2); i16 != i10; i16 += 2) {
            byte b7 = bArr2[(i10 - i13) + (i16 / 2)];
            byte[] bArr3 = shadows;
            bArr2[i16] = (byte) (bArr3[b7 & 15] | (bArr3[(b7 & w0.f144910d) >>> 4] << 4));
            bArr2[i16 + 1] = b7;
        }
        int i17 = i10 - (i8 * 2);
        bArr2[i17] = (byte) (bArr2[i17] ^ i12);
        int i18 = i10 - 1;
        bArr2[i18] = (byte) ((bArr2[i18] << 4) | 6);
        int i19 = 8 - ((this.bitSize - 1) % 8);
        if (i19 != 8) {
            byte b8 = (byte) (bArr2[0] & (255 >>> i19));
            bArr2[0] = b8;
            bArr2[0] = (byte) ((128 >>> i19) | b8);
            i11 = 0;
        } else {
            bArr2[0] = 0;
            bArr2[1] = (byte) (bArr2[1] | C7394o.f140444b);
        }
        return this.engine.processBlock(bArr2, i11, i10 - i11);
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        int inputBlockSize = this.engine.getInputBlockSize();
        return this.forEncryption ? (inputBlockSize + 1) / 2 : inputBlockSize;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        int outputBlockSize = this.engine.getOutputBlockSize();
        return this.forEncryption ? outputBlockSize : (outputBlockSize + 1) / 2;
    }

    public int getPadBits() {
        return this.padBits;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.engine;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = cipherParameters instanceof ParametersWithRandom ? (RSAKeyParameters) ((ParametersWithRandom) cipherParameters).getParameters() : (RSAKeyParameters) cipherParameters;
        this.engine.init(z7, cipherParameters);
        BigInteger modulus = rSAKeyParameters.getModulus();
        this.modulus = modulus;
        this.bitSize = modulus.bitLength();
        this.forEncryption = z7;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        return this.forEncryption ? encodeBlock(bArr, i7, i8) : decodeBlock(bArr, i7, i8);
    }

    public void setPadBits(int i7) {
        if (i7 > 7) {
            throw new IllegalArgumentException("padBits > 7");
        }
        this.padBits = i7;
    }
}
