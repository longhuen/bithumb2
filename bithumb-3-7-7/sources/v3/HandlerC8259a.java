package v3;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: v3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerC8259a extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f160680a;

    public HandlerC8259a() {
        this.f160680a = Looper.getMainLooper();
    }

    public HandlerC8259a(Looper looper) {
        super(looper);
        this.f160680a = Looper.getMainLooper();
    }
}
