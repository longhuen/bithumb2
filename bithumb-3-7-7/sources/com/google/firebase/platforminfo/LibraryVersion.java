package com.google.firebase.platforminfo;

import com.google.auto.value.AutoValue;
import y5.g;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
abstract class LibraryVersion {
    LibraryVersion() {
    }

    static LibraryVersion create(String str, String str2) {
        return new AutoValue_LibraryVersion(str, str2);
    }

    @g
    public abstract String getLibraryName();

    @g
    public abstract String getVersion();
}
