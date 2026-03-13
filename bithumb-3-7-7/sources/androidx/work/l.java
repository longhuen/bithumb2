package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f31250c;

    public l(int notificationId, @NonNull Notification notification) {
        this(notificationId, notification, 0);
    }

    public int a() {
        return this.f31249b;
    }

    @NonNull
    public Notification b() {
        return this.f31250c;
    }

    public int c() {
        return this.f31248a;
    }

    public boolean equals(Object o7) {
        if (this == o7) {
            return true;
        }
        if (o7 == null || l.class != o7.getClass()) {
            return false;
        }
        l lVar = (l) o7;
        if (this.f31248a == lVar.f31248a && this.f31249b == lVar.f31249b) {
            return this.f31250c.equals(lVar.f31250c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f31248a * 31) + this.f31249b) * 31) + this.f31250c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f31248a + ", mForegroundServiceType=" + this.f31249b + ", mNotification=" + this.f31250c + '}';
    }

    public l(int notificationId, @NonNull Notification notification, int foregroundServiceType) {
        this.f31248a = notificationId;
        this.f31250c = notification;
        this.f31249b = foregroundServiceType;
    }
}
