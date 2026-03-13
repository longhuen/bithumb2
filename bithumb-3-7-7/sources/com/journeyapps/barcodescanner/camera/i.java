package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.o;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class i extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f106316b = "i";

    @Override // com.journeyapps.barcodescanner.camera.m
    protected float c(o oVar, o oVar2) {
        if (oVar.f106406a <= 0 || oVar.f106407b <= 0) {
            return 0.0f;
        }
        o oVarF = oVar.f(oVar2);
        float fPow = (oVarF.f106406a * 1.0f) / oVar.f106406a;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f7 = ((oVar2.f106406a * 1.0f) / oVarF.f106406a) * ((oVar2.f106407b * 1.0f) / oVarF.f106407b);
        return fPow * (((1.0f / f7) / f7) / f7);
    }

    @Override // com.journeyapps.barcodescanner.camera.m
    public Rect d(o oVar, o oVar2) {
        o oVarF = oVar.f(oVar2);
        Log.i(f106316b, dc.m992(-876380845) + oVar + "; Scaled: " + oVarF + "; Want: " + oVar2);
        int i7 = (oVarF.f106406a - oVar2.f106406a) / 2;
        int i8 = (oVarF.f106407b - oVar2.f106407b) / 2;
        return new Rect(-i7, -i8, oVarF.f106406a - i7, oVarF.f106407b - i8);
    }
}
