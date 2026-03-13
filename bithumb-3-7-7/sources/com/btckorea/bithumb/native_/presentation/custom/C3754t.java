package com.btckorea.bithumb.native_.presentation.custom;

import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.btckorea.bithumb.native_.presentation.custom.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3754t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f67196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f67197b;

    public C3754t(float f7, float f8) {
        this.f67196a = f7;
        this.f67197b = f8;
    }

    public static /* synthetic */ C3754t d(C3754t c3754t, float f7, float f8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = c3754t.f67196a;
        }
        if ((i7 & 2) != 0) {
            f8 = c3754t.f67197b;
        }
        return c3754t.c(f7, f8);
    }

    public final float a() {
        return this.f67196a;
    }

    public final float b() {
        return this.f67197b;
    }

    @NotNull
    public final C3754t c(float f7, float f8) {
        return new C3754t(f7, f8);
    }

    public final float e() {
        return this.f67197b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3754t)) {
            return false;
        }
        C3754t c3754t = (C3754t) obj;
        return Float.compare(this.f67196a, c3754t.f67196a) == 0 && Float.compare(this.f67197b, c3754t.f67197b) == 0;
    }

    public final float f() {
        return this.f67196a;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f67196a) * 31) + Float.floatToIntBits(this.f67197b);
    }

    @NotNull
    public String toString() {
        return dc.m990(1112152497) + this.f67196a + dc.m990(1112152729) + this.f67197b + ")";
    }
}
