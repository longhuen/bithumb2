package R4;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface b {
    int flags();

    String group();

    String helpFile() default "";

    String hint() default "";

    String name();

    int nbInput();

    int nbOptInput();

    int nbOutput();
}
