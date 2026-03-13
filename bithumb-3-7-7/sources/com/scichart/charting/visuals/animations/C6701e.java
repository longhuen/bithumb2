package com.scichart.charting.visuals.animations;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.scichart.charting.visuals.animations.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6701e implements InterfaceC6702f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f124153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f124154b;

    public C6701e(InterfaceC6702f... interfaceC6702fArr) {
        ArrayList arrayList = new ArrayList();
        this.f124153a = arrayList;
        Collections.addAll(arrayList, interfaceC6702fArr);
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public boolean D3() {
        return this.f124154b;
    }

    @Override // com.scichart.charting.visuals.animations.InterfaceC6702f
    public void J6(float f7) {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).J6(f7);
        }
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public void Z4(F4.c cVar) {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).Z4(cVar);
        }
        this.f124154b = true;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.transformation.a
    public void l9() {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).l9();
        }
    }

    @Override // com.scichart.charting.visuals.animations.InterfaceC6702f
    public void onAnimationEnd() {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).onAnimationEnd();
        }
    }

    @Override // com.scichart.charting.visuals.animations.InterfaceC6702f
    public void q5(float f7) {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).q5(f7);
        }
    }

    @Override // com.scichart.charting.visuals.renderableSeries.transformation.a
    public void ud() {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).ud();
        }
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public void y7() {
        int size = this.f124153a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC6702f) this.f124153a.get(i7)).y7();
        }
        this.f124154b = false;
    }
}
