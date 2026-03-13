package y5;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@A5.c
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface g {

    public static class a implements A5.f<g> {
        @Override // A5.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public A5.g a(g gVar, Object obj) {
            return obj == null ? A5.g.NEVER : A5.g.ALWAYS;
        }
    }

    A5.g when() default A5.g.ALWAYS;
}
