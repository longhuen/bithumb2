package kotlin.text;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MatchGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f144628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final IntRange f144629b;

    public MatchGroup(@NotNull String value, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        this.f144628a = value;
        this.f144629b = range;
    }

    public static /* synthetic */ MatchGroup d(MatchGroup matchGroup, String str, IntRange intRange, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = matchGroup.f144628a;
        }
        if ((i7 & 2) != 0) {
            intRange = matchGroup.f144629b;
        }
        return matchGroup.c(str, intRange);
    }

    @NotNull
    public final String a() {
        return this.f144628a;
    }

    @NotNull
    public final IntRange b() {
        return this.f144629b;
    }

    @NotNull
    public final MatchGroup c(@NotNull String value, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        return new MatchGroup(value, range);
    }

    @NotNull
    public final IntRange e() {
        return this.f144629b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchGroup)) {
            return false;
        }
        MatchGroup matchGroup = (MatchGroup) obj;
        return Intrinsics.g(this.f144628a, matchGroup.f144628a) && Intrinsics.g(this.f144629b, matchGroup.f144629b);
    }

    @NotNull
    public final String f() {
        return this.f144628a;
    }

    public int hashCode() {
        return (this.f144628a.hashCode() * 31) + this.f144629b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchGroup(value=" + this.f144628a + ", range=" + this.f144629b + ')';
    }
}
