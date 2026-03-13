package com.google.android.play.core.internal;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class E implements F {
    E() {
    }

    @Override // com.google.android.play.core.internal.F
    public final boolean a(Object obj, File file, File file2) {
        return new File((String) Y.g(obj.getClass(), "optimizedPathFor", String.class, File.class, file, File.class, file2)).exists();
    }
}
