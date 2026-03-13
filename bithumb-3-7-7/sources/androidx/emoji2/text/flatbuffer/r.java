package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import kotlin.K0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends b {
    public r f(int i7, ByteBuffer byteBuffer) {
        b(i7, 2, byteBuffer);
        return this;
    }

    public short g(int i7) {
        return this.f21492d.getShort(a(i7));
    }

    public int h(int i7) {
        return g(i7) & K0.f139875d;
    }
}
