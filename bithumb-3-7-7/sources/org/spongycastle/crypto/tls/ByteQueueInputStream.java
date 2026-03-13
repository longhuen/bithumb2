package org.spongycastle.crypto.tls;

import java.io.InputStream;
import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public class ByteQueueInputStream extends InputStream {
    private ByteQueue buffer = new ByteQueue();

    public void addBytes(byte[] bArr) {
        this.buffer.addData(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.buffer.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public int peek(byte[] bArr) {
        int iMin = Math.min(this.buffer.available(), bArr.length);
        this.buffer.read(bArr, 0, iMin, 0);
        return iMin;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.buffer.available() == 0) {
            return -1;
        }
        return this.buffer.removeData(1, 0)[0] & w0.f144910d;
    }

    @Override // java.io.InputStream
    public long skip(long j7) {
        int iMin = Math.min((int) j7, this.buffer.available());
        this.buffer.removeData(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) {
        int iMin = Math.min(this.buffer.available(), i8);
        this.buffer.removeData(bArr, i7, iMin, 0);
        return iMin;
    }
}
