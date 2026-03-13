package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f102855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f102856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Field f102857c;

    public W0(int i7, Field field, Field field2) {
        this.f102855a = i7;
        this.f102856b = field;
        this.f102857c = field2;
    }

    public Field a() {
        return this.f102856b;
    }

    public int b() {
        return this.f102855a;
    }

    public Field c() {
        return this.f102857c;
    }
}
