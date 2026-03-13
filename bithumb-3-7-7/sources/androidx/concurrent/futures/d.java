package androidx.concurrent.futures;

import androidx.annotation.b0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP})
public enum d implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}
