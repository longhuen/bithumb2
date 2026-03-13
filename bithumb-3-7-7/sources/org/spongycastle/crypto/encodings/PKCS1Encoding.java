package org.spongycastle.crypto.encodings;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import org.spongycastle.crypto.AsymmetricBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.ParametersWithRandom;

/* JADX INFO: loaded from: classes6.dex */
public class PKCS1Encoding implements AsymmetricBlockCipher {
    private static final int HEADER_LENGTH = 10;
    public static final String NOT_STRICT_LENGTH_ENABLED_PROPERTY = "org.spongycastle.pkcs1.not_strict";
    public static final String STRICT_LENGTH_ENABLED_PROPERTY = "org.spongycastle.pkcs1.strict";
    private AsymmetricBlockCipher engine;
    private byte[] fallback;
    private boolean forEncryption;
    private boolean forPrivateKey;
    private int pLen;
    private SecureRandom random;
    private boolean useStrictLength;

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.pLen = -1;
        this.fallback = null;
        this.engine = asymmetricBlockCipher;
        this.useStrictLength = useStrict();
    }

    private static int checkPkcs1Encoding(byte[] bArr, int i7) {
        int i8 = bArr[0] ^ 2;
        int i9 = i7 + 1;
        int length = bArr.length - i9;
        for (int i10 = 1; i10 < length; i10++) {
            byte b7 = bArr[i10];
            int i11 = b7 | (b7 >> 1);
            int i12 = i11 | (i11 >> 2);
            i8 |= ((i12 | (i12 >> 4)) & 1) - 1;
        }
        int i13 = bArr[bArr.length - i9] | i8;
        int i14 = i13 | (i13 >> 1);
        int i15 = i14 | (i14 >> 2);
        return ~(((i15 | (i15 >> 4)) & 1) - 1);
    }

    private byte[] decodeBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        byte b7;
        if (this.pLen != -1) {
            return decodeBlockOrRandom(bArr, i7, i8);
        }
        byte[] bArrProcessBlock = this.engine.processBlock(bArr, i7, i8);
        if (bArrProcessBlock.length < getOutputBlockSize()) {
            throw new InvalidCipherTextException("block truncated");
        }
        byte b8 = bArrProcessBlock[0];
        if (this.forPrivateKey) {
            if (b8 != 2) {
                throw new InvalidCipherTextException("unknown block type");
            }
        } else if (b8 != 1) {
            throw new InvalidCipherTextException("unknown block type");
        }
        if (this.useStrictLength && bArrProcessBlock.length != this.engine.getOutputBlockSize()) {
            throw new InvalidCipherTextException("block incorrect size");
        }
        int i9 = 1;
        while (i9 != bArrProcessBlock.length && (b7 = bArrProcessBlock[i9]) != 0) {
            if (b8 == 1 && b7 != -1) {
                throw new InvalidCipherTextException("block padding incorrect");
            }
            i9++;
        }
        int i10 = i9 + 1;
        if (i10 > bArrProcessBlock.length || i10 < 10) {
            throw new InvalidCipherTextException("no data in block");
        }
        int length = bArrProcessBlock.length - i10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrProcessBlock, i10, bArr2, 0, length);
        return bArr2;
    }

    private byte[] decodeBlockOrRandom(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        if (!this.forPrivateKey) {
            throw new InvalidCipherTextException("sorry, this method is only for decryption, not for signing");
        }
        byte[] bArrProcessBlock = this.engine.processBlock(bArr, i7, i8);
        byte[] bArr2 = this.fallback;
        if (bArr2 == null) {
            bArr2 = new byte[this.pLen];
            this.random.nextBytes(bArr2);
        }
        if (bArrProcessBlock.length < getOutputBlockSize()) {
            throw new InvalidCipherTextException("block truncated");
        }
        if (this.useStrictLength && bArrProcessBlock.length != this.engine.getOutputBlockSize()) {
            throw new InvalidCipherTextException("block incorrect size");
        }
        int iCheckPkcs1Encoding = checkPkcs1Encoding(bArrProcessBlock, this.pLen);
        byte[] bArr3 = new byte[this.pLen];
        int i9 = 0;
        while (true) {
            int i10 = this.pLen;
            if (i9 >= i10) {
                return bArr3;
            }
            bArr3[i9] = (byte) ((bArrProcessBlock[(bArrProcessBlock.length - i10) + i9] & (~iCheckPkcs1Encoding)) | (bArr2[i9] & iCheckPkcs1Encoding));
            i9++;
        }
    }

    private byte[] encodeBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        if (i8 > getInputBlockSize()) {
            throw new IllegalArgumentException("input data too large");
        }
        int inputBlockSize = this.engine.getInputBlockSize();
        byte[] bArr2 = new byte[inputBlockSize];
        if (this.forPrivateKey) {
            bArr2[0] = 1;
            for (int i9 = 1; i9 != (inputBlockSize - i8) - 1; i9++) {
                bArr2[i9] = -1;
            }
        } else {
            this.random.nextBytes(bArr2);
            bArr2[0] = 2;
            for (int i10 = 1; i10 != (inputBlockSize - i8) - 1; i10++) {
                while (bArr2[i10] == 0) {
                    bArr2[i10] = (byte) this.random.nextInt();
                }
            }
        }
        int i11 = inputBlockSize - i8;
        bArr2[i11 - 1] = 0;
        System.arraycopy(bArr, i7, bArr2, i11, i8);
        return this.engine.processBlock(bArr2, 0, inputBlockSize);
    }

    private boolean useStrict() {
        String str = (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.spongycastle.crypto.encodings.PKCS1Encoding.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(PKCS1Encoding.STRICT_LENGTH_ENABLED_PROPERTY);
            }
        });
        return ((String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.spongycastle.crypto.encodings.PKCS1Encoding.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(PKCS1Encoding.NOT_STRICT_LENGTH_ENABLED_PROPERTY);
            }
        })) != null ? !r1.equals("true") : str == null || str.equals("true");
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        int inputBlockSize = this.engine.getInputBlockSize();
        return this.forEncryption ? inputBlockSize - 10 : inputBlockSize;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        int outputBlockSize = this.engine.getOutputBlockSize();
        return this.forEncryption ? outputBlockSize : outputBlockSize - 10;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.engine;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        AsymmetricKeyParameter asymmetricKeyParameter;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.random = parametersWithRandom.getRandom();
            asymmetricKeyParameter = (AsymmetricKeyParameter) parametersWithRandom.getParameters();
        } else {
            asymmetricKeyParameter = (AsymmetricKeyParameter) cipherParameters;
            if (!asymmetricKeyParameter.isPrivate() && z7) {
                this.random = new SecureRandom();
            }
        }
        this.engine.init(z7, cipherParameters);
        this.forPrivateKey = asymmetricKeyParameter.isPrivate();
        this.forEncryption = z7;
    }

    @Override // org.spongycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException {
        return this.forEncryption ? encodeBlock(bArr, i7, i8) : decodeBlock(bArr, i7, i8);
    }

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher, int i7) {
        this.pLen = -1;
        this.fallback = null;
        this.engine = asymmetricBlockCipher;
        this.useStrictLength = useStrict();
        this.pLen = i7;
    }

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher, byte[] bArr) {
        this.pLen = -1;
        this.fallback = null;
        this.engine = asymmetricBlockCipher;
        this.useStrictLength = useStrict();
        this.fallback = bArr;
        this.pLen = bArr.length;
    }
}
