package com.btckorea.bithumb.native_.presentation.members.views;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g implements InputFilter {
    public abstract boolean a(char c7);

    @Override // android.text.InputFilter
    @Nullable
    public CharSequence filter(@NotNull CharSequence source, int i7, int i8, @NotNull Spanned dest, int i9, int i10) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        StringBuilder sb = new StringBuilder(i8 - i7);
        boolean z7 = true;
        for (int i11 = i7; i11 < i8; i11++) {
            Character chE7 = O.E7(source, i11);
            if (chE7 == null) {
                return null;
            }
            char cCharValue = chE7.charValue();
            if (a(cCharValue)) {
                sb.append(cCharValue);
            } else {
                z7 = false;
            }
        }
        if (z7) {
            return null;
        }
        if (!(source instanceof Spanned)) {
            return sb;
        }
        SpannableString spannableString = new SpannableString(sb);
        TextUtils.copySpansFrom((Spanned) source, i7, sb.length(), null, spannableString, 0);
        return spannableString;
    }
}
