package com.scichart.core.utility.messaging;

import com.scichart.core.framework.AbstractC6828a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends AbstractC6828a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f125585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f125586b;

    public g(b bVar, Class<?> cls) {
        com.scichart.core.utility.g.h(bVar, "eventAggregator");
        if (!c.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("messageType");
        }
        this.f125585a = new WeakReference(bVar);
        this.f125586b = cls;
    }

    public Class<?> E() {
        return this.f125586b;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        b bVar = (b) this.f125585a.get();
        if (bVar != null) {
            bVar.c(this);
        }
    }
}
