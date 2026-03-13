package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.navigation.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2010q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final X<Object> f23621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Object f23624d;

    /* JADX INFO: renamed from: androidx.navigation.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private X<Object> f23625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Object f23627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f23628d;

        @NotNull
        public final C2010q a() {
            X<Object> xC = this.f23625a;
            if (xC == null) {
                xC = X.f23330c.c(this.f23627c);
            }
            return new C2010q(xC, this.f23626b, this.f23627c, this.f23628d);
        }

        @NotNull
        public final a b(@Nullable Object obj) {
            this.f23627c = obj;
            this.f23628d = true;
            return this;
        }

        @NotNull
        public final a c(boolean z7) {
            this.f23626b = z7;
            return this;
        }

        @NotNull
        public final <T> a d(@NotNull X<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.f23625a = type;
            return this;
        }
    }

    public C2010q(@NotNull X<Object> type, boolean z7, @Nullable Object obj, boolean z8) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!type.f() && z7) {
            throw new IllegalArgumentException((type.c() + " does not allow nullable values").toString());
        }
        if (!z7 && z8 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.c() + " has null value but is not nullable.").toString());
        }
        this.f23621a = type;
        this.f23622b = z7;
        this.f23624d = obj;
        this.f23623c = z8;
    }

    @Nullable
    public final Object a() {
        return this.f23624d;
    }

    @NotNull
    public final X<Object> b() {
        return this.f23621a;
    }

    public final boolean c() {
        return this.f23623c;
    }

    public final boolean d() {
        return this.f23622b;
    }

    @androidx.annotation.b0({b0.a.LIBRARY_GROUP})
    public final void e(@NotNull String name, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.f23623c) {
            this.f23621a.i(bundle, name, this.f23624d);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.g(C2010q.class, obj.getClass())) {
            return false;
        }
        C2010q c2010q = (C2010q) obj;
        if (this.f23622b != c2010q.f23622b || this.f23623c != c2010q.f23623c || !Intrinsics.g(this.f23621a, c2010q.f23621a)) {
            return false;
        }
        Object obj2 = this.f23624d;
        return obj2 != null ? Intrinsics.g(obj2, c2010q.f23624d) : c2010q.f23624d == null;
    }

    @androidx.annotation.b0({b0.a.LIBRARY_GROUP})
    public final boolean f(@NotNull String name, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!this.f23622b && bundle.containsKey(name) && bundle.get(name) == null) {
            return false;
        }
        try {
            this.f23621a.b(bundle, name);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        int iHashCode = ((((this.f23621a.hashCode() * 31) + (this.f23622b ? 1 : 0)) * 31) + (this.f23623c ? 1 : 0)) * 31;
        Object obj = this.f23624d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C2010q.class.getSimpleName());
        sb.append(" Type: " + this.f23621a);
        sb.append(" Nullable: " + this.f23622b);
        if (this.f23623c) {
            sb.append(" DefaultValue: " + this.f23624d);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
