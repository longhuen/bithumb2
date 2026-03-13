package com.google.android.play.core.internal;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.play.core.internal.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6419g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.B("this")
    protected final Set f101090a = new HashSet();

    public final synchronized void a(com.google.android.play.core.listener.a aVar) {
        this.f101090a.add(aVar);
    }

    public final synchronized void b(com.google.android.play.core.listener.a aVar) {
        this.f101090a.remove(aVar);
    }

    public final synchronized void c(Object obj) {
        Iterator it = this.f101090a.iterator();
        while (it.hasNext()) {
            ((com.google.android.play.core.listener.a) it.next()).a(obj);
        }
    }
}
