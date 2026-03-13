package com.bumptech.glide.load.resource;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.util.k;

/* JADX INFO: loaded from: classes.dex */
public class a<T> implements u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f92264a;

    public a(@NonNull T t7) {
        this.f92264a = (T) k.d(t7);
    }

    @Override // com.bumptech.glide.load.engine.u
    public void a() {
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public final T get() {
        return this.f92264a;
    }

    @Override // com.bumptech.glide.load.engine.u
    public final int j0() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<T> k0() {
        return (Class<T>) this.f92264a.getClass();
    }
}
