package V4;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private a() {
    }

    public static Application a(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            if (baseContext instanceof Application) {
                return (Application) baseContext;
            }
        }
        throw new IllegalStateException(dc.m986(1248601864) + context);
    }
}
