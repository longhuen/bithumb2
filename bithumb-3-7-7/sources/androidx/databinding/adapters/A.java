package androidx.databinding.adapters;

import android.annotation.TargetApi;
import android.widget.Switch;
import androidx.annotation.b0;
import androidx.databinding.InterfaceC1872d;
import androidx.databinding.InterfaceC1875g;
import androidx.databinding.InterfaceC1876h;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
@InterfaceC1876h({@InterfaceC1875g(attribute = "android:thumb", method = "setThumbDrawable", type = Switch.class), @InterfaceC1875g(attribute = "android:track", method = "setTrackDrawable", type = Switch.class)})
@TargetApi(14)
public class A {
    @InterfaceC1872d({"android:switchTextAppearance"})
    public static void a(Switch r12, int i7) {
        r12.setSwitchTextAppearance(null, i7);
    }
}
