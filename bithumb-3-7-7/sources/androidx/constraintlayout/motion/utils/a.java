package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.s;
import androidx.constraintlayout.motion.widget.r;

/* JADX INFO: loaded from: classes.dex */
public class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f13673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f13674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.r f13675c;

    public a() {
        s sVar = new s();
        this.f13673a = sVar;
        this.f13675c = sVar;
    }

    @Override // androidx.constraintlayout.motion.widget.r
    public float a() {
        return this.f13675c.a();
    }

    public void b(float currentPos, float destination, float currentVelocity, float maxTime, float maxAcceleration, float maxVelocity) {
        s sVar = this.f13673a;
        this.f13675c = sVar;
        sVar.f(currentPos, destination, currentVelocity, maxTime, maxAcceleration, maxVelocity);
    }

    public String c(String desc, float time) {
        return this.f13675c.c(desc, time);
    }

    public float d(float x7) {
        return this.f13675c.b(x7);
    }

    public boolean e() {
        return this.f13675c.d();
    }

    public void f(float currentPos, float destination, float currentVelocity, float mass, float stiffness, float damping, float stopThreshold, int boundaryMode) {
        if (this.f13674b == null) {
            this.f13674b = new p();
        }
        p pVar = this.f13674b;
        this.f13675c = pVar;
        pVar.h(currentPos, destination, currentVelocity, mass, stiffness, damping, stopThreshold, boundaryMode);
    }

    @Override // androidx.constraintlayout.motion.widget.r, android.animation.TimeInterpolator
    public float getInterpolation(float v7) {
        return this.f13675c.getInterpolation(v7);
    }
}
