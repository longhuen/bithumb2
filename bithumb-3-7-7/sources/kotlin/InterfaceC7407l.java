package kotlin;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: kotlin.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
@C5.c
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
@C5.f(allowedTargets = {C5.b.f5121a, C5.b.f5129i, C5.b.f5124d, C5.b.f5122b, C5.b.f5128h, C5.b.f5131k, C5.b.f5130j, C5.b.f5135o})
public @interface InterfaceC7407l {
    EnumC7411n level() default EnumC7411n.f140534a;

    String message();

    Z replaceWith() default @Z(expression = "", imports = {});
}
