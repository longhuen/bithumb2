package G1;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.squareup.otto.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final Handler f5349j = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(c cVar, Object obj) {
        super.i(obj);
    }

    @Override // com.squareup.otto.b
    public void i(@Nullable final Object obj) {
        if (obj != null) {
            if (Intrinsics.g(Looper.myLooper(), Looper.getMainLooper())) {
                super.i(obj);
            } else {
                this.f5349j.post(new Runnable() { // from class: G1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.n(this.f5347a, obj);
                    }
                });
            }
        }
    }
}
