package androidx.core.text;

import android.text.TextUtils;
import androidx.annotation.InterfaceC1520u;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import androidx.annotation.W;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Locale f18741a = new Locale("", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18742b = "Arab";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18743c = "Hebr";

    @W(17)
    static class a {
        private a() {
        }

        @InterfaceC1520u
        static int a(Locale locale) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
    }

    private H() {
    }

    private static int a(@NonNull Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }

    public static int b(@P Locale locale) {
        return a.a(locale);
    }

    @NonNull
    public static String c(@NonNull String str) {
        return TextUtils.htmlEncode(str);
    }
}
