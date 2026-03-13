package com.nineoldandroids.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f118120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Class f118121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f118122c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f118123d = false;

    static class c extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f118126e;

        c(float f7, Object obj) {
            this.f118120a = f7;
            this.f118126e = obj;
            boolean z7 = obj != null;
            this.f118123d = z7;
            this.f118121b = z7 ? obj.getClass() : Object.class;
        }

        @Override // com.nineoldandroids.animation.j
        public Object e() {
            return this.f118126e;
        }

        @Override // com.nineoldandroids.animation.j
        public void o(Object obj) {
            this.f118126e = obj;
            this.f118123d = obj != null;
        }

        @Override // com.nineoldandroids.animation.j
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c clone() {
            c cVar = new c(b(), this.f118126e);
            cVar.n(c());
            return cVar;
        }
    }

    public static j g(float f7) {
        return new a(f7);
    }

    public static j h(float f7, float f8) {
        return new a(f7, f8);
    }

    public static j i(float f7) {
        return new b(f7);
    }

    public static j j(float f7, int i7) {
        return new b(f7, i7);
    }

    public static j k(float f7) {
        return new c(f7, null);
    }

    public static j l(float f7, Object obj) {
        return new c(f7, obj);
    }

    @Override // 
    /* JADX INFO: renamed from: a */
    public abstract j clone();

    public float b() {
        return this.f118120a;
    }

    public Interpolator c() {
        return this.f118122c;
    }

    public Class d() {
        return this.f118121b;
    }

    public abstract Object e();

    public boolean f() {
        return this.f118123d;
    }

    public void m(float f7) {
        this.f118120a = f7;
    }

    public void n(Interpolator interpolator) {
        this.f118122c = interpolator;
    }

    public abstract void o(Object obj);

    static class a extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f118124e;

        a(float f7, float f8) {
            this.f118120a = f7;
            this.f118124e = f8;
            this.f118121b = Float.TYPE;
            this.f118123d = true;
        }

        @Override // com.nineoldandroids.animation.j
        public Object e() {
            return Float.valueOf(this.f118124e);
        }

        @Override // com.nineoldandroids.animation.j
        public void o(Object obj) {
            if (obj == null || obj.getClass() != Float.class) {
                return;
            }
            this.f118124e = ((Float) obj).floatValue();
            this.f118123d = true;
        }

        @Override // com.nineoldandroids.animation.j
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a(b(), this.f118124e);
            aVar.n(c());
            return aVar;
        }

        public float q() {
            return this.f118124e;
        }

        a(float f7) {
            this.f118120a = f7;
            this.f118121b = Float.TYPE;
        }
    }

    static class b extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f118125e;

        b(float f7, int i7) {
            this.f118120a = f7;
            this.f118125e = i7;
            this.f118121b = Integer.TYPE;
            this.f118123d = true;
        }

        @Override // com.nineoldandroids.animation.j
        public Object e() {
            return Integer.valueOf(this.f118125e);
        }

        @Override // com.nineoldandroids.animation.j
        public void o(Object obj) {
            if (obj == null || obj.getClass() != Integer.class) {
                return;
            }
            this.f118125e = ((Integer) obj).intValue();
            this.f118123d = true;
        }

        @Override // com.nineoldandroids.animation.j
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            b bVar = new b(b(), this.f118125e);
            bVar.n(c());
            return bVar;
        }

        public int q() {
            return this.f118125e;
        }

        b(float f7) {
            this.f118120a = f7;
            this.f118121b = Integer.TYPE;
        }
    }
}
