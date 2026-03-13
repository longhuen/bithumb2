package androidx.lifecycle;

import androidx.annotation.b0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1992y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0({b0.a.LIBRARY_GROUP})
    @NotNull
    private AtomicReference<Object> f22631a = new AtomicReference<>();

    /* JADX INFO: renamed from: androidx.lifecycle.y$a */
    public enum a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;


        @NotNull
        public static final C0189a Companion = new C0189a(null);

        /* JADX INFO: renamed from: androidx.lifecycle.y$a$a, reason: collision with other inner class name */
        public static final class C0189a {

            /* JADX INFO: renamed from: androidx.lifecycle.y$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0190a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f22632a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    f22632a = iArr;
                }
            }

            public /* synthetic */ C0189a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @I5.n
            @Nullable
            public final a a(@NotNull b state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i7 = C0190a.f22632a[state.ordinal()];
                if (i7 == 1) {
                    return a.ON_DESTROY;
                }
                if (i7 == 2) {
                    return a.ON_STOP;
                }
                if (i7 != 3) {
                    return null;
                }
                return a.ON_PAUSE;
            }

            @I5.n
            @Nullable
            public final a b(@NotNull b state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i7 = C0190a.f22632a[state.ordinal()];
                if (i7 == 1) {
                    return a.ON_STOP;
                }
                if (i7 == 2) {
                    return a.ON_PAUSE;
                }
                if (i7 != 4) {
                    return null;
                }
                return a.ON_DESTROY;
            }

            @I5.n
            @Nullable
            public final a c(@NotNull b state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i7 = C0190a.f22632a[state.ordinal()];
                if (i7 == 1) {
                    return a.ON_START;
                }
                if (i7 == 2) {
                    return a.ON_RESUME;
                }
                if (i7 != 5) {
                    return null;
                }
                return a.ON_CREATE;
            }

            @I5.n
            @Nullable
            public final a d(@NotNull b state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i7 = C0190a.f22632a[state.ordinal()];
                if (i7 == 1) {
                    return a.ON_CREATE;
                }
                if (i7 == 2) {
                    return a.ON_START;
                }
                if (i7 != 3) {
                    return null;
                }
                return a.ON_RESUME;
            }

            private C0189a() {
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.y$a$b */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22633a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f22633a = iArr;
            }
        }

        @I5.n
        @Nullable
        public static final a b(@NotNull b bVar) {
            return Companion.a(bVar);
        }

        @I5.n
        @Nullable
        public static final a c(@NotNull b bVar) {
            return Companion.b(bVar);
        }

        @I5.n
        @Nullable
        public static final a e(@NotNull b bVar) {
            return Companion.c(bVar);
        }

        @I5.n
        @Nullable
        public static final a f(@NotNull b bVar) {
            return Companion.d(bVar);
        }

        @NotNull
        public final b d() {
            switch (b.f22633a[ordinal()]) {
                case 1:
                case 2:
                    return b.CREATED;
                case 3:
                case 4:
                    return b.STARTED;
                case 5:
                    return b.RESUMED;
                case 6:
                    return b.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.y$b */
    public enum b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public final boolean b(@NotNull b state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return compareTo(state) >= 0;
        }
    }

    @androidx.annotation.L
    public abstract void a(@NotNull G g7);

    @androidx.annotation.L
    @NotNull
    public abstract b b();

    @NotNull
    public final AtomicReference<Object> c() {
        return this.f22631a;
    }

    @androidx.annotation.L
    public abstract void d(@NotNull G g7);

    public final void e(@NotNull AtomicReference<Object> atomicReference) {
        Intrinsics.checkNotNullParameter(atomicReference, "<set-?>");
        this.f22631a = atomicReference;
    }
}
