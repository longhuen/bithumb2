package U3;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public interface a<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
