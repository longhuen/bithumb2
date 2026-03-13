package com.btckorea.bithumb.native_.presentation.smartview.models;

import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f79322b;

    public v(int i7, boolean z7) {
        this.f79321a = i7;
        this.f79322b = z7;
    }

    public static /* synthetic */ v d(v vVar, int i7, boolean z7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = vVar.f79321a;
        }
        if ((i8 & 2) != 0) {
            z7 = vVar.f79322b;
        }
        return vVar.c(i7, z7);
    }

    public final int a() {
        return this.f79321a;
    }

    public final boolean b() {
        return this.f79322b;
    }

    @NotNull
    public final v c(int i7, boolean z7) {
        return new v(i7, z7);
    }

    public final int e() {
        return this.f79321a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f79321a == vVar.f79321a && this.f79322b == vVar.f79322b;
    }

    public final boolean f() {
        return this.f79322b;
    }

    public int hashCode() {
        return (this.f79321a * 31) + androidx.window.embedding.b.a(this.f79322b);
    }

    @NotNull
    public String toString() {
        return dc.m998(2051448703) + this.f79321a + dc.m986(1246632944) + this.f79322b + ")";
    }
}
