package com.posicube.reader;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ClearableByteArrayOuputStream extends ByteArrayOutputStream {
    public ClearableByteArrayOuputStream() {
    }

    public void clear() {
        for (int i7 = 0; i7 < ((ByteArrayOutputStream) this).count; i7++) {
            ((ByteArrayOutputStream) this).buf[i7] = 0;
        }
    }

    public ClearableByteArrayOuputStream(int i7) {
        super(i7);
    }
}
