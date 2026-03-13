package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final g f141936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f141937b;

    public h(@NotNull g qualifier, boolean z7) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.f141936a = qualifier;
        this.f141937b = z7;
    }

    public static /* synthetic */ h b(h hVar, g gVar, boolean z7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            gVar = hVar.f141936a;
        }
        if ((i7 & 2) != 0) {
            z7 = hVar.f141937b;
        }
        return hVar.a(gVar, z7);
    }

    @NotNull
    public final h a(@NotNull g qualifier, boolean z7) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new h(qualifier, z7);
    }

    @NotNull
    public final g c() {
        return this.f141936a;
    }

    public final boolean d() {
        return this.f141937b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.g(this.f141936a, hVar.f141936a) && this.f141937b == hVar.f141937b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        g gVar = this.f141936a;
        int iHashCode = (gVar != null ? gVar.hashCode() : 0) * 31;
        boolean z7 = this.f141937b;
        ?? r12 = z7;
        if (z7) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    @NotNull
    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f141936a + ", isForWarningOnly=" + this.f141937b + ")";
    }

    public /* synthetic */ h(g gVar, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i7 & 2) != 0 ? false : z7);
    }
}
