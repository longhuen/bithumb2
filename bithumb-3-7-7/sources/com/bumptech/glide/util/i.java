package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class i extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f92786b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f92787c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f92788a;

    public i(@NonNull InputStream inputStream) {
        super(inputStream);
        this.f92788a = Integer.MIN_VALUE;
    }

    private long a(long j7) {
        int i7 = this.f92788a;
        if (i7 == 0) {
            return -1L;
        }
        return (i7 == Integer.MIN_VALUE || j7 <= ((long) i7)) ? j7 : i7;
    }

    private void b(long j7) {
        int i7 = this.f92788a;
        if (i7 == Integer.MIN_VALUE || j7 == -1) {
            return;
        }
        this.f92788a = (int) (((long) i7) - j7);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i7 = this.f92788a;
        return i7 == Integer.MIN_VALUE ? super.available() : Math.min(i7, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i7) {
        super.mark(i7);
        this.f92788a = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (a(1L) == -1) {
            return -1;
        }
        int i7 = super.read();
        b(1L);
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f92788a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j7) throws IOException {
        long jA = a(j7);
        if (jA == -1) {
            return 0L;
        }
        long jSkip = super.skip(jA);
        b(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i7, int i8) throws IOException {
        int iA = (int) a(i8);
        if (iA == -1) {
            return -1;
        }
        int i9 = super.read(bArr, i7, iA);
        b(i9);
        return i9;
    }
}
