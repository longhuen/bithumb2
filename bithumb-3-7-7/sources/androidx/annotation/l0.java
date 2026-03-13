package androidx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@C5.c
@C5.e(C5.a.f5117b)
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface l0 {

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    @NotNull
    public static final a f8082t1 = a.f8087a;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final int f8083u1 = 2;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final int f8084v1 = 3;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final int f8085w1 = 4;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final int f8086x1 = 5;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f8087a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f8088b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f8089c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f8090d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f8091e = 5;

        private a() {
        }
    }

    int otherwise() default 2;
}
