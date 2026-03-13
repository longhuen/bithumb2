package com.nineoldandroids.util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> extends c<T, Integer> {
    public b(String str) {
        super(Integer.class, str);
    }

    @Override // com.nineoldandroids.util.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void f(T t7, Integer num) {
        num.intValue();
        f(t7, num);
    }

    public abstract void h(T t7, int i7);
}
