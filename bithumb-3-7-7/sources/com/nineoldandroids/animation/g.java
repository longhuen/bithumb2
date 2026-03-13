package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class g extends k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f118112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f118113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f118114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f118115j;

    public g(j.a... aVarArr) {
        super(aVarArr);
        this.f118115j = true;
    }

    @Override // com.nineoldandroids.animation.k
    public Object b(float f7) {
        return Float.valueOf(i(f7));
    }

    @Override // com.nineoldandroids.animation.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public g clone() {
        ArrayList<j> arrayList = this.f118131e;
        int size = arrayList.size();
        j.a[] aVarArr = new j.a[size];
        for (int i7 = 0; i7 < size; i7++) {
            aVarArr[i7] = (j.a) arrayList.get(i7).clone();
        }
        return new g(aVarArr);
    }

    public float i(float f7) {
        int i7 = this.f118127a;
        if (i7 == 2) {
            if (this.f118115j) {
                this.f118115j = false;
                this.f118112g = ((j.a) this.f118131e.get(0)).q();
                float fQ = ((j.a) this.f118131e.get(1)).q();
                this.f118113h = fQ;
                this.f118114i = fQ - this.f118112g;
            }
            Interpolator interpolator = this.f118130d;
            if (interpolator != null) {
                f7 = interpolator.getInterpolation(f7);
            }
            p pVar = this.f118132f;
            return pVar == null ? this.f118112g + (f7 * this.f118114i) : ((Number) pVar.evaluate(f7, Float.valueOf(this.f118112g), Float.valueOf(this.f118113h))).floatValue();
        }
        if (f7 <= 0.0f) {
            j.a aVar = (j.a) this.f118131e.get(0);
            j.a aVar2 = (j.a) this.f118131e.get(1);
            float fQ2 = aVar.q();
            float fQ3 = aVar2.q();
            float fB = aVar.b();
            float fB2 = aVar2.b();
            Interpolator interpolatorC = aVar2.c();
            if (interpolatorC != null) {
                f7 = interpolatorC.getInterpolation(f7);
            }
            float f8 = (f7 - fB) / (fB2 - fB);
            p pVar2 = this.f118132f;
            return pVar2 == null ? fQ2 + (f8 * (fQ3 - fQ2)) : ((Number) pVar2.evaluate(f8, Float.valueOf(fQ2), Float.valueOf(fQ3))).floatValue();
        }
        if (f7 >= 1.0f) {
            j.a aVar3 = (j.a) this.f118131e.get(i7 - 2);
            j.a aVar4 = (j.a) this.f118131e.get(this.f118127a - 1);
            float fQ4 = aVar3.q();
            float fQ5 = aVar4.q();
            float fB3 = aVar3.b();
            float fB4 = aVar4.b();
            Interpolator interpolatorC2 = aVar4.c();
            if (interpolatorC2 != null) {
                f7 = interpolatorC2.getInterpolation(f7);
            }
            float f9 = (f7 - fB3) / (fB4 - fB3);
            p pVar3 = this.f118132f;
            return pVar3 == null ? fQ4 + (f9 * (fQ5 - fQ4)) : ((Number) pVar3.evaluate(f9, Float.valueOf(fQ4), Float.valueOf(fQ5))).floatValue();
        }
        j.a aVar5 = (j.a) this.f118131e.get(0);
        int i8 = 1;
        while (true) {
            int i9 = this.f118127a;
            if (i8 >= i9) {
                return ((Number) this.f118131e.get(i9 - 1).e()).floatValue();
            }
            j.a aVar6 = (j.a) this.f118131e.get(i8);
            if (f7 < aVar6.b()) {
                Interpolator interpolatorC3 = aVar6.c();
                if (interpolatorC3 != null) {
                    f7 = interpolatorC3.getInterpolation(f7);
                }
                float fB5 = (f7 - aVar5.b()) / (aVar6.b() - aVar5.b());
                float fQ6 = aVar5.q();
                float fQ7 = aVar6.q();
                p pVar4 = this.f118132f;
                return pVar4 == null ? fQ6 + (fB5 * (fQ7 - fQ6)) : ((Number) pVar4.evaluate(fB5, Float.valueOf(fQ6), Float.valueOf(fQ7))).floatValue();
            }
            i8++;
            aVar5 = aVar6;
        }
    }
}
