package org.spongycastle.crypto.paddings;

import java.security.SecureRandom;
import kotlin.w0;
import org.spongycastle.crypto.InvalidCipherTextException;

/* JADX INFO: loaded from: classes6.dex */
public class PKCS7Padding implements BlockCipherPadding {
    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i7) {
        byte length = (byte) (bArr.length - i7);
        while (i7 < bArr.length) {
            bArr[i7] = length;
            i7++;
        }
        return length;
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "PKCS7";
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) throws IllegalArgumentException {
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) throws InvalidCipherTextException {
        int i7 = bArr[bArr.length - 1] & w0.f144910d;
        byte b7 = (byte) i7;
        boolean z7 = (i7 > bArr.length) | (i7 == 0);
        for (int i8 = 0; i8 < bArr.length; i8++) {
            z7 |= (bArr.length - i8 <= i7) & (bArr[i8] != b7);
        }
        if (z7) {
            throw new InvalidCipherTextException("pad block corrupted");
        }
        return i7;
    }
}
