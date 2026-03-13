package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class S implements InterfaceC6447z {
    S() {
    }

    static void c(ClassLoader classLoader, Set set) {
        M.c(classLoader, set, new P());
    }

    static boolean d(ClassLoader classLoader, File file, File file2, boolean z7) {
        return H.e(classLoader, file, file2, z7, new J(), "path", new Q());
    }

    @Override // com.google.android.play.core.internal.InterfaceC6447z
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z7) {
        return d(classLoader, file, file2, z7);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6447z
    public final void b(ClassLoader classLoader, Set set) {
        c(classLoader, set);
    }
}
