package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f21493a;

    public d(ByteBuffer byteBuffer) {
        this.f21493a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void D(int i7, long j7) {
        d(i7 + 8);
        this.f21493a.putLong(i7, j7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q, androidx.emoji2.text.flatbuffer.p
    public int a() {
        return this.f21493a.limit();
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void b(int i7, byte[] bArr, int i8, int i9) {
        d((i9 - i8) + i7);
        int iPosition = this.f21493a.position();
        this.f21493a.position(i7);
        this.f21493a.put(bArr, i8, i9);
        this.f21493a.position(iPosition);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void c(double d7) {
        this.f21493a.putDouble(d7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public boolean d(int i7) {
        return i7 <= this.f21493a.limit();
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte[] e() {
        return this.f21493a.array();
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public String f(int i7, int i8) {
        return A.h(this.f21493a, i7, i8);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void g(int i7, byte b7) {
        d(i7 + 1);
        this.f21493a.put(i7, b7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte get(int i7) {
        return this.f21493a.get(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public double getDouble(int i7) {
        return this.f21493a.getDouble(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public float getFloat(int i7) {
        return this.f21493a.getFloat(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public int getInt(int i7) {
        return this.f21493a.getInt(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public long getLong(int i7) {
        return this.f21493a.getLong(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public short getShort(int i7) {
        return this.f21493a.getShort(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public int h() {
        return this.f21493a.position();
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void i(float f7) {
        this.f21493a.putFloat(f7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void j(byte b7) {
        this.f21493a.put(b7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void k(int i7, int i8) {
        d(i7 + 4);
        this.f21493a.putInt(i7, i8);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void l(short s7) {
        this.f21493a.putShort(s7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void m(int i7, short s7) {
        d(i7 + 2);
        this.f21493a.putShort(i7, s7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void n(int i7, float f7) {
        d(i7 + 4);
        this.f21493a.putFloat(i7, f7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void o(boolean z7) {
        this.f21493a.put(z7 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void p(int i7) {
        this.f21493a.putInt(i7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void q(byte[] bArr, int i7, int i8) {
        this.f21493a.put(bArr, i7, i8);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void r(long j7) {
        this.f21493a.putLong(j7);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void u(int i7, boolean z7) {
        g(i7, z7 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void w(int i7, double d7) {
        d(i7 + 8);
        this.f21493a.putDouble(i7, d7);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public boolean x(int i7) {
        return get(i7) != 0;
    }
}
