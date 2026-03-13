package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class i extends k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f118116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f118117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f118118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f118119j;

    public i(j.b... bVarArr) {
        super(bVarArr);
        this.f118119j = true;
    }

    @Override // com.nineoldandroids.animation.k
    public Object b(float f7) {
        return Integer.valueOf(i(f7));
    }

    @Override // com.nineoldandroids.animation.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i clone() {
        ArrayList<j> arrayList = this.f118131e;
        int size = arrayList.size();
        j.b[] bVarArr = new j.b[size];
        for (int i7 = 0; i7 < size; i7++) {
            bVarArr[i7] = (j.b) arrayList.get(i7).clone();
        }
        return new i(bVarArr);
    }

    public int i(float f7) {
        int i7 = this.f118127a;
        if (i7 == 2) {
            if (this.f118119j) {
                this.f118119j = false;
                this.f118116g = ((j.b) this.f118131e.get(0)).q();
                int iQ = ((j.b) this.f118131e.get(1)).q();
                this.f118117h = iQ;
                this.f118118i = iQ - this.f118116g;
            }
            Interpolator interpolator = this.f118130d;
            if (interpolator != null) {
                f7 = interpolator.getInterpolation(f7);
            }
            p pVar = this.f118132f;
            return pVar == null ? this.f118116g + ((int) (f7 * this.f118118i)) : ((Number) pVar.evaluate(f7, Integer.valueOf(this.f118116g), Integer.valueOf(this.f118117h))).intValue();
        }
        if (f7 <= 0.0f) {
            j.b bVar = (j.b) this.f118131e.get(0);
            j.b bVar2 = (j.b) this.f118131e.get(1);
            int iQ2 = bVar.q();
            int iQ3 = bVar2.q();
            float fB = bVar.b();
            float fB2 = bVar2.b();
            Interpolator interpolatorC = bVar2.c();
            if (interpolatorC != null) {
                f7 = interpolatorC.getInterpolation(f7);
            }
            float f8 = (f7 - fB) / (fB2 - fB);
            p pVar2 = this.f118132f;
            return pVar2 == null ? iQ2 + ((int) (f8 * (iQ3 - iQ2))) : ((Number) pVar2.evaluate(f8, Integer.valueOf(iQ2), Integer.valueOf(iQ3))).intValue();
        }
        if (f7 >= 1.0f) {
            j.b bVar3 = (j.b) this.f118131e.get(i7 - 2);
            j.b bVar4 = (j.b) this.f118131e.get(this.f118127a - 1);
            int iQ4 = bVar3.q();
            int iQ5 = bVar4.q();
            float fB3 = bVar3.b();
            float fB4 = bVar4.b();
            Interpolator interpolatorC2 = bVar4.c();
            if (interpolatorC2 != null) {
                f7 = interpolatorC2.getInterpolation(f7);
            }
            float f9 = (f7 - fB3) / (fB4 - fB3);
            p pVar3 = this.f118132f;
            return pVar3 == null ? iQ4 + ((int) (f9 * (iQ5 - iQ4))) : ((Number) pVar3.evaluate(f9, Integer.valueOf(iQ4), Integer.valueOf(iQ5))).intValue();
        }
        j.b bVar5 = (j.b) this.f118131e.get(0);
        int i8 = 1;
        while (true) {
            int i9 = this.f118127a;
            if (i8 >= i9) {
                return ((Number) this.f118131e.get(i9 - 1).e()).intValue();
            }
            j.b bVar6 = (j.b) this.f118131e.get(i8);
            if (f7 < bVar6.b()) {
                Interpolator interpolatorC3 = bVar6.c();
                if (interpolatorC3 != null) {
                    f7 = interpolatorC3.getInterpolation(f7);
                }
                float fB5 = (f7 - bVar5.b()) / (bVar6.b() - bVar5.b());
                int iQ6 = bVar5.q();
                int iQ7 = bVar6.q();
                p pVar4 = this.f118132f;
                return pVar4 == null ? iQ6 + ((int) (fB5 * (iQ7 - iQ6))) : ((Number) pVar4.evaluate(fB5, Integer.valueOf(iQ6), Integer.valueOf(iQ7))).intValue();
            }
            i8++;
            bVar5 = bVar6;
        }
    }
}
