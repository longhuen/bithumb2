package kotlinx.coroutines.scheduling;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f146637a = new h();

    private h() {
    }

    @Override // kotlinx.coroutines.scheduling.j
    public long a() {
        return System.nanoTime();
    }
}
