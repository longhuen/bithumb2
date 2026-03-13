package com.scichart.data.model;

import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o<T extends Comparable<T>> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Comparable f125699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Comparable f125700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f125701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.scichart.data.numerics.math.f<T> f125702d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f125703a;

        static {
            int[] iArr = new int[p.values().length];
            f125703a = iArr;
            try {
                iArr[p.Min.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f125703a[p.Max.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f125703a[p.MinMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected o(o<T> oVar, com.scichart.data.numerics.math.f<T> fVar) {
        this(oVar.f125699a, oVar.f125700b, fVar);
    }

    private void a(Comparable comparable, Comparable comparable2) {
        Comparable comparable3 = this.f125702d.compare((T) this.f125699a, (T) comparable) < 0 ? comparable : this.f125699a;
        if (this.f125702d.compare((T) comparable3, (T) comparable2) > 0) {
            comparable3 = comparable2;
        }
        if (this.f125702d.compare((T) this.f125700b, (T) comparable2) <= 0) {
            comparable2 = this.f125700b;
        }
        if (this.f125702d.compare((T) comparable2, (T) comparable) >= 0) {
            comparable = comparable2;
        }
        fb(comparable3, comparable);
    }

    private synchronized void b(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, int i7) {
        int size = this.f125701c.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((i) this.f125701c.get(i8)).a(comparable, comparable2, comparable3, comparable4, i7);
        }
    }

    @Override // com.scichart.data.model.h
    public boolean A6() {
        return yc().compareTo(this.f125702d.c()) == 0;
    }

    @Override // com.scichart.data.model.h
    public final boolean A8(T t7) {
        return this.f125699a.compareTo(t7) <= 0 && this.f125700b.compareTo(t7) >= 0;
    }

    @Override // com.scichart.data.model.h
    public boolean B6() {
        return com.scichart.core.utility.b.o(this.f125699a) && com.scichart.core.utility.b.o(this.f125700b);
    }

    @Override // com.scichart.data.model.h
    public final void Ed(h<T> hVar) {
        N8(hVar.getMin(), hVar.getMax());
    }

    @Override // com.scichart.data.model.h
    public final void Hc(double d7, double d8, h<T> hVar) {
        ra(Math.max(d7, hVar.T1()), Math.min(d8, hVar.O1()));
    }

    @Override // com.scichart.data.model.h
    public final boolean J8() {
        return this.f125699a.compareTo(this.f125700b) <= 0;
    }

    @Override // com.scichart.data.model.h
    public final void Kc(T t7) {
        if (Objects.equals(this.f125699a, t7)) {
            return;
        }
        Comparable comparable = this.f125699a;
        this.f125699a = t7;
        Comparable comparable2 = this.f125700b;
        b(comparable, comparable2, t7, comparable2, 2);
    }

    @Override // com.scichart.data.model.h
    public final void N8(T t7, T t8) {
        fb(com.scichart.core.utility.b.t(this.f125699a, t7), com.scichart.core.utility.b.s(this.f125700b, t8));
    }

    @Override // com.scichart.data.model.h
    public final com.scichart.data.numerics.math.f<T> Pa() {
        return this.f125702d;
    }

    @Override // com.scichart.data.model.h
    public final void Rb(T t7) {
        if (Objects.equals(this.f125700b, t7)) {
            return;
        }
        Comparable comparable = this.f125700b;
        this.f125700b = t7;
        Comparable comparable2 = this.f125699a;
        b(comparable2, comparable, comparable2, t7, 1);
    }

    @Override // com.scichart.data.model.h
    public final void S8(h<T> hVar) {
        a(hVar.getMin(), hVar.getMax());
    }

    @Override // com.scichart.data.model.h
    public final void Y2(double d7, double d8) {
        ia(this.f125702d.k(d7), this.f125702d.k(d8));
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public abstract h<T> mo957clone() throws CloneNotSupportedException;

    @Override // com.scichart.data.model.h
    public final synchronized void d5(i<T> iVar) {
        this.f125701c.remove(iVar);
    }

    @Override // com.scichart.data.model.h
    public final void d9(h<T> hVar) {
        fb(hVar.getMin(), hVar.getMax());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f125700b.equals(oVar.f125700b) && this.f125699a.equals(oVar.f125699a);
    }

    @Override // com.scichart.data.model.h
    public final void fb(T t7, T t8) {
        if (Objects.equals(this.f125699a, t7) && Objects.equals(this.f125700b, t8)) {
            return;
        }
        ia(t7, t8);
    }

    @Override // com.scichart.data.model.h
    public final T getMax() {
        return (T) this.f125700b;
    }

    @Override // com.scichart.data.model.h
    public final T getMin() {
        return (T) this.f125699a;
    }

    public int hashCode() {
        return (this.f125700b.hashCode() * 31) + this.f125699a.hashCode();
    }

    @Override // com.scichart.data.model.h
    public final void ia(T t7, T t8) {
        Comparable comparable = this.f125699a;
        Comparable comparable2 = this.f125700b;
        this.f125699a = t7;
        this.f125700b = t8;
        b(comparable, comparable2, t7, t8, 0);
    }

    @Override // com.scichart.data.model.h
    public final void j9(h<T> hVar, p pVar) {
        Comparable min;
        Comparable max;
        int i7 = a.f125703a[pVar.ordinal()];
        if (i7 == 1) {
            min = hVar.getMin();
            max = this.f125700b;
        } else if (i7 != 2) {
            min = hVar.getMin();
            max = hVar.getMax();
        } else {
            min = this.f125699a;
            max = hVar.getMax();
        }
        a(min, max);
    }

    @Override // com.scichart.data.model.h
    public final void ra(double d7, double d8) {
        fb(this.f125702d.k(d7), this.f125702d.k(d8));
    }

    public String toString() {
        return String.format("%s (Min = %s, Max = %s)", getClass().toString(), this.f125699a.toString(), this.f125700b.toString());
    }

    @Override // com.scichart.data.model.h
    public final void xa(i<T> iVar) {
        com.scichart.core.utility.g.h(iVar, "observer");
        synchronized (this) {
            com.scichart.core.utility.k.n(this.f125701c, iVar);
        }
    }

    @Override // com.scichart.data.model.h
    public T yc() {
        return this.f125702d.l((T) this.f125700b, (T) this.f125699a);
    }

    protected o(T t7, T t8, com.scichart.data.numerics.math.f<T> fVar) {
        this.f125701c = new ArrayList();
        this.f125700b = t8;
        this.f125699a = t7;
        this.f125702d = fVar;
    }
}
