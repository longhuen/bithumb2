package org.spongycastle.crypto.paddings;

import java.security.SecureRandom;
import org.spongycastle.crypto.InvalidCipherTextException;

/* JADX INFO: loaded from: classes6.dex */
public class TBCPadding implements BlockCipherPadding {
    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i7) {
        int length = bArr.length - i7;
        int i8 = 0;
        if (i7 <= 0 ? (bArr[bArr.length - 1] & 1) == 0 : (bArr[i7 - 1] & 1) == 0) {
            i8 = 255;
        }
        byte b7 = (byte) i8;
        while (i7 < bArr.length) {
            bArr[i7] = b7;
            i7++;
        }
        return length;
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "TBC";
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) throws IllegalArgumentException {
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) throws InvalidCipherTextException {
        byte b7 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        while (length > 0 && bArr[length - 1] == b7) {
            length--;
        }
        return bArr.length - length;
    }
}
