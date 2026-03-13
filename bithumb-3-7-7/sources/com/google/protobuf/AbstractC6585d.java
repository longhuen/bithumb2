package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractC6585d {

    /* JADX INFO: renamed from: com.google.protobuf.d$a */
    static class a extends AbstractC6585d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f102907a;

        a(ByteBuffer byteBuffer) {
            this.f102907a = byteBuffer;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public byte[] a() {
            return this.f102907a.array();
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int b() {
            return this.f102907a.arrayOffset();
        }

        @Override // com.google.protobuf.AbstractC6585d
        public boolean c() {
            return this.f102907a.hasArray();
        }

        @Override // com.google.protobuf.AbstractC6585d
        public boolean d() {
            return true;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int e() {
            return this.f102907a.limit();
        }

        @Override // com.google.protobuf.AbstractC6585d
        public ByteBuffer f() {
            return this.f102907a;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int g() {
            return this.f102907a.position();
        }

        @Override // com.google.protobuf.AbstractC6585d
        public AbstractC6585d h(int i7) {
            this.f102907a.position(i7);
            return this;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int i() {
            return this.f102907a.remaining();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.d$b */
    static class b extends AbstractC6585d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f102908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f102909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f102910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f102911d;

        b(byte[] bArr, int i7, int i8) {
            this.f102909b = bArr;
            this.f102910c = i7;
            this.f102911d = i8;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public byte[] a() {
            return this.f102909b;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int b() {
            return this.f102910c;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public boolean c() {
            return true;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public boolean d() {
            return false;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int e() {
            return this.f102911d;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public ByteBuffer f() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int g() {
            return this.f102908a;
        }

        @Override // com.google.protobuf.AbstractC6585d
        public AbstractC6585d h(int i7) {
            if (i7 >= 0 && i7 <= this.f102911d) {
                this.f102908a = i7;
                return this;
            }
            throw new IllegalArgumentException("Invalid position: " + i7);
        }

        @Override // com.google.protobuf.AbstractC6585d
        public int i() {
            return this.f102911d - this.f102908a;
        }
    }

    AbstractC6585d() {
    }

    public static AbstractC6585d j(ByteBuffer byteBuffer) {
        C6619o0.e(byteBuffer, "buffer");
        return new a(byteBuffer);
    }

    public static AbstractC6585d k(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static AbstractC6585d l(byte[] bArr, int i7, int i8) {
        if (i7 < 0 || i8 < 0 || i7 + i8 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        return m(bArr, i7, i8);
    }

    private static AbstractC6585d m(byte[] bArr, int i7, int i8) {
        return new b(bArr, i7, i8);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract int e();

    public abstract ByteBuffer f();

    public abstract int g();

    public abstract AbstractC6585d h(int i7);

    public abstract int i();
}
