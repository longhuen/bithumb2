package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
public enum a {
    NO_ARGUMENTS(false, false, 3, null),
    UNLESS_EMPTY(true, false, 2, null),
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f143319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f143320b;

    a(boolean z7, boolean z8) {
        this.f143319a = z7;
        this.f143320b = z8;
    }

    public final boolean a() {
        return this.f143319a;
    }

    public final boolean b() {
        return this.f143320b;
    }

    /* synthetic */ a(boolean z7, boolean z8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z7, (i7 & 2) != 0 ? false : z8);
    }
}
