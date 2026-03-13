package com.nineoldandroids.util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> extends c<T, Float> {
    public a(String str) {
        super(Float.class, str);
    }

    @Override // com.nineoldandroids.util.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void f(T t7, Float f7) {
        h(t7, f7.floatValue());
    }

    public abstract void h(T t7, float f7);
}
