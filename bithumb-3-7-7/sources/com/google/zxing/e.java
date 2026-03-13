package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f103955b;

    public e(int i7, int i8) {
        if (i7 < 0 || i8 < 0) {
            throw new IllegalArgumentException();
        }
        this.f103954a = i7;
        this.f103955b = i8;
    }

    public int a() {
        return this.f103955b;
    }

    public int b() {
        return this.f103954a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f103954a == eVar.f103954a && this.f103955b == eVar.f103955b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f103954a * 32713) + this.f103955b;
    }

    public String toString() {
        return this.f103954a + "x" + this.f103955b;
    }
}
