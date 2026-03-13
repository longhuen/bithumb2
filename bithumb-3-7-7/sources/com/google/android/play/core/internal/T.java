package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class T implements InterfaceC6447z {
    T() {
    }

    @Override // com.google.android.play.core.internal.InterfaceC6447z
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z7) {
        return S.d(classLoader, file, file2, z7);
    }

    @Override // com.google.android.play.core.internal.InterfaceC6447z
    public final void b(ClassLoader classLoader, Set set) {
        S.c(classLoader, set);
    }
}
