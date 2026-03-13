package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class e extends ArrayList<d> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f151885c = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f151886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f151887b;

    e(int i7, int i8) {
        super(i7);
        this.f151886a = i7;
        this.f151887b = i8;
    }

    public static e i() {
        return new e(0, 0);
    }

    public static e j(int i7) {
        return new e(16, i7);
    }

    boolean b() {
        return size() < this.f151887b;
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return super.clone();
    }

    int h() {
        return this.f151887b;
    }

    e(e eVar) {
        this(eVar.f151886a, eVar.f151887b);
    }
}
