package org.apache.commons.lang3.text;

import java.util.Formattable;
import java.util.Formatter;
import org.apache.commons.lang3.o;
import org.apache.commons.lang3.v;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f151138a = "%s";

    public static Formatter a(CharSequence charSequence, Formatter formatter, int i7, int i8, int i9) {
        return c(charSequence, formatter, i7, i8, i9, ' ', null);
    }

    public static Formatter b(CharSequence charSequence, Formatter formatter, int i7, int i8, int i9, char c7) {
        return c(charSequence, formatter, i7, i8, i9, c7, null);
    }

    public static Formatter c(CharSequence charSequence, Formatter formatter, int i7, int i8, int i9, char c7, CharSequence charSequence2) {
        v.l(charSequence2 == null || i9 < 0 || charSequence2.length() <= i9, "Specified ellipsis '%1$s' exceeds precision of %2$s", charSequence2, Integer.valueOf(i9));
        StringBuilder sb = new StringBuilder(charSequence);
        if (i9 >= 0 && i9 < charSequence.length()) {
            CharSequence charSequence3 = (CharSequence) o.e(charSequence2, "");
            sb.replace(i9 - charSequence3.length(), charSequence.length(), charSequence3.toString());
        }
        boolean z7 = (i7 & 1) == 1;
        for (int length = sb.length(); length < i8; length++) {
            sb.insert(z7 ? length : 0, c7);
        }
        formatter.format(sb.toString(), new Object[0]);
        return formatter;
    }

    public static Formatter d(CharSequence charSequence, Formatter formatter, int i7, int i8, int i9, CharSequence charSequence2) {
        return c(charSequence, formatter, i7, i8, i9, ' ', charSequence2);
    }

    public static String e(Formattable formattable) {
        return String.format(f151138a, formattable);
    }
}
