package org.koin.core.definition;

import com.xshield.dc;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f153918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f153919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f153920c;

    public g() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ g e(g gVar, boolean z7, boolean z8, boolean z9, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z7 = gVar.f153918a;
        }
        if ((i7 & 2) != 0) {
            z8 = gVar.f153919b;
        }
        if ((i7 & 4) != 0) {
            z9 = gVar.f153920c;
        }
        return gVar.d(z7, z8, z9);
    }

    public final boolean a() {
        return this.f153918a;
    }

    public final boolean b() {
        return this.f153919b;
    }

    public final boolean c() {
        return this.f153920c;
    }

    @NotNull
    public final g d(boolean z7, boolean z8, boolean z9) {
        return new g(z7, z8, z9);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f153918a == gVar.f153918a && this.f153919b == gVar.f153919b && this.f153920c == gVar.f153920c;
    }

    public final boolean f() {
        return this.f153919b;
    }

    public final boolean g() {
        return this.f153918a;
    }

    public final boolean h() {
        return this.f153920c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean z7 = this.f153918a;
        ?? r02 = z7;
        if (z7) {
            r02 = 1;
        }
        int i7 = r02 * 31;
        boolean z8 = this.f153919b;
        ?? r22 = z8;
        if (z8) {
            r22 = 1;
        }
        int i8 = (i7 + r22) * 31;
        boolean z9 = this.f153920c;
        return i8 + (z9 ? 1 : z9);
    }

    public final void i(boolean z7) {
        this.f153918a = z7;
    }

    public final void j(boolean z7) {
        this.f153920c = z7;
    }

    public final void k(boolean z7) {
        this.f153919b = z7;
    }

    @NotNull
    public String toString() {
        return dc.m997(-718906131) + this.f153918a + dc.m985(-86090724) + this.f153919b + dc.m990(1115261553) + this.f153920c + dc.m990(1113310649);
    }

    public g(boolean z7, boolean z8, boolean z9) {
        this.f153918a = z7;
        this.f153919b = z8;
        this.f153920c = z9;
    }

    public /* synthetic */ g(boolean z7, boolean z8, boolean z9, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z7, (i7 & 2) != 0 ? false : z8, (i7 & 4) != 0 ? false : z9);
    }
}
