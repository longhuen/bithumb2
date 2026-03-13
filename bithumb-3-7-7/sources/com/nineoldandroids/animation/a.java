package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<InterfaceC0971a> f118065a = null;

    /* JADX INFO: renamed from: com.nineoldandroids.animation.a$a, reason: collision with other inner class name */
    public interface InterfaceC0971a {
        void a(a aVar);

        void b(a aVar);

        void c(a aVar);

        void d(a aVar);
    }

    public void a(InterfaceC0971a interfaceC0971a) {
        if (this.f118065a == null) {
            this.f118065a = new ArrayList<>();
        }
        this.f118065a.add(interfaceC0971a);
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            ArrayList<InterfaceC0971a> arrayList = this.f118065a;
            if (arrayList != null) {
                aVar.f118065a = new ArrayList<>();
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    aVar.f118065a.add(arrayList.get(i7));
                }
            }
            return aVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public void c() {
    }

    public void cancel() {
    }

    public abstract long d();

    public ArrayList<InterfaceC0971a> e() {
        return this.f118065a;
    }

    public abstract long f();

    public abstract boolean g();

    public boolean h() {
        return g();
    }

    public void i() {
        ArrayList<InterfaceC0971a> arrayList = this.f118065a;
        if (arrayList != null) {
            arrayList.clear();
            this.f118065a = null;
        }
    }

    public void j(InterfaceC0971a interfaceC0971a) {
        ArrayList<InterfaceC0971a> arrayList = this.f118065a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(interfaceC0971a);
        if (this.f118065a.size() == 0) {
            this.f118065a = null;
        }
    }

    public abstract a k(long j7);

    public abstract void l(Interpolator interpolator);

    public abstract void m(long j7);

    public void n(Object obj) {
    }

    public void o() {
    }

    public void p() {
    }

    public void q() {
    }
}
