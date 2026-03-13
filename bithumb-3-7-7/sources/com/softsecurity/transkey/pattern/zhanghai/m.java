package com.softsecurity.transkey.pattern.zhanghai;

import com.softsecurity.transkey.C6919x;

/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f127058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f127059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f127060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f127061d = 10;

    private /* synthetic */ m(int i7, int i8) {
        this.f127060c = i7;
        this.f127058a = i8;
        this.f127059b = (i7 * 3) + i8;
    }

    public static m c(int i7, int i8) {
        return new m(i7, i8);
    }

    public int a() {
        return this.f127060c;
    }

    public int b() {
        return this.f127058a;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, C6919x.a("q`6ed"));
        sbInsert.append(this.f127060c);
        sbInsert.append(C6919x.a(">:~4|d"));
        sbInsert.append(this.f127058a);
        sbInsert.append(C6919x.a(">yy<k\u001a}=wd"));
        sbInsert.append(this.f127059b);
        sbInsert.append(C6919x.a("p"));
        return sbInsert.toString();
    }
}
