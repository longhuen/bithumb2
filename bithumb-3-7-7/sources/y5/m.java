package y5;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes5.dex */
@A5.e
@o("RegEx")
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface m {

    public static class a implements A5.f<m> {
        @Override // A5.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public A5.g a(m mVar, Object obj) {
            if (!(obj instanceof String)) {
                return A5.g.NEVER;
            }
            try {
                Pattern.compile((String) obj);
                return A5.g.ALWAYS;
            } catch (PatternSyntaxException unused) {
                return A5.g.NEVER;
            }
        }
    }

    A5.g when() default A5.g.ALWAYS;
}
