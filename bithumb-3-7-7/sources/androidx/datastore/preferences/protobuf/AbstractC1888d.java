package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1888d {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d$a */
    static class a extends AbstractC1888d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f20858a;

        a(ByteBuffer byteBuffer) {
            this.f20858a = byteBuffer;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public byte[] a() {
            return this.f20858a.array();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int b() {
            return this.f20858a.arrayOffset();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public boolean c() {
            return this.f20858a.hasArray();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public boolean d() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int e() {
            return this.f20858a.limit();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public ByteBuffer f() {
            return this.f20858a;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int g() {
            return this.f20858a.position();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public AbstractC1888d h(int i7) {
            this.f20858a.position(i7);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int i() {
            return this.f20858a.remaining();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d$b */
    static class b extends AbstractC1888d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f20860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f20861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f20862d;

        b(byte[] bArr, int i7, int i8) {
            this.f20860b = bArr;
            this.f20861c = i7;
            this.f20862d = i8;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public byte[] a() {
            return this.f20860b;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int b() {
            return this.f20861c;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public boolean c() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public boolean d() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int e() {
            return this.f20862d;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public ByteBuffer f() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int g() {
            return this.f20859a;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public AbstractC1888d h(int i7) {
            if (i7 >= 0 && i7 <= this.f20862d) {
                this.f20859a = i7;
                return this;
            }
            throw new IllegalArgumentException("Invalid position: " + i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1888d
        public int i() {
            return this.f20862d - this.f20859a;
        }
    }

    AbstractC1888d() {
    }

    public static AbstractC1888d j(ByteBuffer byteBuffer) {
        C1919n0.e(byteBuffer, "buffer");
        return new a(byteBuffer);
    }

    public static AbstractC1888d k(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static AbstractC1888d l(byte[] bArr, int i7, int i8) {
        if (i7 < 0 || i8 < 0 || i7 + i8 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        return m(bArr, i7, i8);
    }

    private static AbstractC1888d m(byte[] bArr, int i7, int i8) {
        return new b(bArr, i7, i8);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract int e();

    public abstract ByteBuffer f();

    public abstract int g();

    public abstract AbstractC1888d h(int i7);

    public abstract int i();
}
