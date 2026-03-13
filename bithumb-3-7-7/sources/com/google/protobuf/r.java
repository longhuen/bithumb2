package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f103166a = new a();

    static class a extends r {
        a() {
        }

        @Override // com.google.protobuf.r
        public AbstractC6585d a(int i7) {
            return AbstractC6585d.j(ByteBuffer.allocateDirect(i7));
        }

        @Override // com.google.protobuf.r
        public AbstractC6585d b(int i7) {
            return AbstractC6585d.k(new byte[i7]);
        }
    }

    r() {
    }

    public static r c() {
        return f103166a;
    }

    public abstract AbstractC6585d a(int i7);

    public abstract AbstractC6585d b(int i7);
}
