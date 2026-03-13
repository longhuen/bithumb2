package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l<T> extends WeakReference<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @I5.f
    public final int f145465a;

    public l(T t7, @Nullable ReferenceQueue<T> referenceQueue) {
        super(t7, referenceQueue);
        this.f145465a = t7 != null ? t7.hashCode() : 0;
    }
}
