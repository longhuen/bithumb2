package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC6382a {

    /* JADX INFO: renamed from: com.google.android.play.core.integrity.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0886a {

        /* JADX INFO: renamed from: com.google.android.play.core.integrity.a$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0887a {
            public abstract AbstractC0886a a();

            public abstract AbstractC0887a b(long j7);
        }

        public static AbstractC0887a c() {
            Y y7 = new Y();
            y7.c(0);
            return y7;
        }

        abstract int a();

        public abstract long b();
    }

    /* JADX INFO: renamed from: com.google.android.play.core.integrity.a$b */
    public static abstract class b {
        public abstract Task<Integer> a(Activity activity, int i7);

        public abstract String b();
    }

    /* JADX INFO: renamed from: com.google.android.play.core.integrity.a$c */
    public interface c {
        Task<b> a(d dVar);
    }

    /* JADX INFO: renamed from: com.google.android.play.core.integrity.a$d */
    public static abstract class d {

        /* JADX INFO: renamed from: com.google.android.play.core.integrity.a$d$a, reason: collision with other inner class name */
        public static abstract class AbstractC0888a {
            public abstract d a();

            public abstract AbstractC0888a b(@androidx.annotation.P String str);
        }

        public static AbstractC0888a b() {
            return new b0();
        }

        @androidx.annotation.P
        public abstract String a();
    }

    Task<c> a(AbstractC0886a abstractC0886a);
}
