package c;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: c.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2162a<I, O> {

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    public static final class C0263a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f31331a;

        public C0263a(T t7) {
            this.f31331a = t7;
        }

        public final T a() {
            return this.f31331a;
        }
    }

    @NotNull
    public abstract Intent a(@NotNull Context context, I i7);

    @Nullable
    public C0263a<O> b(@NotNull Context context, I i7) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract O c(int i7, @Nullable Intent intent);
}
