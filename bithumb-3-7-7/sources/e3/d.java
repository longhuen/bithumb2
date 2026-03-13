package e3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface d {

    /* JADX INFO: renamed from: S2, reason: collision with root package name */
    public static final int f130456S2 = 0;

    /* JADX INFO: renamed from: T2, reason: collision with root package name */
    public static final int f130457T2 = 1;

    /* JADX INFO: renamed from: U2, reason: collision with root package name */
    public static final int f130458U2 = 2;

    boolean memoizeStaticMethod() default false;

    int override() default 0;

    boolean skipStaticMethod() default false;

    String staticMethodName() default "";
}
