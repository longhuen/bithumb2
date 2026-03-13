package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f93368b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f93369a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f93370a = null;

        a() {
        }

        public b a() {
            return new b(this.f93370a);
        }

        public a b(e eVar) {
            this.f93370a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f93369a = eVar;
    }

    public static b a() {
        return f93368b;
    }

    public static a d() {
        return new a();
    }

    @Encodable.Ignore
    public e b() {
        e eVar = this.f93369a;
        return eVar == null ? e.b() : eVar;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "storageMetrics")
    public e c() {
        return this.f93369a;
    }
}
