package i2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: i2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC7005a {

    /* JADX INFO: renamed from: i2.a$a, reason: collision with other inner class name */
    public interface InterfaceC1043a {
        void a(@NotNull InterfaceC7005a interfaceC7005a);
    }

    /* JADX INFO: renamed from: i2.a$b */
    public static final class b implements InterfaceC7005a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f132626a = new b();

        private b() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 169593553;
        }

        @NotNull
        public String toString() {
            return "Complete";
        }
    }

    /* JADX INFO: renamed from: i2.a$c */
    public static final class c implements InterfaceC7005a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f132627a = new c();

        private c() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 499410284;
        }

        @NotNull
        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: i2.a$d */
    public static final class d implements InterfaceC7005a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final d f132628a = new d();

        private d() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return -905135930;
        }

        @NotNull
        public String toString() {
            return "Paused";
        }
    }

    /* JADX INFO: renamed from: i2.a$e */
    public static final class e implements InterfaceC7005a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e f132629a = new e();

        private e() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return -1689819381;
        }

        @NotNull
        public String toString() {
            return "Ready";
        }
    }

    /* JADX INFO: renamed from: i2.a$f */
    public static final class f implements InterfaceC7005a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final f f132630a = new f();

        private f() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return 51570983;
        }

        @NotNull
        public String toString() {
            return "Running";
        }
    }
}
