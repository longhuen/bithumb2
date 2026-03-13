package androidx.window.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface r extends m {

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0248a f30479b = new C0248a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @I5.f
        @NotNull
        public static final a f30480c = new a("NONE");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @I5.f
        @NotNull
        public static final a f30481d = new a("FULL");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f30482a;

        /* JADX INFO: renamed from: androidx.window.layout.r$a$a, reason: collision with other inner class name */
        public static final class C0248a {
            public /* synthetic */ C0248a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0248a() {
            }
        }

        private a(String str) {
            this.f30482a = str;
        }

        @NotNull
        public String toString() {
            return this.f30482a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f30483b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @I5.f
        @NotNull
        public static final b f30484c = new b("VERTICAL");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @I5.f
        @NotNull
        public static final b f30485d = new b("HORIZONTAL");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f30486a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        private b(String str) {
            this.f30486a = str;
        }

        @NotNull
        public String toString() {
            return this.f30486a;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f30487b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @I5.f
        @NotNull
        public static final c f30488c = new c("FLAT");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @I5.f
        @NotNull
        public static final c f30489d = new c("HALF_OPENED");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f30490a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        private c(String str) {
            this.f30490a = str;
        }

        @NotNull
        public String toString() {
            return this.f30490a;
        }
    }

    boolean a();

    @NotNull
    a b();

    @NotNull
    b getOrientation();

    @NotNull
    c getState();
}
