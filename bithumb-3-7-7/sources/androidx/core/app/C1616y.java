package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.core.app.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1616y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Configuration f17965b;

    public C1616y(boolean z7) {
        this.f17964a = z7;
        this.f17965b = null;
    }

    @NonNull
    @androidx.annotation.W(26)
    public Configuration a() {
        Configuration configuration = this.f17965b;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("MultiWindowModeChangedInfo must be constructed with the constructor that takes a Configuration to call getNewConfig(). Are you running on an API 26 or higher device that makes this information available?");
    }

    public boolean b() {
        return this.f17964a;
    }

    @androidx.annotation.W(26)
    public C1616y(boolean z7, @NonNull Configuration configuration) {
        this.f17964a = z7;
        this.f17965b = configuration;
    }
}
