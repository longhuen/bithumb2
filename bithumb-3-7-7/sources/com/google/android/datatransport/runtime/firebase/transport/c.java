package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f93371c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f93372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f93373b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f93374a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f93375b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f93374a, this.f93375b);
        }

        public a b(long j7) {
            this.f93374a = j7;
            return this;
        }

        public a c(b bVar) {
            this.f93375b = bVar;
            return this;
        }
    }

    public enum b implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f93384a;

        b(int i7) {
            this.f93384a = i7;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f93384a;
        }
    }

    c(long j7, b bVar) {
        this.f93372a = j7;
        this.f93373b = bVar;
    }

    public static c a() {
        return f93371c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long b() {
        return this.f93372a;
    }

    @Protobuf(tag = 3)
    public b c() {
        return this.f93373b;
    }
}
