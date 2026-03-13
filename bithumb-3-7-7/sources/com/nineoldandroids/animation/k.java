package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.j;
import com.xshield.dc;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f118127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f118128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    j f118129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Interpolator f118130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<j> f118131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f118132f;

    public k(j... jVarArr) {
        this.f118127a = jVarArr.length;
        ArrayList<j> arrayList = new ArrayList<>();
        this.f118131e = arrayList;
        arrayList.addAll(Arrays.asList(jVarArr));
        this.f118128b = this.f118131e.get(0);
        j jVar = this.f118131e.get(this.f118127a - 1);
        this.f118129c = jVar;
        this.f118130d = jVar.c();
    }

    public static k c(float... fArr) {
        int length = fArr.length;
        j.a[] aVarArr = new j.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (j.a) j.g(0.0f);
            aVarArr[1] = (j.a) j.h(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (j.a) j.h(0.0f, fArr[0]);
            for (int i7 = 1; i7 < length; i7++) {
                aVarArr[i7] = (j.a) j.h(i7 / (length - 1), fArr[i7]);
            }
        }
        return new g(aVarArr);
    }

    public static k d(int... iArr) {
        int length = iArr.length;
        j.b[] bVarArr = new j.b[Math.max(length, 2)];
        if (length == 1) {
            bVarArr[0] = (j.b) j.i(0.0f);
            bVarArr[1] = (j.b) j.j(1.0f, iArr[0]);
        } else {
            bVarArr[0] = (j.b) j.j(0.0f, iArr[0]);
            for (int i7 = 1; i7 < length; i7++) {
                bVarArr[i7] = (j.b) j.j(i7 / (length - 1), iArr[i7]);
            }
        }
        return new i(bVarArr);
    }

    public static k e(j... jVarArr) {
        int length = jVarArr.length;
        int i7 = 0;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        for (j jVar : jVarArr) {
            if (jVar instanceof j.a) {
                z7 = true;
            } else if (jVar instanceof j.b) {
                z8 = true;
            } else {
                z9 = true;
            }
        }
        if (z7 && !z8 && !z9) {
            j.a[] aVarArr = new j.a[length];
            while (i7 < length) {
                aVarArr[i7] = (j.a) jVarArr[i7];
                i7++;
            }
            return new g(aVarArr);
        }
        if (!z8 || z7 || z9) {
            return new k(jVarArr);
        }
        j.b[] bVarArr = new j.b[length];
        while (i7 < length) {
            bVarArr[i7] = (j.b) jVarArr[i7];
            i7++;
        }
        return new i(bVarArr);
    }

    public static k f(Object... objArr) {
        int length = objArr.length;
        j.c[] cVarArr = new j.c[Math.max(length, 2)];
        if (length == 1) {
            cVarArr[0] = (j.c) j.k(0.0f);
            cVarArr[1] = (j.c) j.l(1.0f, objArr[0]);
        } else {
            cVarArr[0] = (j.c) j.l(0.0f, objArr[0]);
            for (int i7 = 1; i7 < length; i7++) {
                cVarArr[i7] = (j.c) j.l(i7 / (length - 1), objArr[i7]);
            }
        }
        return new k(cVarArr);
    }

    @Override // 
    /* JADX INFO: renamed from: a */
    public k clone() {
        ArrayList<j> arrayList = this.f118131e;
        int size = arrayList.size();
        j[] jVarArr = new j[size];
        for (int i7 = 0; i7 < size; i7++) {
            jVarArr[i7] = arrayList.get(i7).clone();
        }
        return new k(jVarArr);
    }

    public Object b(float f7) {
        int i7 = this.f118127a;
        if (i7 == 2) {
            Interpolator interpolator = this.f118130d;
            if (interpolator != null) {
                f7 = interpolator.getInterpolation(f7);
            }
            return this.f118132f.evaluate(f7, this.f118128b.e(), this.f118129c.e());
        }
        int i8 = 1;
        if (f7 <= 0.0f) {
            j jVar = this.f118131e.get(1);
            Interpolator interpolatorC = jVar.c();
            if (interpolatorC != null) {
                f7 = interpolatorC.getInterpolation(f7);
            }
            float fB = this.f118128b.b();
            return this.f118132f.evaluate((f7 - fB) / (jVar.b() - fB), this.f118128b.e(), jVar.e());
        }
        if (f7 >= 1.0f) {
            j jVar2 = this.f118131e.get(i7 - 2);
            Interpolator interpolatorC2 = this.f118129c.c();
            if (interpolatorC2 != null) {
                f7 = interpolatorC2.getInterpolation(f7);
            }
            float fB2 = jVar2.b();
            return this.f118132f.evaluate((f7 - fB2) / (this.f118129c.b() - fB2), jVar2.e(), this.f118129c.e());
        }
        j jVar3 = this.f118128b;
        while (i8 < this.f118127a) {
            j jVar4 = this.f118131e.get(i8);
            if (f7 < jVar4.b()) {
                Interpolator interpolatorC3 = jVar4.c();
                if (interpolatorC3 != null) {
                    f7 = interpolatorC3.getInterpolation(f7);
                }
                float fB3 = jVar3.b();
                return this.f118132f.evaluate((f7 - fB3) / (jVar4.b() - fB3), jVar3.e(), jVar4.e());
            }
            i8++;
            jVar3 = jVar4;
        }
        return this.f118129c.e();
    }

    public void g(p pVar) {
        this.f118132f = pVar;
    }

    public String toString() {
        String strM986 = dc.m986(1246556128);
        for (int i7 = 0; i7 < this.f118127a; i7++) {
            strM986 = strM986 + this.f118131e.get(i7).e() + "  ";
        }
        return strM986;
    }
}
