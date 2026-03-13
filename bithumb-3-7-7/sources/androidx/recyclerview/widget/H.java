package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
interface H {

    public static class a implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f26079a = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.H$a$a, reason: collision with other inner class name */
        class C0216a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.collection.h<Long> f26080a = new androidx.collection.h<>();

            C0216a() {
            }

            @Override // androidx.recyclerview.widget.H.d
            public long a(long j7) {
                Long lH = this.f26080a.h(j7);
                if (lH == null) {
                    lH = Long.valueOf(a.this.b());
                    this.f26080a.n(j7, lH);
                }
                return lH.longValue();
            }
        }

        @Override // androidx.recyclerview.widget.H
        @NonNull
        public d a() {
            return new C0216a();
        }

        long b() {
            long j7 = this.f26079a;
            this.f26079a = 1 + j7;
            return j7;
        }
    }

    public static class b implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f26082a = new a();

        class a implements d {
            a() {
            }

            @Override // androidx.recyclerview.widget.H.d
            public long a(long j7) {
                return -1L;
            }
        }

        @Override // androidx.recyclerview.widget.H
        @NonNull
        public d a() {
            return this.f26082a;
        }
    }

    public static class c implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f26084a = new a();

        class a implements d {
            a() {
            }

            @Override // androidx.recyclerview.widget.H.d
            public long a(long j7) {
                return j7;
            }
        }

        @Override // androidx.recyclerview.widget.H
        @NonNull
        public d a() {
            return this.f26084a;
        }
    }

    public interface d {
        long a(long j7);
    }

    @NonNull
    d a();
}
