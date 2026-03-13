package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.play.core.splitinstall.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6453f {
    public static AbstractC6453f b(int i7, @T3.b int i8, @T3.a int i9, long j7, long j8, List<String> list, List<String> list2) {
        if (i8 != 8) {
            return new C6455h(i7, i8, i9, j7, j8, list, list2, null, null);
        }
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    public static AbstractC6453f n(Bundle bundle) {
        return new C6455h(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public abstract long a();

    @T3.a
    public abstract int c();

    public boolean d() {
        int i7 = i();
        return i7 == 0 || i7 == 5 || i7 == 6 || i7 == 7;
    }

    @NonNull
    public List<String> e() {
        return k() != null ? new ArrayList(k()) : new ArrayList();
    }

    @NonNull
    public List<String> f() {
        return l() != null ? new ArrayList(l()) : new ArrayList();
    }

    @androidx.annotation.P
    @Deprecated
    public abstract PendingIntent g();

    public abstract int h();

    @T3.b
    public abstract int i();

    public abstract long j();

    @androidx.annotation.P
    abstract List k();

    @androidx.annotation.P
    abstract List l();

    @androidx.annotation.P
    abstract List m();
}
