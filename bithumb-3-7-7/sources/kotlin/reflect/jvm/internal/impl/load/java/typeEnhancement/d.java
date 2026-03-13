package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final g f141924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final e f141925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f141926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f141927d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f141923f = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final d f141922e = new d(null, null, false, false, 8, null);

    public static final class a {
        private a() {
        }

        @NotNull
        public final d a() {
            return d.f141922e;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d(@Nullable g gVar, @Nullable e eVar, boolean z7, boolean z8) {
        this.f141924a = gVar;
        this.f141925b = eVar;
        this.f141926c = z7;
        this.f141927d = z8;
    }

    @Nullable
    public final e b() {
        return this.f141925b;
    }

    @Nullable
    public final g c() {
        return this.f141924a;
    }

    public final boolean d() {
        return this.f141926c;
    }

    public final boolean e() {
        return this.f141927d;
    }

    public /* synthetic */ d(g gVar, e eVar, boolean z7, boolean z8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, eVar, z7, (i7 & 8) != 0 ? false : z8);
    }
}
