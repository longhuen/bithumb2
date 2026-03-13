package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f20737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Field f20738c;

    public V0(int i7, Field field, Field field2) {
        this.f20736a = i7;
        this.f20737b = field;
        this.f20738c = field2;
    }

    public Field a() {
        return this.f20737b;
    }

    public int b() {
        return this.f20736a;
    }

    public Field c() {
        return this.f20738c;
    }
}
