package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Configuration f17794b;

    public a0(boolean z7) {
        this.f17793a = z7;
        this.f17794b = null;
    }

    @NonNull
    @androidx.annotation.W(26)
    public Configuration a() {
        Configuration configuration = this.f17794b;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("PictureInPictureModeChangedInfo must be constructed with the constructor that takes a Configuration to call getNewConfig(). Are you running on an API 26 or higher device that makes this information available?");
    }

    public boolean b() {
        return this.f17793a;
    }

    @androidx.annotation.W(26)
    public a0(boolean z7, @NonNull Configuration configuration) {
        this.f17793a = z7;
        this.f17794b = configuration;
    }
}
