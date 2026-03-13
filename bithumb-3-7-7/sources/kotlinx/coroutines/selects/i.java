package kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f146684a = AtomicLongFieldUpdater.newUpdater(i.class, "number");

    @NotNull
    private volatile /* synthetic */ long number = 1;

    public final long a() {
        return f146684a.incrementAndGet(this);
    }
}
