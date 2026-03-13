package com.ahnlab.v3mobileplus.interfaces.parser.json;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33571c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33572d = 512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f33573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f33574b;

    public s() {
        this.f33573a = false;
        this.f33574b = 512;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public s clone() {
        return new s(this.f33573a, this.f33574b);
    }

    public int b() {
        return this.f33574b;
    }

    public boolean c() {
        return this.f33573a;
    }

    public <T extends s> T d(boolean z7) {
        T t7 = (T) clone();
        t7.f33573a = z7;
        return t7;
    }

    public <T extends s> T e(int i7) {
        T t7 = (T) clone();
        if (i7 > -1) {
            t7.f33574b = i7;
        } else {
            t7.f33574b = -1;
        }
        return t7;
    }

    protected s(boolean z7, int i7) {
        this.f33573a = z7;
        this.f33574b = i7;
    }
}
