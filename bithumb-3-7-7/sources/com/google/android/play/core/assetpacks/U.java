package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
final class U extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f100623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f100624b;

    U(InputStream inputStream, long j7) {
        this.f100623a = inputStream;
        this.f100624b = j7;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f100623a.close();
        this.f100624b = 0L;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        long j7 = this.f100624b;
        if (j7 <= 0) {
            return -1;
        }
        this.f100624b = j7 - 1;
        return this.f100623a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        long j7 = this.f100624b;
        if (j7 <= 0) {
            return -1;
        }
        int i9 = this.f100623a.read(bArr, i7, (int) Math.min(i8, j7));
        if (i9 != -1) {
            this.f100624b -= (long) i9;
        }
        return i9;
    }
}
