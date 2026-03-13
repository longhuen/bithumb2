package com.scichart.core.cpp;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public class IntVector extends AbstractList<Integer> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient long f125459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient boolean f125460b;

    protected IntVector(long j7, boolean z7) {
        this.f125460b = z7;
        this.f125459a = j7;
    }

    protected static long A(IntVector intVector) {
        if (intVector == null) {
            return 0L;
        }
        return intVector.f125459a;
    }

    private void l(int i7) {
        SciChartCoreNativeJNI.IntVector_doAdd__SWIG_0(this.f125459a, this, i7);
    }

    private void o(int i7, int i8) {
        SciChartCoreNativeJNI.IntVector_doAdd__SWIG_1(this.f125459a, this, i7, i8);
    }

    private int p(int i7) {
        return SciChartCoreNativeJNI.IntVector_doGet(this.f125459a, this, i7);
    }

    private int q(int i7) {
        return SciChartCoreNativeJNI.IntVector_doRemove(this.f125459a, this, i7);
    }

    private void r(int i7, int i8) {
        SciChartCoreNativeJNI.IntVector_doRemoveRange(this.f125459a, this, i7, i8);
    }

    private int t(int i7, int i8) {
        return SciChartCoreNativeJNI.IntVector_doSet(this.f125459a, this, i7, i8);
    }

    private int v() {
        return SciChartCoreNativeJNI.IntVector_doSize(this.f125459a, this);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i7) {
        ((AbstractList) this).modCount++;
        return Integer.valueOf(q(i7));
    }

    public void C(long j7) {
        SciChartCoreNativeJNI.IntVector_reserve(this.f125459a, this, j7);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public Integer set(int i7, Integer num) {
        return Integer.valueOf(t(i7, num.intValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Integer num) {
        ((AbstractList) this).modCount++;
        o(i7, num.intValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        SciChartCoreNativeJNI.IntVector_clear(this.f125459a, this);
    }

    protected void finalize() {
        j();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        ((AbstractList) this).modCount++;
        l(num.intValue());
        return true;
    }

    public long i() {
        return SciChartCoreNativeJNI.IntVector_capacity(this.f125459a, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return SciChartCoreNativeJNI.IntVector_isEmpty(this.f125459a, this);
    }

    public synchronized void j() {
        try {
            long j7 = this.f125459a;
            if (j7 != 0) {
                if (this.f125460b) {
                    this.f125460b = false;
                    SciChartCoreNativeJNI.delete_IntVector(j7);
                }
                this.f125459a = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        ((AbstractList) this).modCount++;
        r(i7, i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return v();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Integer get(int i7) {
        return Integer.valueOf(p(i7));
    }

    public IntVector(int[] iArr) {
        this();
        C(iArr.length);
        for (int i7 : iArr) {
            add(Integer.valueOf(i7));
        }
    }

    public IntVector(Iterable<Integer> iterable) {
        this();
        for (Integer num : iterable) {
            num.intValue();
            add(num);
        }
    }

    public IntVector() {
        this(SciChartCoreNativeJNI.new_IntVector__SWIG_0(), true);
    }

    public IntVector(IntVector intVector) {
        this(SciChartCoreNativeJNI.new_IntVector__SWIG_1(A(intVector), intVector), true);
    }

    public IntVector(int i7, int i8) {
        this(SciChartCoreNativeJNI.new_IntVector__SWIG_2(i7, i8), true);
    }
}
