package androidx.core.content;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class L {

    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static a f17995b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0115a f17996a = new C0115a();

        /* JADX INFO: renamed from: androidx.core.content.L$a$a, reason: collision with other inner class name */
        private static class C0115a {
            C0115a() {
            }

            public void a(@NonNull SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        @Deprecated
        public static a b() {
            if (f17995b == null) {
                f17995b = new a();
            }
            return f17995b;
        }

        @Deprecated
        public void a(@NonNull SharedPreferences.Editor editor) {
            this.f17996a.a(editor);
        }
    }

    private L() {
    }
}
