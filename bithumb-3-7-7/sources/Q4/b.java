package Q4;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes5.dex */
public class b extends AlertDialog.Builder {
    public b(Context context) {
        super(new ContextThemeWrapper(context, R.style.Theme.Material.Light.Dialog));
    }
}
