package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f144151a;

    public static final class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f144152b = new a();

        private a() {
            super(false, null);
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f144153b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String error) {
            super(false, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.f144153b = error;
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.util.c$c, reason: collision with other inner class name */
    public static final class C1292c extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1292c f144154b = new C1292c();

        private C1292c() {
            super(true, null);
        }
    }

    private c(boolean z7) {
        this.f144151a = z7;
    }

    public final boolean a() {
        return this.f144151a;
    }

    public /* synthetic */ c(boolean z7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z7);
    }
}
