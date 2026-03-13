package org.spongycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
interface DTLSHandshakeRetransmit {
    void receivedHandshakeRecord(int i7, byte[] bArr, int i8, int i9) throws IOException;
}
