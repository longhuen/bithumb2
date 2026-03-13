package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.o;

/* JADX INFO: loaded from: classes4.dex */
public class j extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f106317b = "j";

    private static float e(float f7) {
        return f7 < 1.0f ? 1.0f / f7 : f7;
    }

    @Override // com.journeyapps.barcodescanner.camera.m
    protected float c(o oVar, o oVar2) {
        int i7 = oVar.f106406a;
        if (i7 <= 0 || oVar.f106407b <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i7 * 1.0f) / oVar2.f106406a)) / e((oVar.f106407b * 1.0f) / oVar2.f106407b);
        float fE2 = e(((oVar.f106406a * 1.0f) / oVar.f106407b) / ((oVar2.f106406a * 1.0f) / oVar2.f106407b));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // com.journeyapps.barcodescanner.camera.m
    public Rect d(o oVar, o oVar2) {
        return new Rect(0, 0, oVar2.f106406a, oVar2.f106407b);
    }
}
