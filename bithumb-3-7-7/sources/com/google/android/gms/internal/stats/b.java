package com.google.android.gms.internal.stats;

import androidx.annotation.P;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f96373a = new b(false, null);

    private b(boolean z7, @P d dVar) {
    }

    public static b a(boolean z7, @P c cVar) {
        return f96373a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
