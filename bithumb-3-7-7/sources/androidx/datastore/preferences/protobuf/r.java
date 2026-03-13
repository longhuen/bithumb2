package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f21053a = new a();

    static class a extends r {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.r
        public AbstractC1888d a(int i7) {
            return AbstractC1888d.j(ByteBuffer.allocateDirect(i7));
        }

        @Override // androidx.datastore.preferences.protobuf.r
        public AbstractC1888d b(int i7) {
            return AbstractC1888d.k(new byte[i7]);
        }
    }

    r() {
    }

    public static r c() {
        return f21053a;
    }

    public abstract AbstractC1888d a(int i7);

    public abstract AbstractC1888d b(int i7);
}
