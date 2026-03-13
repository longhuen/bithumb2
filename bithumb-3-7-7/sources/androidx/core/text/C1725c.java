package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.InterfaceC1520u;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import androidx.annotation.W;

/* JADX INFO: renamed from: androidx.core.text.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class C1725c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f18773a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18774b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18775c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18776d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18777e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f18778f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f18779g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f18780h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f18781i = 256;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f18782j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f18783k = 63;

    /* JADX INFO: renamed from: androidx.core.text.c$a */
    @W(24)
    static class a {
        private a() {
        }

        @InterfaceC1520u
        static Spanned a(String str, int i7) {
            return Html.fromHtml(str, i7);
        }

        @InterfaceC1520u
        static Spanned b(String str, int i7, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i7, imageGetter, tagHandler);
        }

        @InterfaceC1520u
        static String c(Spanned spanned, int i7) {
            return Html.toHtml(spanned, i7);
        }
    }

    private C1725c() {
    }

    @NonNull
    public static Spanned a(@NonNull String str, int i7) {
        return Build.VERSION.SDK_INT >= 24 ? a.a(str, i7) : Html.fromHtml(str);
    }

    @NonNull
    public static Spanned b(@NonNull String str, int i7, @P Html.ImageGetter imageGetter, @P Html.TagHandler tagHandler) {
        return Build.VERSION.SDK_INT >= 24 ? a.b(str, i7, imageGetter, tagHandler) : Html.fromHtml(str, imageGetter, tagHandler);
    }

    @NonNull
    public static String c(@NonNull Spanned spanned, int i7) {
        return Build.VERSION.SDK_INT >= 24 ? a.c(spanned, i7) : Html.toHtml(spanned);
    }
}
