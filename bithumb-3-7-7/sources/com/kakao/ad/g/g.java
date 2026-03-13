package com.kakao.ad.g;

import android.content.Context;
import android.content.pm.PackageManager;
import com.scichart.core.utility.r;

/* JADX INFO: loaded from: classes4.dex */
final class g {
    public static String a(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Object obj : (Object[]) PackageManager.class.getMethod("getSystemAvailableFeatures", null).invoke(context.getPackageManager(), null)) {
                String str = (String) obj.getClass().getField("name").get(obj);
                if (str != null) {
                    sb.append(str);
                } else {
                    String str2 = (String) obj.getClass().getMethod("getGlEsVersion", null).invoke(obj, null);
                    sb.append("GLEsVersion=");
                    sb.append(str2);
                }
                sb.append(r.f125598a);
            }
        } catch (Throwable th) {
            sb.append("Could not retrieve data: ");
            sb.append(th.getMessage());
        }
        return sb.toString();
    }
}
