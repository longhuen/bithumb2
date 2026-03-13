package com.kakao.ad.g;

import com.scichart.core.utility.r;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
final class l {
    public static String a(Class<?> cls) {
        StringBuilder sb = new StringBuilder();
        for (Method method : cls.getMethods()) {
            if (method.getParameterTypes().length == 0 && ((method.getName().startsWith("get") || method.getName().startsWith("is")) && !method.getName().equals("getClass"))) {
                try {
                    sb.append(method.getName());
                    sb.append('=');
                    sb.append(method.invoke(null, null));
                    sb.append(r.f125598a);
                } catch (Throwable unused) {
                }
            }
        }
        return sb.toString();
    }
}
