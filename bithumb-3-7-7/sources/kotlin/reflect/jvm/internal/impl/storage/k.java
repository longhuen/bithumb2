package kotlin.reflect.jvm.internal.impl.storage;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f143921a = a.f143922a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f143922a = new a();

        private a() {
        }

        @NotNull
        public final d a(@Nullable Runnable runnable) {
            return runnable != null ? new c(runnable) : new d(null, 1, null);
        }
    }

    void lock();

    void unlock();
}
