package com.google.android.gms.internal.common;

import java.util.Iterator;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: renamed from: com.google.android.gms.internal.common.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public abstract class AbstractC5892l implements Iterator {
    protected AbstractC5892l() {
    }

    @Override // java.util.Iterator
    @V3.e("Always throws UnsupportedOperationException")
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
