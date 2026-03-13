package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<R> implements g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<Drawable> f92733a;

    /* JADX INFO: renamed from: com.bumptech.glide.request.transition.a$a, reason: collision with other inner class name */
    private final class C0836a implements f<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f<Drawable> f92734a;

        C0836a(f<Drawable> fVar) {
            this.f92734a = fVar;
        }

        @Override // com.bumptech.glide.request.transition.f
        public boolean a(R r7, f.a aVar) {
            return this.f92734a.a(new BitmapDrawable(aVar.getView().getResources(), a.this.b(r7)), aVar);
        }
    }

    public a(g<Drawable> gVar) {
        this.f92733a = gVar;
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<R> a(com.bumptech.glide.load.a aVar, boolean z7) {
        return new C0836a(this.f92733a.a(aVar, z7));
    }

    protected abstract Bitmap b(R r7);
}
