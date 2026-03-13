package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f93385c = new a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f93387b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f93388a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f93389b = new ArrayList();

        a() {
        }

        public a a(c cVar) {
            this.f93389b.add(cVar);
            return this;
        }

        public d b() {
            return new d(this.f93388a, Collections.unmodifiableList(this.f93389b));
        }

        public a c(List<c> list) {
            this.f93389b = list;
            return this;
        }

        public a d(String str) {
            this.f93388a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f93386a = str;
        this.f93387b = list;
    }

    public static d a() {
        return f93385c;
    }

    public static a d() {
        return new a();
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logEventDropped")
    public List<c> b() {
        return this.f93387b;
    }

    @Protobuf(tag = 1)
    public String c() {
        return this.f93386a;
    }
}
