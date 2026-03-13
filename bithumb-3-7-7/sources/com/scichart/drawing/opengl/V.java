package com.scichart.drawing.opengl;

import android.graphics.Bitmap;
import com.scichart.core.framework.AbstractC6828a;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
final class V extends AbstractC6828a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f125902a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f125903b;

    V(String str) {
        this.f125903b = str;
    }

    final C E() {
        C c7 = (C) this.f125902a.get();
        if (c7 != null) {
            return c7;
        }
        Bitmap bitmapA = W.a(this.f125903b);
        C c8 = new C(bitmapA);
        this.f125902a.set(c8);
        bitmapA.recycle();
        return c8;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public final void h() {
        C c7 = (C) this.f125902a.getAndSet(null);
        if (c7 != null) {
            c7.h();
        }
    }
}
