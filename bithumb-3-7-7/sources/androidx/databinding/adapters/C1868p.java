package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.b0;
import androidx.databinding.InterfaceC1872d;
import androidx.databinding.InterfaceC1875g;
import androidx.databinding.InterfaceC1876h;

/* JADX INFO: renamed from: androidx.databinding.adapters.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
@InterfaceC1876h({@InterfaceC1875g(attribute = "android:tint", method = "setImageTintList", type = ImageView.class), @InterfaceC1875g(attribute = "android:tintMode", method = "setImageTintMode", type = ImageView.class)})
public class C1868p {
    @InterfaceC1872d({"android:src"})
    public static void a(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
    }

    @InterfaceC1872d({"android:src"})
    public static void b(ImageView imageView, Uri uri) {
        imageView.setImageURI(uri);
    }

    @InterfaceC1872d({"android:src"})
    public static void c(ImageView imageView, String str) {
        if (str == null) {
            imageView.setImageURI(null);
        } else {
            imageView.setImageURI(Uri.parse(str));
        }
    }
}
