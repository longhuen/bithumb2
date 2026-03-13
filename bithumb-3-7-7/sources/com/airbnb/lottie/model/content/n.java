package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import androidx.annotation.InterfaceC1523x;
import com.bithumb.bithumbchart.common.C2237a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.a> f35975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f35976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35977c;

    public n(PointF pointF, boolean z7, List<com.airbnb.lottie.model.a> list) {
        this.f35976b = pointF;
        this.f35977c = z7;
        this.f35975a = new ArrayList(list);
    }

    public List<com.airbnb.lottie.model.a> a() {
        return this.f35975a;
    }

    public PointF b() {
        return this.f35976b;
    }

    public void c(n nVar, n nVar2, @InterfaceC1523x(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = C2237a.f41707b) float f7) {
        if (this.f35976b == null) {
            this.f35976b = new PointF();
        }
        this.f35977c = nVar.d() || nVar2.d();
        if (nVar.a().size() != nVar2.a().size()) {
            com.airbnb.lottie.utils.f.e("Curves must have the same number of control points. Shape 1: " + nVar.a().size() + "\tShape 2: " + nVar2.a().size());
        }
        int iMin = Math.min(nVar.a().size(), nVar2.a().size());
        if (this.f35975a.size() < iMin) {
            for (int size = this.f35975a.size(); size < iMin; size++) {
                this.f35975a.add(new com.airbnb.lottie.model.a());
            }
        } else if (this.f35975a.size() > iMin) {
            for (int size2 = this.f35975a.size() - 1; size2 >= iMin; size2--) {
                List<com.airbnb.lottie.model.a> list = this.f35975a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = nVar.b();
        PointF pointFB2 = nVar2.b();
        f(com.airbnb.lottie.utils.i.k(pointFB.x, pointFB2.x, f7), com.airbnb.lottie.utils.i.k(pointFB.y, pointFB2.y, f7));
        for (int size3 = this.f35975a.size() - 1; size3 >= 0; size3--) {
            com.airbnb.lottie.model.a aVar = nVar.a().get(size3);
            com.airbnb.lottie.model.a aVar2 = nVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f35975a.get(size3).d(com.airbnb.lottie.utils.i.k(pointFA.x, pointFA2.x, f7), com.airbnb.lottie.utils.i.k(pointFA.y, pointFA2.y, f7));
            this.f35975a.get(size3).e(com.airbnb.lottie.utils.i.k(pointFB3.x, pointFB4.x, f7), com.airbnb.lottie.utils.i.k(pointFB3.y, pointFB4.y, f7));
            this.f35975a.get(size3).g(com.airbnb.lottie.utils.i.k(pointFC.x, pointFC2.x, f7), com.airbnb.lottie.utils.i.k(pointFC.y, pointFC2.y, f7));
        }
    }

    public boolean d() {
        return this.f35977c;
    }

    public void e(boolean z7) {
        this.f35977c = z7;
    }

    public void f(float f7, float f8) {
        if (this.f35976b == null) {
            this.f35976b = new PointF();
        }
        this.f35976b.set(f7, f8);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f35975a.size() + "closed=" + this.f35977c + '}';
    }

    public n() {
        this.f35975a = new ArrayList();
    }
}
