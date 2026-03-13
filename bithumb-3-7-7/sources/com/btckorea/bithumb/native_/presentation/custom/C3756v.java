package com.btckorea.bithumb.native_.presentation.custom;

import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.btckorea.bithumb.native_.presentation.custom.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3756v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f67260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f67261b;

    public C3756v(float f7, float f8) {
        this.f67260a = f7;
        this.f67261b = f8;
    }

    public static /* synthetic */ C3756v d(C3756v c3756v, float f7, float f8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = c3756v.f67260a;
        }
        if ((i7 & 2) != 0) {
            f8 = c3756v.f67261b;
        }
        return c3756v.c(f7, f8);
    }

    public final float a() {
        return this.f67260a;
    }

    public final float b() {
        return this.f67261b;
    }

    @NotNull
    public final C3756v c(float f7, float f8) {
        return new C3756v(f7, f8);
    }

    public final float e() {
        return this.f67261b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3756v)) {
            return false;
        }
        C3756v c3756v = (C3756v) obj;
        return Float.compare(this.f67260a, c3756v.f67260a) == 0 && Float.compare(this.f67261b, c3756v.f67261b) == 0;
    }

    public final float f() {
        return this.f67260a;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f67260a) * 31) + Float.floatToIntBits(this.f67261b);
    }

    @NotNull
    public String toString() {
        return dc.m990(1112203497) + this.f67260a + dc.m997(-720030643) + this.f67261b + ")";
    }
}
