package com.netfunnel.api;

/* JADX INFO: loaded from: classes4.dex */
public class CodeException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f116383a;

    public CodeException(b bVar) {
        super(bVar.toString());
        b bVar2 = b.None;
        this.f116383a = bVar;
    }

    public b a() {
        return this.f116383a;
    }

    public CodeException(b bVar, String str) {
        super(str);
        b bVar2 = b.None;
        this.f116383a = bVar;
    }
}
