package org.spongycastle.crypto.paddings;

import java.security.SecureRandom;
import kotlin.w0;
import org.spongycastle.crypto.InvalidCipherTextException;

/* JADX INFO: loaded from: classes6.dex */
public class X923Padding implements BlockCipherPadding {
    SecureRandom random = null;

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i7) {
        byte length = (byte) (bArr.length - i7);
        while (i7 < bArr.length - 1) {
            SecureRandom secureRandom = this.random;
            if (secureRandom == null) {
                bArr[i7] = 0;
            } else {
                bArr[i7] = (byte) secureRandom.nextInt();
            }
            i7++;
        }
        bArr[i7] = length;
        return length;
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "X9.23";
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) throws IllegalArgumentException {
        this.random = secureRandom;
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) throws InvalidCipherTextException {
        int i7 = bArr[bArr.length - 1] & w0.f144910d;
        if (i7 <= bArr.length) {
            return i7;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }
}
