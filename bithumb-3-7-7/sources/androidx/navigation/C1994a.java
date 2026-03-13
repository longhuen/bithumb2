package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.navigation.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1994a implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Bundle f23351b = new Bundle();

    public C1994a(int i7) {
        this.f23350a = i7;
    }

    public static /* synthetic */ C1994a e(C1994a c1994a, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = c1994a.b();
        }
        return c1994a.d(i7);
    }

    @Override // androidx.navigation.H
    @NotNull
    public Bundle a() {
        return this.f23351b;
    }

    @Override // androidx.navigation.H
    public int b() {
        return this.f23350a;
    }

    public final int c() {
        return b();
    }

    @NotNull
    public final C1994a d(int i7) {
        return new C1994a(i7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Intrinsics.g(C1994a.class, obj.getClass()) && b() == ((C1994a) obj).b();
    }

    public int hashCode() {
        return 31 + b();
    }

    @NotNull
    public String toString() {
        return "ActionOnlyNavDirections(actionId=" + b() + ')';
    }
}
