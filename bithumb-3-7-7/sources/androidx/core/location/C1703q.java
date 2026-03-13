package androidx.core.location;

import android.location.Location;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.core.location.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1703q {
    public static final double a(@NotNull Location location) {
        return location.getLatitude();
    }

    public static final double b(@NotNull Location location) {
        return location.getLongitude();
    }
}
