package com.scichart.charting.numerics.deltaCalculators;

import com.xshield.dc;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public class a<T extends Comparable<T>> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Comparable f123933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Comparable f123934b;

    public a(T t7, T t8) {
        this.f123933a = t7;
        this.f123934b = t8;
    }

    @Override // com.scichart.charting.numerics.deltaCalculators.d
    public final T L0() {
        return (T) this.f123933a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f123933a.equals(aVar.f123933a) && this.f123934b.equals(aVar.f123934b);
    }

    @Override // com.scichart.charting.numerics.deltaCalculators.d
    public final T g1() {
        return (T) this.f123934b;
    }

    @Override // com.scichart.charting.numerics.deltaCalculators.d
    public final void h1(T t7, T t8) {
        this.f123933a = t7;
        this.f123934b = t8;
    }

    public int hashCode() {
        return (this.f123933a.hashCode() * 31) + this.f123934b.hashCode();
    }

    public String toString() {
        return dc.m996(-61654014) + this.f123933a + dc.m990(1111880873) + this.f123934b + '}';
    }
}
