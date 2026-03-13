package androidx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@C5.c
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@C5.e(C5.a.f5117b)
@Documented
@Retention(RetentionPolicy.CLASS)
@C5.f(allowedTargets = {C5.b.f5122b, C5.b.f5121a, C5.b.f5129i, C5.b.f5130j, C5.b.f5131k, C5.b.f5128h, C5.b.f5125e, C5.b.f5134n})
public @interface W {
    int api() default 1;

    int value() default 1;
}
