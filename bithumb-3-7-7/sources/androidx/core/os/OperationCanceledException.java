package androidx.core.os;

import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(@P String str) {
        super(androidx.core.util.s.f(str, "The operation has been canceled."));
    }
}
