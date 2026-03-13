package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6319e1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Enumeration f100708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    private InputStream f100709b;

    public C6319e1(Enumeration enumeration) throws IOException {
        this.f100708a = enumeration;
        a();
    }

    final void a() throws IOException {
        InputStream inputStream = this.f100709b;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f100709b = this.f100708a.hasMoreElements() ? new FileInputStream((File) this.f100708a.nextElement()) : null;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        InputStream inputStream = this.f100709b;
        if (inputStream != null) {
            inputStream.close();
            this.f100709b = null;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f100709b;
            if (inputStream == null) {
                return -1;
            }
            int i7 = inputStream.read();
            if (i7 != -1) {
                return i7;
            }
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        if (this.f100709b == null) {
            return -1;
        }
        bArr.getClass();
        if (i7 < 0 || i8 < 0 || i8 > bArr.length - i7) {
            throw new IndexOutOfBoundsException();
        }
        if (i8 == 0) {
            return 0;
        }
        do {
            int i9 = this.f100709b.read(bArr, i7, i8);
            if (i9 > 0) {
                return i9;
            }
            a();
        } while (this.f100709b != null);
        return -1;
    }
}
