package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1922o0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<ByteBuffer> f21023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f21024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21025c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f21029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f21031i;

    C1922o0(Iterable<ByteBuffer> iterable) {
        this.f21023a = iterable.iterator();
        for (ByteBuffer byteBuffer : iterable) {
            this.f21025c++;
        }
        this.f21026d = -1;
        if (a()) {
            return;
        }
        this.f21024b = C1919n0.f21008e;
        this.f21026d = 0;
        this.f21027e = 0;
        this.f21031i = 0L;
    }

    private boolean a() {
        this.f21026d++;
        if (!this.f21023a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f21023a.next();
        this.f21024b = next;
        this.f21027e = next.position();
        if (this.f21024b.hasArray()) {
            this.f21028f = true;
            this.f21029g = this.f21024b.array();
            this.f21030h = this.f21024b.arrayOffset();
        } else {
            this.f21028f = false;
            this.f21031i = L1.i(this.f21024b);
            this.f21029g = null;
        }
        return true;
    }

    private void b(int i7) {
        int i8 = this.f21027e + i7;
        this.f21027e = i8;
        if (i8 == this.f21024b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f21026d == this.f21025c) {
            return -1;
        }
        if (this.f21028f) {
            int i7 = this.f21029g[this.f21027e + this.f21030h] & kotlin.w0.f144910d;
            b(1);
            return i7;
        }
        int iY = L1.y(((long) this.f21027e) + this.f21031i) & kotlin.w0.f144910d;
        b(1);
        return iY;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        if (this.f21026d == this.f21025c) {
            return -1;
        }
        int iLimit = this.f21024b.limit();
        int i9 = this.f21027e;
        int i10 = iLimit - i9;
        if (i8 > i10) {
            i8 = i10;
        }
        if (this.f21028f) {
            System.arraycopy(this.f21029g, i9 + this.f21030h, bArr, i7, i8);
            b(i8);
        } else {
            int iPosition = this.f21024b.position();
            this.f21024b.position(this.f21027e);
            this.f21024b.get(bArr, i7, i8);
            this.f21024b.position(iPosition);
            b(i8);
        }
        return i8;
    }
}
