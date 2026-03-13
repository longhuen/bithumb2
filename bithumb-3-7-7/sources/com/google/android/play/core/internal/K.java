package com.google.android.play.core.internal;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class K implements L {
    K() {
    }

    @Override // com.google.android.play.core.internal.L
    public final Object[] a(Object obj, List list, File file, List list2) {
        return (Object[]) Y.e(obj, "makePathElements", Object[].class, List.class, list, File.class, null, List.class, list2);
    }
}
