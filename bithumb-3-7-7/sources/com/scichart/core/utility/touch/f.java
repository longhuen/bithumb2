package com.scichart.core.utility.touch;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.scichart.core.framework.InterfaceC6830c;
import com.scichart.core.framework.InterfaceC6833f;

/* JADX INFO: loaded from: classes5.dex */
public class f implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f125600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f125601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f125602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MotionEvent f125603d;

    public f(c cVar, e eVar) {
        this.f125601b = cVar;
        this.f125600a = eVar;
    }

    public final boolean a(PointF pointF, InterfaceC6833f interfaceC6833f) {
        return this.f125601b.u(pointF, interfaceC6833f);
    }

    public final boolean b(InterfaceC6833f interfaceC6833f) {
        MotionEvent motionEvent = this.f125603d;
        if (motionEvent == null) {
            return false;
        }
        return interfaceC6833f.k(motionEvent.getX(), motionEvent.getY(), this.f125601b);
    }

    public final boolean c(PointF pointF, InterfaceC6833f interfaceC6833f) {
        MotionEvent motionEvent = this.f125603d;
        if (motionEvent != null) {
            pointF.set(motionEvent.getX(), motionEvent.getY());
            return a(pointF, interfaceC6833f);
        }
        pointF.set(Float.NaN, Float.NaN);
        return false;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f125603d = null;
        this.f125602c = false;
    }
}
