package com.scichart.charting.numerics.labelProviders;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static SimpleDateFormat a(String str, Locale locale, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat;
    }

    public static A b(String str, Locale locale, TimeZone timeZone) {
        return new A(a(str, locale, timeZone));
    }

    public static A[] c(String[] strArr, Locale locale, TimeZone timeZone) {
        A[] aArr = new A[strArr.length];
        for (int i7 = 0; i7 < strArr.length; i7++) {
            aArr[i7] = b(strArr[i7], locale, timeZone);
        }
        return aArr;
    }
}
