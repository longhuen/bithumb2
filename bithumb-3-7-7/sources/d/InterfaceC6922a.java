package d;

import C5.e;
import C5.f;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.InterfaceC7407l;
import kotlin.Z;

/* JADX INFO: renamed from: d.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE})
@InterfaceC7407l(message = "This annotation has been replaced by `@RequiresOptIn`", replaceWith = @Z(expression = "RequiresOptIn", imports = {"androidx.annotation.RequiresOptIn"}))
@e(C5.a.f5117b)
@Retention(RetentionPolicy.CLASS)
@f(allowedTargets = {C5.b.f5122b})
public @interface InterfaceC6922a {

    /* JADX INFO: renamed from: d.a$a, reason: collision with other inner class name */
    public enum EnumC1018a {
        WARNING,
        ERROR
    }

    EnumC1018a level() default EnumC1018a.ERROR;
}
