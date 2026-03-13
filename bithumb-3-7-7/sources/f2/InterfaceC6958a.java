package f2;

import com.appsflyer.internal.C2236z;
import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: f2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6958a {

    /* JADX INFO: renamed from: f2.a$a, reason: collision with other inner class name */
    public static final class C1031a implements InterfaceC6958a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C1031a f130465a = new C1031a();

        private C1031a() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof C1031a);
        }

        public int hashCode() {
            return 788974726;
        }

        @NotNull
        public String toString() {
            return "Pause";
        }
    }

    /* JADX INFO: renamed from: f2.a$b */
    public static final class b implements InterfaceC6958a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f130466a = new b();

        private b() {
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 718197412;
        }

        @NotNull
        public String toString() {
            return "Play";
        }
    }

    /* JADX INFO: renamed from: f2.a$c */
    public static final class c implements InterfaceC6958a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f130467a;

        public c(long j7) {
            this.f130467a = j7;
        }

        public static /* synthetic */ c c(c cVar, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = cVar.f130467a;
            }
            return cVar.b(j7);
        }

        public final long a() {
            return this.f130467a;
        }

        @NotNull
        public final c b(long j7) {
            return new c(j7);
        }

        public final long d() {
            return this.f130467a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f130467a == ((c) obj).f130467a;
        }

        public int hashCode() {
            return C2236z.a(this.f130467a);
        }

        @NotNull
        public String toString() {
            return dc.m986(1247722104) + this.f130467a + ")";
        }
    }
}
