package com.google.android.play.core.internal;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.play.core.internal.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6422h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f101092a;

    public C6422h0(Context context) {
        this.f101092a = context;
    }

    private static String b(Locale locale) {
        String strConcat;
        String strValueOf = String.valueOf(locale.getLanguage());
        if (locale.getCountry().isEmpty()) {
            strConcat = "";
        } else {
            String strValueOf2 = String.valueOf(locale.getCountry());
            strConcat = strValueOf2.length() != 0 ? "_".concat(strValueOf2) : new String("_");
        }
        String strValueOf3 = String.valueOf(strConcat);
        return strValueOf3.length() != 0 ? strValueOf.concat(strValueOf3) : new String(strValueOf);
    }

    public final List a() {
        Configuration configuration = this.f101092a.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT < 24) {
            return Collections.singletonList(b(configuration.locale));
        }
        LocaleList locales = configuration.getLocales();
        ArrayList arrayList = new ArrayList(locales.size());
        for (int i7 = 0; i7 < locales.size(); i7++) {
            arrayList.add(b(locales.get(i7)));
        }
        return arrayList;
    }
}
