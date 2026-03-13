package y5;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@A5.c(applicableTo = Number.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface f {

    public static class a implements A5.f<f> {
        @Override // A5.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public A5.g a(f fVar, Object obj) {
            if (!(obj instanceof Number)) {
                return A5.g.NEVER;
            }
            Number number = (Number) obj;
            return (!(number instanceof Long) ? !(!(number instanceof Double) ? !(!(number instanceof Float) ? number.intValue() < 0 : number.floatValue() < 0.0f) : number.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : number.longValue() < 0) ? A5.g.ALWAYS : A5.g.NEVER;
        }
    }

    A5.g when() default A5.g.ALWAYS;
}
