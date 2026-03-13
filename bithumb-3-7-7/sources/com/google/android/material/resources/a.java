package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes4.dex */
@b0({b0.a.LIBRARY_GROUP})
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f99027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0875a f99028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f99029c;

    /* JADX INFO: renamed from: com.google.android.material.resources.a$a, reason: collision with other inner class name */
    public interface InterfaceC0875a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0875a interfaceC0875a, Typeface typeface) {
        this.f99027a = typeface;
        this.f99028b = interfaceC0875a;
    }

    private void d(Typeface typeface) {
        if (this.f99029c) {
            return;
        }
        this.f99028b.a(typeface);
    }

    @Override // com.google.android.material.resources.f
    public void a(int i7) {
        d(this.f99027a);
    }

    @Override // com.google.android.material.resources.f
    public void b(Typeface typeface, boolean z7) {
        d(typeface);
    }

    public void c() {
        this.f99029c = true;
    }
}
