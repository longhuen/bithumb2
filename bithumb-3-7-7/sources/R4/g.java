package R4;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface g {
    int defaultValue();

    int max();

    int min();

    String paramName();

    int suggested_end();

    int suggested_increment();

    int suggested_start();
}
