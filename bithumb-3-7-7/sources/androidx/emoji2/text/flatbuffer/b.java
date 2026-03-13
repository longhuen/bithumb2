package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ByteBuffer f21492d;

    protected int a(int i7) {
        return this.f21489a + (i7 * this.f21491c);
    }

    protected void b(int i7, int i8, ByteBuffer byteBuffer) {
        this.f21492d = byteBuffer;
        if (byteBuffer != null) {
            this.f21489a = i7;
            this.f21490b = byteBuffer.getInt(i7 - 4);
            this.f21491c = i8;
        } else {
            this.f21489a = 0;
            this.f21490b = 0;
            this.f21491c = 0;
        }
    }

    protected int c() {
        return this.f21489a;
    }

    public int d() {
        return this.f21490b;
    }

    public void e() {
        b(0, 0, null);
    }
}
