package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class N5 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f95844a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f95845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f95846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ R5 f95847d;

    /* synthetic */ N5(R5 r52, M5 m52) {
        this.f95847d = r52;
    }

    private final Iterator a() {
        if (this.f95846c == null) {
            this.f95846c = this.f95847d.f95887c.entrySet().iterator();
        }
        return this.f95846c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f95844a + 1 >= this.f95847d.f95886b.size()) {
            return !this.f95847d.f95887c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f95845b = true;
        int i7 = this.f95844a + 1;
        this.f95844a = i7;
        return i7 < this.f95847d.f95886b.size() ? (Map.Entry) this.f95847d.f95886b.get(this.f95844a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f95845b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f95845b = false;
        this.f95847d.r();
        if (this.f95844a >= this.f95847d.f95886b.size()) {
            a().remove();
            return;
        }
        R5 r52 = this.f95847d;
        int i7 = this.f95844a;
        this.f95844a = i7 - 1;
        r52.p(i7);
    }
}
