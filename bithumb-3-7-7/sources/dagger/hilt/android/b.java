package dagger.hilt.android;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.TYPE})
@dagger.hilt.d
public @interface b {
    Class<?> value() default Void.class;
}
