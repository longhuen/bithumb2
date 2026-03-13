package org.spongycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface DatagramTransport {
    void close() throws IOException;

    int getReceiveLimit() throws IOException;

    int getSendLimit() throws IOException;

    int receive(byte[] bArr, int i7, int i8, int i9) throws IOException;

    void send(byte[] bArr, int i7, int i8) throws IOException;
}
