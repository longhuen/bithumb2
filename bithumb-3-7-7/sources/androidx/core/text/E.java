package androidx.core.text;

import android.text.TextUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class E {
    @NotNull
    public static final String a(@NotNull String str) {
        return TextUtils.htmlEncode(str);
    }
}
