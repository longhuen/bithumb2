package r5;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
@dagger.f
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface i {
    String value();
}
