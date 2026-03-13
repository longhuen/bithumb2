package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f93390c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f93391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f93392b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f93393a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f93394b = 0;

        a() {
        }

        public e a() {
            return new e(this.f93393a, this.f93394b);
        }

        public a b(long j7) {
            this.f93393a = j7;
            return this;
        }

        public a c(long j7) {
            this.f93394b = j7;
            return this;
        }
    }

    e(long j7, long j8) {
        this.f93391a = j7;
        this.f93392b = j8;
    }

    public static e b() {
        return f93390c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.f93391a;
    }

    @Protobuf(tag = 2)
    public long c() {
        return this.f93392b;
    }
}
