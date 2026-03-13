package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.InterfaceC1520u;
import androidx.annotation.NonNull;
import androidx.annotation.W;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @W(21)
    static class a {
        private a() {
        }

        @InterfaceC1520u
        static Interpolator a(float f7, float f8) {
            return new PathInterpolator(f7, f8);
        }

        @InterfaceC1520u
        static Interpolator b(float f7, float f8, float f9, float f10) {
            return new PathInterpolator(f7, f8, f9, f10);
        }

        @InterfaceC1520u
        static Interpolator c(Path path) {
            return new PathInterpolator(path);
        }
    }

    private b() {
    }

    @NonNull
    public static Interpolator a(float f7, float f8) {
        return a.a(f7, f8);
    }

    @NonNull
    public static Interpolator b(float f7, float f8, float f9, float f10) {
        return a.b(f7, f8, f9, f10);
    }

    @NonNull
    public static Interpolator c(@NonNull Path path) {
        return a.c(path);
    }
}
