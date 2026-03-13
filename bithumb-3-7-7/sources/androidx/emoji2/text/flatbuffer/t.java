package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f21545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f21546b;

    public void a() {
        b(0, null);
    }

    protected void b(int i7, ByteBuffer byteBuffer) {
        this.f21546b = byteBuffer;
        if (byteBuffer != null) {
            this.f21545a = i7;
        } else {
            this.f21545a = 0;
        }
    }
}
