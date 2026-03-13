package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.protobuf.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
class C6622p0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<ByteBuffer> f103139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f103140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f103141c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f103142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f103143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f103144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f103145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f103146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f103147i;

    C6622p0(Iterable<ByteBuffer> iterable) {
        this.f103139a = iterable.iterator();
        for (ByteBuffer byteBuffer : iterable) {
            this.f103141c++;
        }
        this.f103142d = -1;
        if (a()) {
            return;
        }
        this.f103140b = C6619o0.f103125e;
        this.f103142d = 0;
        this.f103143e = 0;
        this.f103147i = 0L;
    }

    private boolean a() {
        this.f103142d++;
        if (!this.f103139a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f103139a.next();
        this.f103140b = next;
        this.f103143e = next.position();
        if (this.f103140b.hasArray()) {
            this.f103144f = true;
            this.f103145g = this.f103140b.array();
            this.f103146h = this.f103140b.arrayOffset();
        } else {
            this.f103144f = false;
            this.f103147i = M1.i(this.f103140b);
            this.f103145g = null;
        }
        return true;
    }

    private void b(int i7) {
        int i8 = this.f103143e + i7;
        this.f103143e = i8;
        if (i8 == this.f103140b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f103142d == this.f103141c) {
            return -1;
        }
        if (this.f103144f) {
            int i7 = this.f103145g[this.f103143e + this.f103146h] & kotlin.w0.f144910d;
            b(1);
            return i7;
        }
        int iY = M1.y(((long) this.f103143e) + this.f103147i) & kotlin.w0.f144910d;
        b(1);
        return iY;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        if (this.f103142d == this.f103141c) {
            return -1;
        }
        int iLimit = this.f103140b.limit();
        int i9 = this.f103143e;
        int i10 = iLimit - i9;
        if (i8 > i10) {
            i8 = i10;
        }
        if (this.f103144f) {
            System.arraycopy(this.f103145g, i9 + this.f103146h, bArr, i7, i8);
            b(i8);
        } else {
            int iPosition = this.f103140b.position();
            this.f103140b.position(this.f103143e);
            this.f103140b.get(bArr, i7, i8);
            this.f103140b.position(iPosition);
            b(i8);
        }
        return i8;
    }
}
