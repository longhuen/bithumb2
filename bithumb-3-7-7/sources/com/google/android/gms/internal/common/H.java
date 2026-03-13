package com.google.android.gms.internal.common;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class H implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CharSequence f95451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ J f95452b;

    H(J j7, CharSequence charSequence) {
        this.f95452b = j7;
        this.f95451a = charSequence;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f95452b.h(this.f95451a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Iterator it = iterator();
        try {
            if (it.hasNext()) {
                sb.append(C.a(it.next(), ", "));
                while (it.hasNext()) {
                    sb.append((CharSequence) ", ");
                    sb.append(C.a(it.next(), ", "));
                }
            }
            sb.append(']');
            return sb.toString();
        } catch (IOException e7) {
            throw new AssertionError(e7);
        }
    }
}
