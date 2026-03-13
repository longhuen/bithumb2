package com.ahnlab.v3mobileplus.interfaces.parser.json;

/* JADX INFO: loaded from: classes.dex */
public class j extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33551e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33552f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ahnlab.v3mobileplus.interfaces.parser.json.s
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public j clone() {
        j jVar = new j();
        jVar.f33551e = this.f33551e;
        jVar.f33574b = this.f33574b;
        return jVar;
    }

    public boolean g() {
        return this.f33551e;
    }

    public boolean h() {
        return this.f33552f;
    }

    @Override // com.ahnlab.v3mobileplus.interfaces.parser.json.s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public j e(int i7) {
        j jVarClone = clone();
        jVarClone.f33574b = i7;
        return jVarClone;
    }

    public j j(boolean z7) {
        j jVarClone = clone();
        jVarClone.f33551e = z7;
        return jVarClone;
    }

    public j k() {
        return l(true);
    }

    public j l(boolean z7) {
        j jVarClone = clone();
        jVarClone.f33552f = z7;
        return jVarClone;
    }
}
