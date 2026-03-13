package com.scichart.core.model;

import I4.d;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class DoubleValues implements d<Double> {
    private double[] items;
    private int size;

    public DoubleValues() {
        this.items = new double[0];
    }

    private void changeCapacity(int i7) {
        int i8 = this.size;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.items = new double[0];
                return;
            }
            double[] dArr = new double[i7];
            if (i8 > 0) {
                System.arraycopy(this.items, 0, dArr, 0, i8);
            }
            this.items = dArr;
        }
    }

    private void ensureCapacity(int i7) {
        double[] dArr = this.items;
        if (dArr.length < i7) {
            int length = dArr.length == 0 ? 4 : dArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            changeCapacity(i7);
        }
    }

    public void add(double d7) {
        ensureCapacity(this.size + 1);
        double[] dArr = this.items;
        int i7 = this.size;
        this.size = i7 + 1;
        dArr[i7] = d7;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.size = 0;
    }

    public void disposeItems() {
        clear();
        this.items = new double[0];
    }

    public double get(int i7) {
        if (i7 < this.size) {
            return this.items[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public double[] getItemsArray() {
        return this.items;
    }

    @Override // I4.d
    public Class<Double> getValuesType() {
        return Double.class;
    }

    public void remove(int i7) {
        int i8 = this.size;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.size = i9;
        double[] dArr = this.items;
        System.arraycopy(dArr, i7 + 1, dArr, i7, i9 - i7);
    }

    public void set(int i7, double d7) {
        if (i7 >= this.size) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.items[i7] = d7;
    }

    public void setSize(int i7) {
        ensureCapacity(i7);
        this.size = i7;
    }

    @Override // I4.d
    public int size() {
        return this.size;
    }

    public DoubleValues(int i7) {
        if (i7 >= 0) {
            this.items = new double[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public void add(int i7, double d7) {
        int i8 = this.size;
        if (i7 <= i8) {
            ensureCapacity(i8 + 1);
            int i9 = this.size;
            if (i7 < i9) {
                double[] dArr = this.items;
                System.arraycopy(dArr, i7, dArr, i7 + 1, i9 - i7);
            }
            this.items[i7] = d7;
            this.size++;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("location");
    }

    public DoubleValues(double[] dArr) {
        this.items = dArr;
        this.size = dArr.length;
    }

    public void add(double[] dArr) {
        add(dArr, 0, dArr.length);
    }

    public void add(double[] dArr, int i7, int i8) {
        ensureCapacity(this.size + i8);
        System.arraycopy(dArr, i7, this.items, this.size, i8);
        this.size += i8;
    }
}
