package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class O {
    @NotNull
    public static final Picture a(@NotNull Picture picture, int i7, int i8, @NotNull Function1<? super Canvas, Unit> function1) {
        Canvas canvasBeginRecording = picture.beginRecording(i7, i8);
        try {
            function1.invoke(canvasBeginRecording);
            return picture;
        } finally {
            kotlin.jvm.internal.H.d(1);
            picture.endRecording();
            kotlin.jvm.internal.H.c(1);
        }
    }
}
