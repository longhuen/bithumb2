package com.google.android.play.core.internal;

import androidx.recyclerview.widget.o;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.play.core.internal.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6432m0 {
    public static long a(AbstractC6434n0 abstractC6434n0, InputStream inputStream, OutputStream outputStream, long j7) throws IOException {
        byte[] bArr = new byte[16384];
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(inputStream, 4096));
        int i7 = dataInputStream.readInt();
        if (i7 != -771763713) {
            String str = String.format("%x", Integer.valueOf(i7));
            throw new zzck(str.length() != 0 ? "Unexpected magic=".concat(str) : new String("Unexpected magic="));
        }
        int i8 = dataInputStream.read();
        if (i8 != 4) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Unexpected version=");
            sb.append(i8);
            throw new zzck(sb.toString());
        }
        long j8 = 0;
        while (true) {
            long j9 = j7 - j8;
            try {
                int unsignedShort = dataInputStream.read();
                if (unsignedShort == -1) {
                    throw new IOException("Patch file overrun");
                }
                if (unsignedShort == 0) {
                    outputStream.flush();
                    return j8;
                }
                switch (unsignedShort) {
                    case 247:
                        unsignedShort = dataInputStream.readUnsignedShort();
                        c(bArr, dataInputStream, outputStream, unsignedShort, j9);
                        break;
                    case 248:
                        unsignedShort = dataInputStream.readInt();
                        c(bArr, dataInputStream, outputStream, unsignedShort, j9);
                        break;
                    case 249:
                        long unsignedShort2 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.read();
                        if (unsignedShort == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, abstractC6434n0, outputStream, unsignedShort2, unsignedShort, j9);
                        break;
                        break;
                    case o.f.f26872c /* 250 */:
                        long unsignedShort3 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.readUnsignedShort();
                        b(bArr, abstractC6434n0, outputStream, unsignedShort3, unsignedShort, j9);
                        break;
                    case 251:
                        long unsignedShort4 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, abstractC6434n0, outputStream, unsignedShort4, unsignedShort, j9);
                        break;
                    case 252:
                        long j10 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.read();
                        if (unsignedShort == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, abstractC6434n0, outputStream, j10, unsignedShort, j9);
                        break;
                        break;
                    case 253:
                        long j11 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.readUnsignedShort();
                        b(bArr, abstractC6434n0, outputStream, j11, unsignedShort, j9);
                        break;
                    case 254:
                        long j12 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, abstractC6434n0, outputStream, j12, unsignedShort, j9);
                        break;
                    case 255:
                        long j13 = dataInputStream.readLong();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, abstractC6434n0, outputStream, j13, unsignedShort, j9);
                        break;
                    default:
                        c(bArr, dataInputStream, outputStream, unsignedShort, j9);
                        break;
                }
                j8 += (long) unsignedShort;
            } catch (Throwable th) {
                outputStream.flush();
                throw th;
            }
        }
    }

    private static void b(byte[] bArr, AbstractC6434n0 abstractC6434n0, OutputStream outputStream, long j7, int i7, long j8) throws IOException {
        int i8 = i7;
        if (i8 < 0) {
            throw new IOException("copyLength negative");
        }
        if (j7 < 0) {
            throw new IOException("inputOffset negative");
        }
        long j9 = i8;
        if (j9 > j8) {
            throw new IOException("Output length overrun");
        }
        try {
            InputStream inputStreamC = new C6436o0(abstractC6434n0, j7, j9).c();
            while (i8 > 0) {
                try {
                    int iMin = Math.min(i8, 16384);
                    int i9 = 0;
                    while (i9 < iMin) {
                        int i10 = inputStreamC.read(bArr, i9, iMin - i9);
                        if (i10 == -1) {
                            throw new IOException("truncated input stream");
                        }
                        i9 += i10;
                    }
                    outputStream.write(bArr, 0, iMin);
                    i8 -= iMin;
                } finally {
                    try {
                        inputStreamC.close();
                    } catch (Throwable unused) {
                    }
                }
            }
            inputStreamC.close();
        } catch (EOFException e7) {
            throw new IOException("patch underrun", e7);
        }
    }

    private static void c(byte[] bArr, DataInputStream dataInputStream, OutputStream outputStream, int i7, long j7) throws IOException {
        if (i7 < 0) {
            throw new IOException("copyLength negative");
        }
        if (i7 > j7) {
            throw new IOException("Output length overrun");
        }
        while (i7 > 0) {
            try {
                int iMin = Math.min(i7, 16384);
                dataInputStream.readFully(bArr, 0, iMin);
                outputStream.write(bArr, 0, iMin);
                i7 -= iMin;
            } catch (EOFException unused) {
                throw new IOException("patch underrun");
            }
        }
    }
}
