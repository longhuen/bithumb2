package org.spongycastle.util.io;

import java.io.IOException;
import java.io.OutputStream;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class BufferingOutputStream extends OutputStream {
    private final byte[] buf;
    private int bufOff;
    private final OutputStream other;

    public BufferingOutputStream(OutputStream outputStream) {
        this.other = outputStream;
        this.buf = new byte[4096];
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
        this.other.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.other.write(this.buf, 0, this.bufOff);
        this.bufOff = 0;
        Arrays.fill(this.buf, (byte) 0);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i8) throws IOException {
        byte[] bArr2;
        byte[] bArr3 = this.buf;
        int length = bArr3.length;
        int i9 = this.bufOff;
        if (i8 < length - i9) {
            System.arraycopy(bArr, i7, bArr3, i9, i8);
            this.bufOff += i8;
            return;
        }
        int length2 = bArr3.length - i9;
        System.arraycopy(bArr, i7, bArr3, i9, length2);
        this.bufOff += length2;
        flush();
        int length3 = i7 + length2;
        int length4 = i8 - length2;
        while (true) {
            bArr2 = this.buf;
            if (length4 < bArr2.length) {
                break;
            }
            this.other.write(bArr, length3, bArr2.length);
            byte[] bArr4 = this.buf;
            length3 += bArr4.length;
            length4 -= bArr4.length;
        }
        if (length4 > 0) {
            System.arraycopy(bArr, length3, bArr2, this.bufOff, length4);
            this.bufOff += length4;
        }
    }

    public BufferingOutputStream(OutputStream outputStream, int i7) {
        this.other = outputStream;
        this.buf = new byte[i7];
    }

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        byte[] bArr = this.buf;
        int i8 = this.bufOff;
        int i9 = i8 + 1;
        this.bufOff = i9;
        bArr[i8] = (byte) i7;
        if (i9 == bArr.length) {
            flush();
        }
    }
}
