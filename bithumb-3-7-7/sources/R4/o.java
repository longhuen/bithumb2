package R4;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface o {
    double defaultValue();

    double max();

    double min();

    String paramName();

    int precision();

    double suggested_end();

    double suggested_increment();

    double suggested_start();
}
