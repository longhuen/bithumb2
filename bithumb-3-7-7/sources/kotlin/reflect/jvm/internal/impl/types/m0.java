package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public enum m0 {
    INVARIANT("", true, true, 0),
    IN_VARIANCE("in", true, false, -1),
    OUT_VARIANCE("out", false, true, 1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f144104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f144105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f144106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f144107d;

    m0(String str, boolean z7, boolean z8, int i7) {
        this.f144104a = str;
        this.f144105b = z7;
        this.f144106c = z8;
        this.f144107d = i7;
    }

    public final boolean a() {
        return this.f144106c;
    }

    @NotNull
    public final String b() {
        return this.f144104a;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f144104a;
    }
}
