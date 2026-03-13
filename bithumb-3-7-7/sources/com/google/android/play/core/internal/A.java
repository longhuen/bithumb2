package com.google.android.play.core.internal;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
final class A implements InterfaceC6410b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f101083a;

    public A(ByteBuffer byteBuffer) {
        this.f101083a = byteBuffer.slice();
    }

    @Override // com.google.android.play.core.internal.InterfaceC6410b0
    public final void a(MessageDigest[] messageDigestArr, long j7, int i7) throws IOException {
        ByteBuffer byteBufferSlice;
        synchronized (this.f101083a) {
            int i8 = (int) j7;
            this.f101083a.position(i8);
            this.f101083a.limit(i8 + i7);
            byteBufferSlice = this.f101083a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // com.google.android.play.core.internal.InterfaceC6410b0
    public final long zza() {
        return this.f101083a.capacity();
    }
}
