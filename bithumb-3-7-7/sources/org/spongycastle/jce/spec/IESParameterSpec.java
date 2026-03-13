package org.spongycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class IESParameterSpec implements AlgorithmParameterSpec {
    private int cipherKeySize;
    private byte[] derivation;
    private byte[] encoding;
    private int macKeySize;
    private byte[] nonce;
    private boolean usePointCompression;

    public IESParameterSpec(byte[] bArr, byte[] bArr2, int i7) {
        this(bArr, bArr2, i7, -1, null, false);
    }

    public int getCipherKeySize() {
        return this.cipherKeySize;
    }

    public byte[] getDerivationV() {
        return Arrays.clone(this.derivation);
    }

    public byte[] getEncodingV() {
        return Arrays.clone(this.encoding);
    }

    public int getMacKeySize() {
        return this.macKeySize;
    }

    public byte[] getNonce() {
        return Arrays.clone(this.nonce);
    }

    public boolean getPointCompression() {
        return this.usePointCompression;
    }

    public void setPointCompression(boolean z7) {
        this.usePointCompression = z7;
    }

    public IESParameterSpec(byte[] bArr, byte[] bArr2, int i7, int i8) {
        this(bArr, bArr2, i7, i8, null, false);
    }

    public IESParameterSpec(byte[] bArr, byte[] bArr2, int i7, int i8, byte[] bArr3) {
        this(bArr, bArr2, i7, i8, bArr3, false);
    }

    public IESParameterSpec(byte[] bArr, byte[] bArr2, int i7, int i8, byte[] bArr3, boolean z7) {
        if (bArr != null) {
            byte[] bArr4 = new byte[bArr.length];
            this.derivation = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        } else {
            this.derivation = null;
        }
        if (bArr2 != null) {
            byte[] bArr5 = new byte[bArr2.length];
            this.encoding = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
        } else {
            this.encoding = null;
        }
        this.macKeySize = i7;
        this.cipherKeySize = i8;
        this.nonce = Arrays.clone(bArr3);
        this.usePointCompression = z7;
    }
}
