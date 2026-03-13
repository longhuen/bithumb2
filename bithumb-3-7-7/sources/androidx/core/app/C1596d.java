package androidx.core.app;

import android.app.ActivityManager;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.core.app.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1596d {
    private C1596d() {
    }

    public static boolean a(@NonNull ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
