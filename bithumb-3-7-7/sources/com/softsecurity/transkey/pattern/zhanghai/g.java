package com.softsecurity.transkey.pattern.zhanghai;

import android.annotation.TargetApi;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private /* synthetic */ g() {
    }

    public static String a(Object obj) {
        String str = (String) obj;
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '8');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'k');
        }
        return new String(cArr);
    }

    @TargetApi(16)
    public static void b(View view, CharSequence charSequence) {
        view.announceForAccessibility(charSequence);
    }
}
