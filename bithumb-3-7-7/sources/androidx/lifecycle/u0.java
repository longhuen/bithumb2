package androidx.lifecycle;

import androidx.annotation.b0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, n0> f22628a = new LinkedHashMap();

    public final void a() {
        Iterator<n0> it = this.f22628a.values().iterator();
        while (it.hasNext()) {
            it.next().r();
        }
        this.f22628a.clear();
    }

    @androidx.annotation.b0({b0.a.LIBRARY_GROUP})
    @Nullable
    public final n0 b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f22628a.get(key);
    }

    @androidx.annotation.b0({b0.a.LIBRARY_GROUP})
    @NotNull
    public final Set<String> c() {
        return new HashSet(this.f22628a.keySet());
    }

    @androidx.annotation.b0({b0.a.LIBRARY_GROUP})
    public final void d(@NotNull String key, @NotNull n0 viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        n0 n0VarPut = this.f22628a.put(key, viewModel);
        if (n0VarPut != null) {
            n0VarPut.u();
        }
    }
}
