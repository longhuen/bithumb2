package com.google.android.play.core.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.google.android.play.core.internal.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6434n0 implements Closeable {
    public abstract long a();

    protected abstract InputStream b(long j7, long j8) throws IOException;

    public final synchronized InputStream c() throws IOException {
        return b(0L, a());
    }
}
