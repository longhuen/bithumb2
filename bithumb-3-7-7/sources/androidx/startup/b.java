package androidx.startup;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b<T> {
    @NonNull
    T a(@NonNull Context context);

    @NonNull
    List<Class<? extends b<?>>> dependencies();
}
