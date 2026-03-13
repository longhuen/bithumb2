package V4;

import android.os.Looper;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Thread f7435a;

    private c() {
    }

    public static void a() {
        if (!b()) {
            throw new IllegalStateException(dc.m985(-86150628));
        }
    }

    public static boolean b() {
        if (f7435a == null) {
            f7435a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == f7435a;
    }
}
