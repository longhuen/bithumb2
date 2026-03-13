package androidx.core.text;

import android.text.Spanned;
import android.text.SpannedString;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final /* synthetic */ <T> T[] a(Spanned spanned, int i7, int i8) {
        Intrinsics.w(4, "T");
        return (T[]) spanned.getSpans(i7, i8, Object.class);
    }

    public static /* synthetic */ Object[] b(Spanned spanned, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 0;
        }
        if ((i9 & 2) != 0) {
            i8 = spanned.length();
        }
        Intrinsics.w(4, "T");
        return spanned.getSpans(i7, i8, Object.class);
    }

    @NotNull
    public static final Spanned c(@NotNull CharSequence charSequence) {
        return SpannedString.valueOf(charSequence);
    }
}
