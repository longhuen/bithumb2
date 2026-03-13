package com.google.android.play.core.assetpacks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6327h0 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C6322f1 f100725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f100726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f100727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f100728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f100729e;

    C6327h0(InputStream inputStream) {
        super(inputStream);
        this.f100725a = new C6322f1();
        this.f100726b = new byte[4096];
        this.f100728d = false;
        this.f100729e = false;
    }

    private final int f(byte[] bArr, int i7, int i8) throws IOException {
        return Math.max(0, super.read(bArr, i7, i8));
    }

    private final boolean g(int i7) throws IOException {
        int iF = f(this.f100726b, 0, i7);
        if (iF != i7) {
            int i8 = i7 - iF;
            if (f(this.f100726b, iF, i8) != i8) {
                this.f100725a.b(this.f100726b, 0, iF);
                return false;
            }
        }
        this.f100725a.b(this.f100726b, 0, i7);
        return true;
    }

    final long a() {
        return this.f100727c;
    }

    final H1 b() throws IOException {
        byte[] bArr;
        if (this.f100727c > 0) {
            do {
                bArr = this.f100726b;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.f100728d || this.f100729e) {
            return new C6309b0(null, -1L, -1, false, false, null);
        }
        if (!g(30)) {
            this.f100728d = true;
            return this.f100725a.c();
        }
        H1 h1C = this.f100725a.c();
        if (h1C.d()) {
            this.f100729e = true;
            return h1C;
        }
        if (h1C.b() == 4294967295L) {
            throw new C6371w0("Files bigger than 4GiB are not supported.");
        }
        int iA = this.f100725a.a() - 30;
        long j7 = iA;
        int length = this.f100726b.length;
        if (j7 > length) {
            do {
                length += length;
            } while (length < j7);
            this.f100726b = Arrays.copyOf(this.f100726b, length);
        }
        if (!g(iA)) {
            this.f100728d = true;
            return this.f100725a.c();
        }
        H1 h1C2 = this.f100725a.c();
        this.f100727c = h1C2.b();
        return h1C2;
    }

    final boolean c() {
        return this.f100729e;
    }

    final boolean d() {
        return this.f100728d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        long j7 = this.f100727c;
        if (j7 <= 0 || this.f100728d) {
            return -1;
        }
        int iF = f(bArr, i7, (int) Math.min(j7, i8));
        this.f100727c -= (long) iF;
        if (iF != 0) {
            return iF;
        }
        this.f100728d = true;
        return 0;
    }
}
