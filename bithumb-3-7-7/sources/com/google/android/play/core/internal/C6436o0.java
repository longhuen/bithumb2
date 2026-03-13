package com.google.android.play.core.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.google.android.play.core.internal.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6436o0 extends AbstractC6434n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC6434n0 f101101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f101102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f101103c;

    public C6436o0(AbstractC6434n0 abstractC6434n0, long j7, long j8) {
        this.f101101a = abstractC6434n0;
        long jD = d(j7);
        this.f101102b = jD;
        this.f101103c = d(jD + j8);
    }

    private final long d(long j7) {
        if (j7 < 0) {
            return 0L;
        }
        return j7 > this.f101101a.a() ? this.f101101a.a() : j7;
    }

    @Override // com.google.android.play.core.internal.AbstractC6434n0
    public final long a() {
        return this.f101103c - this.f101102b;
    }

    @Override // com.google.android.play.core.internal.AbstractC6434n0
    protected final InputStream b(long j7, long j8) throws IOException {
        long jD = d(this.f101102b);
        return this.f101101a.b(jD, d(j8 + jD) - jD);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }
}
