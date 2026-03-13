package androidx.core.text;

import android.text.Html;
import android.text.Spanned;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.core.text.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1726d {
    @NotNull
    public static final Spanned a(@NotNull String str, int i7, @Nullable Html.ImageGetter imageGetter, @Nullable Html.TagHandler tagHandler) {
        return C1725c.b(str, i7, imageGetter, tagHandler);
    }

    public static /* synthetic */ Spanned b(String str, int i7, Html.ImageGetter imageGetter, Html.TagHandler tagHandler, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 0;
        }
        if ((i8 & 2) != 0) {
            imageGetter = null;
        }
        if ((i8 & 4) != 0) {
            tagHandler = null;
        }
        return C1725c.b(str, i7, imageGetter, tagHandler);
    }

    @NotNull
    public static final String c(@NotNull Spanned spanned, int i7) {
        return C1725c.c(spanned, i7);
    }

    public static /* synthetic */ String d(Spanned spanned, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 0;
        }
        return C1725c.c(spanned, i7);
    }
}
