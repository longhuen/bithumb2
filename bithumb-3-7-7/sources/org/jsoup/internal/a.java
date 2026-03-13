package org.jsoup.internal;

import com.xshield.dc;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BufferedInputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f151658g = 32768;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f151659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f151660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f151661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f151662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f151663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f151664f;

    private a(InputStream inputStream, int i7, int i8) {
        super(inputStream, i7);
        this.f151662d = 0L;
        org.jsoup.helper.f.d(i8 >= 0);
        this.f151660b = i8;
        this.f151663e = i8;
        this.f151659a = i8 != 0;
        this.f151661c = System.nanoTime();
    }

    private boolean a() {
        return this.f151662d != 0 && System.nanoTime() - this.f151661c > this.f151662d;
    }

    public static a d(InputStream inputStream, int i7, int i8) {
        return inputStream instanceof a ? (a) inputStream : new a(inputStream, i7, i8);
    }

    public ByteBuffer b(int i7) throws IOException {
        org.jsoup.helper.f.e(i7 >= 0, dc.m991(-624249330));
        boolean z7 = i7 > 0;
        if (!z7 || i7 >= 32768) {
            i7 = 32768;
        }
        byte[] bArr = new byte[i7];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i7);
        while (true) {
            int i8 = read(bArr, 0, i7);
            if (i8 == -1) {
                break;
            }
            if (z7) {
                if (i8 >= i7) {
                    byteArrayOutputStream.write(bArr, 0, i7);
                    break;
                }
                i7 -= i8;
            }
            byteArrayOutputStream.write(bArr, 0, i8);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    public a c(long j7, long j8) {
        this.f151661c = j7;
        this.f151662d = j8 * 1000000;
        return this;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9;
        if (this.f151664f || (this.f151659a && this.f151663e <= 0)) {
            return -1;
        }
        if (Thread.interrupted()) {
            this.f151664f = true;
            return -1;
        }
        if (a()) {
            throw new SocketTimeoutException("Read timeout");
        }
        if (this.f151659a && i8 > (i9 = this.f151663e)) {
            i8 = i9;
        }
        try {
            int i10 = super.read(bArr, i7, i8);
            this.f151663e -= i10;
            return i10;
        } catch (SocketTimeoutException unused) {
            return 0;
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.f151663e = this.f151660b - ((BufferedInputStream) this).markpos;
    }
}
