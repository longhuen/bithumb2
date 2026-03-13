package org.intellij.lang.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface a {

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    @t6.c
    public static final String f151558V2 = "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    /* JADX INFO: renamed from: W2, reason: collision with root package name */
    @t6.c
    public static final String f151559W2 = "this";

    /* JADX INFO: renamed from: X2, reason: collision with root package name */
    @t6.c
    public static final String f151560X2 = "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    /* JADX INFO: renamed from: Y2, reason: collision with root package name */
    @t6.c
    public static final String f151561Y2 = "The return value of this method";

    /* JADX INFO: renamed from: Z2, reason: collision with root package name */
    @t6.c
    public static final String f151562Z2 = "this";

    String source() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    boolean sourceIsContainer() default false;

    String target() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    boolean targetIsContainer() default false;
}
