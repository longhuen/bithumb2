package G1;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f5345a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static c f5346b;

    private a() {
    }

    @NotNull
    public final c b() {
        c cVar = f5346b;
        if (cVar == null) {
            synchronized (this) {
                cVar = f5346b;
                if (cVar == null) {
                    cVar = new c();
                    f5346b = cVar;
                }
            }
        }
        return cVar;
    }

    private final void a() {
    }
}
