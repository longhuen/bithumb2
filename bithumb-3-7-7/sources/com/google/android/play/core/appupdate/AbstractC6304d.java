package com.google.android.play.core.appupdate;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.android.play.core.appupdate.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6304d {

    /* JADX INFO: renamed from: com.google.android.play.core.appupdate.d$a */
    public static abstract class a {
        @NonNull
        public abstract AbstractC6304d a();

        @NonNull
        public abstract a b(boolean z7);

        @NonNull
        public abstract a c(@O3.b int i7);
    }

    @NonNull
    public static AbstractC6304d c(@O3.b int i7) {
        return d(i7).a();
    }

    @NonNull
    public static a d(@O3.b int i7) {
        y yVar = new y();
        yVar.c(i7);
        yVar.b(false);
        return yVar;
    }

    public abstract boolean a();

    @O3.b
    public abstract int b();
}
