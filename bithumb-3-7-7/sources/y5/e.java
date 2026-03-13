package y5;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@A5.c(applicableTo = String.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface e {

    public static class a implements A5.f<e> {
        @Override // A5.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public A5.g a(e eVar, Object obj) {
            return Pattern.compile(eVar.value(), eVar.flags()).matcher((String) obj).matches() ? A5.g.ALWAYS : A5.g.NEVER;
        }
    }

    int flags() default 0;

    @m
    String value();
}
