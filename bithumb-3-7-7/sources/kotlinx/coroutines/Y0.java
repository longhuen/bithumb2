package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.C7656x;
import kotlinx.coroutines.internal.C7658z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class Y0 extends C7656x implements F0 {
    @NotNull
    public final String J0(@NotNull String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        boolean z7 = true;
        for (C7658z c7658zR0 = (C7658z) q0(); !Intrinsics.g(c7658zR0, this); c7658zR0 = c7658zR0.r0()) {
            if (c7658zR0 instanceof S0) {
                S0 s02 = (S0) c7658zR0;
                if (z7) {
                    z7 = false;
                } else {
                    sb.append(", ");
                }
                sb.append(s02);
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // kotlinx.coroutines.F0
    public boolean f() {
        return true;
    }

    @Override // kotlinx.coroutines.F0
    @NotNull
    public Y0 g() {
        return this;
    }

    @Override // kotlinx.coroutines.internal.C7658z
    @NotNull
    public String toString() {
        return super.toString();
    }
}
