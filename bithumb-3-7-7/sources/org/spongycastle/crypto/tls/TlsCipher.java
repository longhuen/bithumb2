package org.spongycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface TlsCipher {
    byte[] decodeCiphertext(long j7, short s7, byte[] bArr, int i7, int i8) throws IOException;

    byte[] encodePlaintext(long j7, short s7, byte[] bArr, int i7, int i8) throws IOException;

    int getPlaintextLimit(int i7);
}
