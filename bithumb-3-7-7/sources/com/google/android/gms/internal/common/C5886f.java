package com.google.android.gms.internal.common;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.common.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5886f extends C5882b {
    public C5886f() {
        super(4);
    }

    @V3.a
    public final C5886f b(Object obj) {
        super.a(obj);
        return this;
    }

    @V3.a
    public final C5886f c(Iterator it) {
        while (it.hasNext()) {
            super.a(it.next());
        }
        return this;
    }

    C5886f(int i7) {
        super(4);
    }
}
