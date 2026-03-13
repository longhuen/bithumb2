package com.scichart.charting.utility;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f124058a;

    public k(List<h> list) {
        this.f124058a = list;
    }

    @Override // com.scichart.charting.utility.h
    public void a() {
        int size = this.f124058a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((h) this.f124058a.get(i7)).a();
        }
    }

    @Override // com.scichart.charting.utility.h
    public void b() {
        int size = this.f124058a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((h) this.f124058a.get(i7)).b();
        }
    }

    @Override // com.scichart.charting.utility.h
    public void c() {
        int size = this.f124058a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((h) this.f124058a.get(i7)).c();
        }
    }

    @Override // com.scichart.charting.utility.h
    public void d() {
        int size = this.f124058a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((h) this.f124058a.get(i7)).d();
        }
    }
}
