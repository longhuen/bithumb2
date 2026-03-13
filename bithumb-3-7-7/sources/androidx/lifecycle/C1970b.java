package androidx.lifecycle;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1970b extends n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Application f22456d;

    public C1970b(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.f22456d = application;
    }

    @NotNull
    public <T extends Application> T w() {
        T t7 = (T) this.f22456d;
        Intrinsics.n(t7, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t7;
    }
}
