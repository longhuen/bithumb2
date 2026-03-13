package R5;

import com.xshield.dc;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7256b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7254d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final e f7253c = new e(-1, -1);

    public static final class a {
        private a() {
        }

        @NotNull
        public final e a() {
            return e.f7253c;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(int i7, int i8) {
        this.f7255a = i7;
        this.f7256b = i8;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f7255a == eVar.f7255a && this.f7256b == eVar.f7256b;
    }

    public int hashCode() {
        return (this.f7255a * 31) + this.f7256b;
    }

    @NotNull
    public String toString() {
        return dc.m996(-60027126) + this.f7255a + dc.m996(-60027254) + this.f7256b + dc.m990(1113310649);
    }
}
