package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.core.graphics.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1670i {
    public static final void a(@NotNull Canvas canvas, float f7, float f8, float f9, float f10, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(f7, f8, f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void b(@NotNull Canvas canvas, int i7, int i8, int i9, int i10, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(i7, i8, i9, i10);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void c(@NotNull Canvas canvas, @NotNull Path path, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void d(@NotNull Canvas canvas, @NotNull Rect rect, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void e(@NotNull Canvas canvas, @NotNull RectF rectF, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void f(@NotNull Canvas canvas, @NotNull Matrix matrix, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static /* synthetic */ void g(Canvas canvas, Matrix matrix, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            matrix = new Matrix();
        }
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void h(@NotNull Canvas canvas, float f7, float f8, float f9, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.rotate(f7, f8, f9);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static /* synthetic */ void i(Canvas canvas, float f7, float f8, float f9, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = 0.0f;
        }
        if ((i7 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i7 & 4) != 0) {
            f9 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.rotate(f7, f8, f9);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void j(@NotNull Canvas canvas, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void k(@NotNull Canvas canvas, float f7, float f8, float f9, float f10, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.scale(f7, f8, f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static /* synthetic */ void l(Canvas canvas, float f7, float f8, float f9, float f10, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = 1.0f;
        }
        if ((i7 & 2) != 0) {
            f8 = 1.0f;
        }
        if ((i7 & 4) != 0) {
            f9 = 0.0f;
        }
        if ((i7 & 8) != 0) {
            f10 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.scale(f7, f8, f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void m(@NotNull Canvas canvas, float f7, float f8, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.skew(f7, f8);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static /* synthetic */ void n(Canvas canvas, float f7, float f8, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = 0.0f;
        }
        if ((i7 & 2) != 0) {
            f8 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.skew(f7, f8);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static final void o(@NotNull Canvas canvas, float f7, float f8, @NotNull Function1<? super Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.translate(f7, f8);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }

    public static /* synthetic */ void p(Canvas canvas, float f7, float f8, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = 0.0f;
        }
        if ((i7 & 2) != 0) {
            f8 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.translate(f7, f8);
        try {
            function1.invoke(canvas);
        } finally {
            kotlin.jvm.internal.H.d(1);
            canvas.restoreToCount(iSave);
            kotlin.jvm.internal.H.c(1);
        }
    }
}
