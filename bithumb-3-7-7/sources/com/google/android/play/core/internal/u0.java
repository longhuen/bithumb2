package com.google.android.play.core.internal;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
final class u0 implements InterfaceC6410b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileChannel f101127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f101128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f101129c;

    public u0(FileChannel fileChannel, long j7, long j8) {
        this.f101127a = fileChannel;
        this.f101128b = j7;
        this.f101129c = j8;
    }

    @Override // com.google.android.play.core.internal.InterfaceC6410b0
    public final void a(MessageDigest[] messageDigestArr, long j7, int i7) throws IOException {
        MappedByteBuffer map = this.f101127a.map(FileChannel.MapMode.READ_ONLY, this.f101128b + j7, i7);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.play.core.internal.InterfaceC6410b0
    public final long zza() {
        return this.f101129c;
    }
}
