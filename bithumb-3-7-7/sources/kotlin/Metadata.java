package kotlin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.TYPE})
@InterfaceC7318e0(version = "1.3")
@C5.e(C5.a.f5118c)
@Retention(RetentionPolicy.RUNTIME)
@C5.f(allowedTargets = {C5.b.f5121a})
public @interface Metadata {

    public static final class a {
        @InterfaceC7407l(level = EnumC7411n.f140534a, message = "Bytecode version had no significant use in Kotlin metadata and it will be removed in a future version.")
        public static /* synthetic */ void a() {
        }

        @InterfaceC7318e0(version = "1.2")
        public static /* synthetic */ void b() {
        }

        @InterfaceC7318e0(version = "1.1")
        public static /* synthetic */ void c() {
        }
    }

    @I5.i(name = "bv")
    int[] bv() default {1, 0, 3};

    @I5.i(name = "d1")
    String[] d1() default {};

    @I5.i(name = "d2")
    String[] d2() default {};

    @I5.i(name = "k")
    int k() default 1;

    @I5.i(name = "mv")
    int[] mv() default {};

    @I5.i(name = "pn")
    String pn() default "";

    @I5.i(name = "xi")
    int xi() default 0;

    @I5.i(name = "xs")
    String xs() default "";
}
