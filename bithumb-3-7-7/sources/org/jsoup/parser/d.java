package org.jsoup.parser;

import com.xshield.dc;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f151882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f151883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f151884c;

    d(a aVar, String str) {
        this.f151882a = aVar.O();
        this.f151883b = aVar.v();
        this.f151884c = str;
    }

    public String a() {
        return this.f151883b;
    }

    public String b() {
        return this.f151884c;
    }

    public int c() {
        return this.f151882a;
    }

    public String toString() {
        return dc.m996(-61943374) + this.f151883b + dc.m991(-624270226) + this.f151884c;
    }

    d(a aVar, String str, Object... objArr) {
        this.f151882a = aVar.O();
        this.f151883b = aVar.v();
        this.f151884c = String.format(str, objArr);
    }

    d(int i7, String str) {
        this.f151882a = i7;
        this.f151883b = String.valueOf(i7);
        this.f151884c = str;
    }

    d(int i7, String str, Object... objArr) {
        this.f151882a = i7;
        this.f151883b = String.valueOf(i7);
        this.f151884c = String.format(str, objArr);
    }
}
