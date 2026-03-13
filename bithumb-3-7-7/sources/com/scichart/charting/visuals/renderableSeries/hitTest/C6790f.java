package com.scichart.charting.visuals.renderableSeries.hitTest;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.scichart.charting.visuals.renderableSeries.hitTest.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C6790f implements InterfaceC6807x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f125142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125143b;

    public C6790f(InterfaceC6807x interfaceC6807x, InterfaceC6807x interfaceC6807x2) {
        ArrayList arrayList = new ArrayList();
        this.f125142a = arrayList;
        arrayList.add(interfaceC6807x);
        arrayList.add(interfaceC6807x2);
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public boolean D3() {
        return this.f125143b;
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public void Z4(F4.c cVar) {
        int size = this.f125142a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6807x) this.f125142a.get(i7)).Z4(cVar);
        }
        this.f125143b = true;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.hitTest.InterfaceC6807x
    public void bc(C6804u c6804u) {
        if (c6804u.f125180f) {
            return;
        }
        int size = this.f125142a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6807x) this.f125142a.get(i7)).bc(c6804u);
            if (c6804u.f125180f) {
                return;
            }
        }
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public void y7() {
        int size = this.f125142a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6807x) this.f125142a.get(i7)).y7();
        }
        this.f125143b = false;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.hitTest.InterfaceC6807x
    public void z7(C6804u c6804u) {
        if (c6804u.f125180f) {
            return;
        }
        int size = this.f125142a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6807x) this.f125142a.get(i7)).z7(c6804u);
            if (c6804u.f125180f) {
                return;
            }
        }
    }

    public C6790f(InterfaceC6807x interfaceC6807x, InterfaceC6807x interfaceC6807x2, InterfaceC6807x interfaceC6807x3) {
        ArrayList arrayList = new ArrayList();
        this.f125142a = arrayList;
        arrayList.add(interfaceC6807x);
        arrayList.add(interfaceC6807x2);
        arrayList.add(interfaceC6807x3);
    }
}
