package u5;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface h {

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final String f160110a3 = "none";

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final String f160111b3 = "custom";

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final String f160112c3 = "io.reactivex:computation";

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final String f160113d3 = "io.reactivex:io";

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final String f160114e3 = "io.reactivex:new-thread";

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final String f160115f3 = "io.reactivex:trampoline";

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final String f160116g3 = "io.reactivex:single";

    String value();
}
