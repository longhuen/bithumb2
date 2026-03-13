package com.google.android.play.core.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f101087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f101088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f101089c;

    X(Object obj, Field field, Class cls) {
        this.f101087a = obj;
        this.f101088b = field;
        this.f101089c = cls;
    }

    public final Object a() {
        try {
            return this.f101089c.cast(this.f101088b.get(this.f101087a));
        } catch (Exception e7) {
            throw new zzbx(String.format("Failed to get value of field %s of type %s on object of type %s", this.f101088b.getName(), this.f101087a.getClass().getName(), this.f101089c.getName()), e7);
        }
    }

    protected final Field b() {
        return this.f101088b;
    }

    public final void c(Object obj) {
        try {
            this.f101088b.set(this.f101087a, obj);
        } catch (Exception e7) {
            throw new zzbx(String.format("Failed to set value of field %s of type %s on object of type %s", this.f101088b.getName(), this.f101087a.getClass().getName(), this.f101089c.getName()), e7);
        }
    }
}
