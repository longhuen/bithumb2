package androidx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@C5.c
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@C5.e(C5.a.f5117b)
@Documented
@Retention(RetentionPolicy.CLASS)
@C5.f(allowedTargets = {C5.b.f5127g, C5.b.f5126f, C5.b.f5129i, C5.b.f5130j, C5.b.f5131k, C5.b.f5125e, C5.b.f5122b})
public @interface d0 {
    long max() default Long.MAX_VALUE;

    long min() default Long.MIN_VALUE;

    long multiple() default 1;

    long value() default -1;
}
