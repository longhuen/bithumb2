package com.scichart.core.model;

import I4.d;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class FloatValues implements d<Float> {
    private float[] items;
    private int size;

    public FloatValues() {
        this.items = new float[0];
    }

    private void changeCapacity(int i7) {
        int i8 = this.size;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.items = new float[0];
                return;
            }
            float[] fArr = new float[i7];
            if (i8 > 0) {
                System.arraycopy(this.items, 0, fArr, 0, i8);
            }
            this.items = fArr;
        }
    }

    private void ensureCapacity(int i7) {
        float[] fArr = this.items;
        if (fArr.length < i7) {
            int length = fArr.length == 0 ? 4 : fArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            changeCapacity(i7);
        }
    }

    public void add(float f7) {
        ensureCapacity(this.size + 1);
        float[] fArr = this.items;
        int i7 = this.size;
        this.size = i7 + 1;
        fArr[i7] = f7;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.size = 0;
    }

    public void disposeItems() {
        clear();
        this.items = new float[0];
    }

    public float get(int i7) {
        if (i7 < this.size) {
            return this.items[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public float[] getItemsArray() {
        return this.items;
    }

    @Override // I4.d
    public Class<Float> getValuesType() {
        return Float.class;
    }

    public void remove(int i7) {
        int i8 = this.size;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.size = i9;
        float[] fArr = this.items;
        System.arraycopy(fArr, i7 + 1, fArr, i7, i9 - i7);
    }

    public void set(int i7, float f7) {
        if (i7 >= this.size) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.items[i7] = f7;
    }

    public void setSize(int i7) {
        ensureCapacity(i7);
        this.size = i7;
    }

    @Override // I4.d
    public int size() {
        return this.size;
    }

    public FloatValues(int i7) {
        if (i7 >= 0) {
            this.items = new float[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public void add(int i7, float f7) {
        int i8 = this.size;
        if (i7 <= i8) {
            ensureCapacity(i8 + 1);
            int i9 = this.size;
            if (i7 < i9) {
                float[] fArr = this.items;
                System.arraycopy(fArr, i7, fArr, i7 + 1, i9 - i7);
            }
            this.items[i7] = f7;
            this.size++;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("location");
    }

    public FloatValues(float[] fArr) {
        this.items = fArr;
        this.size = fArr.length;
    }

    public void add(float[] fArr) {
        add(fArr, 0, fArr.length);
    }

    public void add(float[] fArr, int i7, int i8) {
        ensureCapacity(this.size + i8);
        System.arraycopy(fArr, i7, this.items, this.size, i8);
        this.size += i8;
    }
}
