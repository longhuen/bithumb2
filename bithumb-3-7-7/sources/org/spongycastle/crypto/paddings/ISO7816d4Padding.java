package org.spongycastle.crypto.paddings;

import java.security.SecureRandom;
import kotlin.jvm.internal.C7394o;
import org.spongycastle.crypto.InvalidCipherTextException;

/* JADX INFO: loaded from: classes6.dex */
public class ISO7816d4Padding implements BlockCipherPadding {
    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i7) {
        int length = bArr.length - i7;
        bArr[i7] = C7394o.f140444b;
        while (true) {
            i7++;
            if (i7 >= bArr.length) {
                return length;
            }
            bArr[i7] = 0;
        }
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "ISO7816-4";
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) throws IllegalArgumentException {
    }

    @Override // org.spongycastle.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) throws InvalidCipherTextException {
        int length = bArr.length - 1;
        while (length > 0 && bArr[length] == 0) {
            length--;
        }
        if (bArr[length] == -128) {
            return bArr.length - length;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }
}
