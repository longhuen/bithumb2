package com.scichart.core.model;

import I4.d;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class IntegerValues implements d<Integer> {
    private int[] items;
    private int size;

    public IntegerValues() {
        this.items = new int[0];
    }

    private void changeCapacity(int i7) {
        int i8 = this.size;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.items = new int[0];
                return;
            }
            int[] iArr = new int[i7];
            if (i8 > 0) {
                System.arraycopy(this.items, 0, iArr, 0, i8);
            }
            this.items = iArr;
        }
    }

    private void ensureCapacity(int i7) {
        int[] iArr = this.items;
        if (iArr.length < i7) {
            int length = iArr.length == 0 ? 4 : iArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            changeCapacity(i7);
        }
    }

    public void add(int i7) {
        ensureCapacity(this.size + 1);
        int[] iArr = this.items;
        int i8 = this.size;
        this.size = i8 + 1;
        iArr[i8] = i7;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.size = 0;
    }

    public void disposeItems() {
        clear();
        this.items = new int[0];
    }

    public int get(int i7) {
        if (i7 < this.size) {
            return this.items[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public int[] getItemsArray() {
        return this.items;
    }

    @Override // I4.d
    public Class<Integer> getValuesType() {
        return Integer.class;
    }

    public void remove(int i7) {
        int i8 = this.size;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.size = i9;
        int[] iArr = this.items;
        System.arraycopy(iArr, i7 + 1, iArr, i7, i9 - i7);
    }

    public void set(int i7, int i8) {
        if (i7 >= this.size) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.items[i7] = i8;
    }

    public void setSize(int i7) {
        ensureCapacity(i7);
        this.size = i7;
    }

    @Override // I4.d
    public int size() {
        return this.size;
    }

    public IntegerValues(int i7) {
        if (i7 >= 0) {
            this.items = new int[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public void add(int i7, int i8) {
        int i9 = this.size;
        if (i7 <= i9) {
            ensureCapacity(i9 + 1);
            int i10 = this.size;
            if (i7 < i10) {
                int[] iArr = this.items;
                System.arraycopy(iArr, i7, iArr, i7 + 1, i10 - i7);
            }
            this.items[i7] = i8;
            this.size++;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("location");
    }

    public IntegerValues(int[] iArr) {
        this.items = iArr;
        this.size = iArr.length;
    }

    public void add(int[] iArr) {
        add(iArr, 0, iArr.length);
    }

    public void add(int[] iArr, int i7, int i8) {
        ensureCapacity(this.size + i8);
        System.arraycopy(iArr, i7, this.items, this.size, i8);
        this.size += i8;
    }
}
