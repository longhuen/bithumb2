package com.scichart.drawing.opengl;

import com.scichart.core.framework.AbstractC6828a;
import com.scichart.drawing.common.InterfaceC6866h;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C6888q extends AbstractC6828a implements InterfaceC6866h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f125961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f125962b;

    public C6888q(com.scichart.drawing.common.F f7, float f8) {
        int iB = com.scichart.drawing.utility.d.b(f7.f125785a, f8);
        this.f125961a = iB;
        this.f125962b = com.scichart.drawing.utility.d.a(iB) == 0;
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public final int Ob() {
        return this.f125961a;
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public final boolean ac() {
        return this.f125962b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f125961a == ((C6888q) obj).f125961a;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
    }

    public int hashCode() {
        return this.f125961a;
    }
}
