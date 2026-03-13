package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.n;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f93359e = new C0846a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f93360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f93361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f93362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f93363d;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.firebase.transport.a$a, reason: collision with other inner class name */
    public static final class C0846a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f93364a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f93365b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f93366c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f93367d = "";

        C0846a() {
        }

        public C0846a a(d dVar) {
            this.f93365b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f93364a, Collections.unmodifiableList(this.f93365b), this.f93366c, this.f93367d);
        }

        public C0846a c(String str) {
            this.f93367d = str;
            return this;
        }

        public C0846a d(b bVar) {
            this.f93366c = bVar;
            return this;
        }

        public C0846a e(List<d> list) {
            this.f93365b = list;
            return this;
        }

        public C0846a f(f fVar) {
            this.f93364a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.f93360a = fVar;
        this.f93361b = list;
        this.f93362c = bVar;
        this.f93363d = str;
    }

    public static a b() {
        return f93359e;
    }

    public static C0846a h() {
        return new C0846a();
    }

    @Protobuf(tag = 4)
    public String a() {
        return this.f93363d;
    }

    @Encodable.Ignore
    public b c() {
        b bVar = this.f93362c;
        return bVar == null ? b.a() : bVar;
    }

    @Protobuf(tag = 3)
    @Encodable.Field(name = "globalMetrics")
    public b d() {
        return this.f93362c;
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logSourceMetrics")
    public List<d> e() {
        return this.f93361b;
    }

    @Encodable.Ignore
    public f f() {
        f fVar = this.f93360a;
        return fVar == null ? f.a() : fVar;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "window")
    public f g() {
        return this.f93360a;
    }

    public byte[] i() {
        return n.b(this);
    }

    public void j(OutputStream outputStream) throws IOException {
        n.a(this, outputStream);
    }
}
