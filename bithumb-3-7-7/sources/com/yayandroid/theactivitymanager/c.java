package com.yayandroid.theactivitymanager;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f127541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<a> f127542b;

    public c(Class<?> cls) {
        this.f127541a = cls;
    }

    public c a(String str, String str2) {
        if (this.f127542b == null) {
            this.f127542b = new ArrayList<>();
        }
        this.f127542b.add(new a(str, str2));
        return this;
    }

    public ArrayList<a> b() {
        return this.f127542b;
    }

    public Class<?> c() {
        return this.f127541a;
    }
}
