package com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f102060a;

    public b(Field field) {
        com.google.gson.internal.a.b(field);
        this.f102060a = field;
    }

    Object a(Object obj) throws IllegalAccessException {
        return this.f102060a.get(obj);
    }

    public <T extends Annotation> T b(Class<T> cls) {
        return (T) this.f102060a.getAnnotation(cls);
    }

    public Collection<Annotation> c() {
        return Arrays.asList(this.f102060a.getAnnotations());
    }

    public Class<?> d() {
        return this.f102060a.getType();
    }

    public Type e() {
        return this.f102060a.getGenericType();
    }

    public Class<?> f() {
        return this.f102060a.getDeclaringClass();
    }

    public String g() {
        return this.f102060a.getName();
    }

    public boolean h(int i7) {
        return (i7 & this.f102060a.getModifiers()) != 0;
    }

    boolean i() {
        return this.f102060a.isSynthetic();
    }
}
