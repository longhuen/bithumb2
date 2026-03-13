package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.n;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class d<T extends n> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f91760b = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f91761a = com.bumptech.glide.util.m.f(20);

    d() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f91761a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t7) {
        if (this.f91761a.size() < 20) {
            this.f91761a.offer(t7);
        }
    }
}
