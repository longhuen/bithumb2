package o2;

import androidx.annotation.J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: o2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7727a {

    /* JADX INFO: renamed from: o2.a$b */
    public static final class b implements InterfaceC7727a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f149290a = new b();

        private b() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1522233737;
        }

        @NotNull
        public String toString() {
            return "Video";
        }
    }

    /* JADX INFO: renamed from: o2.a$a, reason: collision with other inner class name */
    public static final class C1366a implements InterfaceC7727a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f149288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f149289b;

        public C1366a(@J int i7, @Nullable String str) {
            this.f149288a = i7;
            this.f149289b = str;
        }

        @Nullable
        public final String a() {
            return this.f149289b;
        }

        public final int b() {
            return this.f149288a;
        }

        public /* synthetic */ C1366a(int i7, String str, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(i7, (i8 & 2) != 0 ? null : str);
        }
    }
}
