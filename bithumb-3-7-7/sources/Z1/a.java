package Z1;

import Z3.c;
import com.xshield.dc;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("highPrice")
    private final float f7603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("lowPrice")
    private final float f7604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("openPrice")
    private final float f7605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c("closePrice")
    private final float f7606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f7607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f7608f;

    public a(float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f7603a = f7;
        this.f7604b = f8;
        this.f7605c = f9;
        this.f7606d = f10;
        this.f7607e = f11;
        this.f7608f = f12;
    }

    public static /* synthetic */ a h(a aVar, float f7, float f8, float f9, float f10, float f11, float f12, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = aVar.f7603a;
        }
        if ((i7 & 2) != 0) {
            f8 = aVar.f7604b;
        }
        float f13 = f8;
        if ((i7 & 4) != 0) {
            f9 = aVar.f7605c;
        }
        float f14 = f9;
        if ((i7 & 8) != 0) {
            f10 = aVar.f7606d;
        }
        float f15 = f10;
        if ((i7 & 16) != 0) {
            f11 = aVar.f7607e;
        }
        float f16 = f11;
        if ((i7 & 32) != 0) {
            f12 = aVar.f7608f;
        }
        return aVar.g(f7, f13, f14, f15, f16, f12);
    }

    public final float a() {
        return this.f7603a;
    }

    public final float b() {
        return this.f7604b;
    }

    public final float c() {
        return this.f7605c;
    }

    public final float d() {
        return this.f7606d;
    }

    public final float e() {
        return this.f7607e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f7603a, aVar.f7603a) == 0 && Float.compare(this.f7604b, aVar.f7604b) == 0 && Float.compare(this.f7605c, aVar.f7605c) == 0 && Float.compare(this.f7606d, aVar.f7606d) == 0 && Float.compare(this.f7607e, aVar.f7607e) == 0 && Float.compare(this.f7608f, aVar.f7608f) == 0;
    }

    public final float f() {
        return this.f7608f;
    }

    @NotNull
    public final a g(float f7, float f8, float f9, float f10, float f11, float f12) {
        return new a(f7, f8, f9, f10, f11, f12);
    }

    public int hashCode() {
        return (((((((((Float.floatToIntBits(this.f7603a) * 31) + Float.floatToIntBits(this.f7604b)) * 31) + Float.floatToIntBits(this.f7605c)) * 31) + Float.floatToIntBits(this.f7606d)) * 31) + Float.floatToIntBits(this.f7607e)) * 31) + Float.floatToIntBits(this.f7608f);
    }

    public final float i() {
        return this.f7607e;
    }

    public final float j() {
        return this.f7608f;
    }

    public final float k() {
        return this.f7606d;
    }

    public final float l() {
        return this.f7603a;
    }

    public final float m() {
        return this.f7604b;
    }

    public final float n() {
        return this.f7605c;
    }

    @NotNull
    public String toString() {
        return dc.m990(1112038489) + this.f7603a + dc.m997(-719877915) + this.f7604b + dc.m996(-61966174) + this.f7605c + dc.m998(2051183783) + this.f7606d + dc.m986(1247715480) + this.f7607e + dc.m996(-60913190) + this.f7608f + ")";
    }

    public /* synthetic */ a(float f7, float f8, float f9, float f10, float f11, float f12, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(f7, f8, f9, f10, (i7 & 16) != 0 ? 0.0f : f11, (i7 & 32) != 0 ? 0.0f : f12);
    }
}
