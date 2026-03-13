package org.spongycastle.util.io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class Streams {
    private static int BUFFER_SIZE = 4096;

    public static void drain(InputStream inputStream) throws IOException {
        int i7 = BUFFER_SIZE;
        while (inputStream.read(new byte[i7], 0, i7) >= 0) {
        }
    }

    public static void pipeAll(InputStream inputStream, OutputStream outputStream) throws IOException {
        int i7 = BUFFER_SIZE;
        byte[] bArr = new byte[i7];
        while (true) {
            int i8 = inputStream.read(bArr, 0, i7);
            if (i8 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i8);
            }
        }
    }

    public static long pipeAllLimited(InputStream inputStream, long j7, OutputStream outputStream) throws IOException {
        int i7 = BUFFER_SIZE;
        byte[] bArr = new byte[i7];
        long j8 = 0;
        while (true) {
            int i8 = inputStream.read(bArr, 0, i7);
            if (i8 < 0) {
                return j8;
            }
            long j9 = i8;
            if (j7 - j8 < j9) {
                throw new StreamOverflowException("Data Overflow");
            }
            j8 += j9;
            outputStream.write(bArr, 0, i8);
        }
    }

    public static byte[] readAll(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        pipeAll(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] readAllLimited(InputStream inputStream, int i7) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        pipeAllLimited(inputStream, i7, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static int readFully(InputStream inputStream, byte[] bArr) throws IOException {
        return readFully(inputStream, bArr, 0, bArr.length);
    }

    public static int readFully(InputStream inputStream, byte[] bArr, int i7, int i8) throws IOException {
        int i9 = 0;
        while (i9 < i8) {
            int i10 = inputStream.read(bArr, i7 + i9, i8 - i9);
            if (i10 < 0) {
                break;
            }
            i9 += i10;
        }
        return i9;
    }
}
