package org.spongycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface TlsCipherFactory {
    TlsCipher createCipher(TlsContext tlsContext, int i7, int i8) throws IOException;
}
