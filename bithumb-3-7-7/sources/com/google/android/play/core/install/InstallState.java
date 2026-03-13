package com.google.android.play.core.install;

import O3.c;
import O3.d;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.play.core.internal.C6421h;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InstallState {
    public static InstallState f(@d int i7, long j7, long j8, @c int i8, @NonNull String str) {
        return new b(i7, j7, j8, i8, str);
    }

    public static InstallState g(@NonNull Intent intent, @NonNull C6421h c6421h) {
        c6421h.a("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        c6421h.a("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
        c6421h.a("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
        return new b(intent.getIntExtra("install.status", 0), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("error.code", 0), intent.getStringExtra("package.name"));
    }

    public abstract long a();

    @c
    public abstract int b();

    @d
    public abstract int c();

    public abstract String d();

    public abstract long e();
}
