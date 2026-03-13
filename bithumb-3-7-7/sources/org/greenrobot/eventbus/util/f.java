package org.greenrobot.eventbus.util;

import android.util.Log;
import com.xshield.dc;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<? extends Throwable>, Integer> f151554a = new HashMap();

    public f a(Class<? extends Throwable> cls, int i7) {
        this.f151554a.put(cls, Integer.valueOf(i7));
        return this;
    }

    public Integer b(Throwable th) {
        int i7 = 20;
        Throwable cause = th;
        do {
            Integer numC = c(cause);
            if (numC != null) {
                return numC;
            }
            cause = cause.getCause();
            i7--;
            if (i7 <= 0 || cause == th) {
                break;
            }
        } while (cause != null);
        Log.d(dc.m992(-872585077), dc.m997(-718866043) + th);
        return null;
    }

    protected Integer c(Throwable th) {
        Class<?> cls = th.getClass();
        Integer value = this.f151554a.get(cls);
        if (value == null) {
            Class<? extends Throwable> cls2 = null;
            for (Map.Entry<Class<? extends Throwable>, Integer> entry : this.f151554a.entrySet()) {
                Class<? extends Throwable> key = entry.getKey();
                if (key.isAssignableFrom(cls) && (cls2 == null || cls2.isAssignableFrom(key))) {
                    value = entry.getValue();
                    cls2 = key;
                }
            }
        }
        return value;
    }
}
