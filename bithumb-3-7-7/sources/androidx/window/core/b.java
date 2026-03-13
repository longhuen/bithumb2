package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30327d;

    public b(int i7, int i8, int i9, int i10) {
        this.f30324a = i7;
        this.f30325b = i8;
        this.f30326c = i9;
        this.f30327d = i10;
    }

    public final int a() {
        return this.f30327d;
    }

    public final int b() {
        return this.f30327d - this.f30325b;
    }

    public final int c() {
        return this.f30324a;
    }

    public final int d() {
        return this.f30326c;
    }

    public final int e() {
        return this.f30325b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.g(b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        b bVar = (b) obj;
        return this.f30324a == bVar.f30324a && this.f30325b == bVar.f30325b && this.f30326c == bVar.f30326c && this.f30327d == bVar.f30327d;
    }

    public final int f() {
        return this.f30326c - this.f30324a;
    }

    public final boolean g() {
        return b() == 0 || f() == 0;
    }

    public final boolean h() {
        return b() == 0 && f() == 0;
    }

    public int hashCode() {
        return (((((this.f30324a * 31) + this.f30325b) * 31) + this.f30326c) * 31) + this.f30327d;
    }

    @NotNull
    public final Rect i() {
        return new Rect(this.f30324a, this.f30325b, this.f30326c, this.f30327d);
    }

    @NotNull
    public String toString() {
        return ((Object) b.class.getSimpleName()) + " { [" + this.f30324a + ',' + this.f30325b + ',' + this.f30326c + ',' + this.f30327d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }
}
