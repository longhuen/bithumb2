package com.google.android.gms.internal.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f95458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f95459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G f95460c;

    private J(G g7, boolean z7, A a7, int i7) {
        this.f95460c = g7;
        this.f95459b = z7;
        this.f95458a = a7;
    }

    public static J c(A a7) {
        return new J(new G(a7), false, z.f95487b, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Iterator h(CharSequence charSequence) {
        return new F(this.f95460c, this, charSequence);
    }

    public final J b() {
        return new J(this.f95460c, true, this.f95458a, Integer.MAX_VALUE);
    }

    public final Iterable d(CharSequence charSequence) {
        return new H(this, charSequence);
    }

    public final List f(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itH = h(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itH.hasNext()) {
            arrayList.add((String) itH.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
