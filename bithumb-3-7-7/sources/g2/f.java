package g2;

import com.appsflyer.internal.C2236z;
import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f130614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f130615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f130616c;

    public interface a {
        void a(@NotNull f fVar);
    }

    public f(int i7, int i8, long j7) {
        this.f130614a = i7;
        this.f130615b = i8;
        this.f130616c = j7;
    }

    public static /* synthetic */ f e(f fVar, int i7, int i8, long j7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = fVar.f130614a;
        }
        if ((i9 & 2) != 0) {
            i8 = fVar.f130615b;
        }
        if ((i9 & 4) != 0) {
            j7 = fVar.f130616c;
        }
        return fVar.d(i7, i8, j7);
    }

    public final int a() {
        return this.f130614a;
    }

    public final int b() {
        return this.f130615b;
    }

    public final long c() {
        return this.f130616c;
    }

    @NotNull
    public final f d(int i7, int i8, long j7) {
        return new f(i7, i8, j7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f130614a == fVar.f130614a && this.f130615b == fVar.f130615b && this.f130616c == fVar.f130616c;
    }

    public final long f() {
        return this.f130616c;
    }

    public final int g() {
        return this.f130615b;
    }

    public final int h() {
        return this.f130614a;
    }

    public int hashCode() {
        return (((this.f130614a * 31) + this.f130615b) * 31) + C2236z.a(this.f130616c);
    }

    @NotNull
    public String toString() {
        return dc.m998(2051182103) + this.f130614a + dc.m990(1112031385) + this.f130615b + dc.m997(-720616355) + this.f130616c + ")";
    }
}
