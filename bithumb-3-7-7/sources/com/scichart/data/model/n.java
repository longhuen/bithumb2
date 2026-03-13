package com.scichart.data.model;

import java.lang.Comparable;
import java.lang.Number;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n<T extends Number & Comparable<T>> extends o<T> {
    /* JADX WARN: Multi-variable type inference failed */
    protected n(T t7, T t8, com.scichart.data.numerics.math.f<T> fVar) {
        super(t7, t8, fVar);
    }

    @Override // com.scichart.data.model.h
    public final double O1() {
        return getMax().doubleValue();
    }

    @Override // com.scichart.data.model.h
    public final double T1() {
        return getMin().doubleValue();
    }

    protected n(n<T> nVar, com.scichart.data.numerics.math.f<T> fVar) {
        super(nVar, fVar);
    }
}
