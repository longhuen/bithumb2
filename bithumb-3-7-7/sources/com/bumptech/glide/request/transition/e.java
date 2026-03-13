package com.bumptech.glide.request.transition;

import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public class e<R> implements f<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e<?> f92744a = new e<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g<?> f92745b = new a();

    public static class a<R> implements g<R> {
        @Override // com.bumptech.glide.request.transition.g
        public f<R> a(com.bumptech.glide.load.a aVar, boolean z7) {
            return e.f92744a;
        }
    }

    public static <R> f<R> b() {
        return f92744a;
    }

    public static <R> g<R> c() {
        return (g<R>) f92745b;
    }

    @Override // com.bumptech.glide.request.transition.f
    public boolean a(Object obj, f.a aVar) {
        return false;
    }
}
