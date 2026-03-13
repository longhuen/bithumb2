package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f93395c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f93396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f93397b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f93398a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f93399b = 0;

        a() {
        }

        public f a() {
            return new f(this.f93398a, this.f93399b);
        }

        public a b(long j7) {
            this.f93399b = j7;
            return this;
        }

        public a c(long j7) {
            this.f93398a = j7;
            return this;
        }
    }

    f(long j7, long j8) {
        this.f93396a = j7;
        this.f93397b = j8;
    }

    public static f a() {
        return f93395c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long b() {
        return this.f93397b;
    }

    @Protobuf(tag = 1)
    public long c() {
        return this.f93396a;
    }
}
