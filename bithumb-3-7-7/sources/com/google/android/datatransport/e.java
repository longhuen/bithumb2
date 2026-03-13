package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93239a;

    private e(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f93239a = str;
    }

    public static e b(@NonNull String str) {
        return new e(str);
    }

    public String a() {
        return this.f93239a;
    }

    public boolean equals(@P Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f93239a.equals(((e) obj).f93239a);
        }
        return false;
    }

    public int hashCode() {
        return this.f93239a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f93239a + "\"}";
    }
}
