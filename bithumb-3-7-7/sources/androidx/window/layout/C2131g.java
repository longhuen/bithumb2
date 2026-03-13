package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;
import androidx.annotation.W;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.window.layout.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@W(17)
public final class C2131g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C2131g f30467a = new C2131g();

    private C2131g() {
    }

    public final void a(@NotNull Display display, @NotNull Point point) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(point, "point");
        display.getRealSize(point);
    }
}
