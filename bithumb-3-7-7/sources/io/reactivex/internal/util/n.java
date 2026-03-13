package io.reactivex.internal.util;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f137637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f137638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f137639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile int f137640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f137641e;

    public n(int i7) {
        this.f137637a = i7;
    }

    public void a(Object obj) {
        if (this.f137640d == 0) {
            Object[] objArr = new Object[this.f137637a + 1];
            this.f137638b = objArr;
            this.f137639c = objArr;
            objArr[0] = obj;
            this.f137641e = 1;
            this.f137640d = 1;
            return;
        }
        int i7 = this.f137641e;
        int i8 = this.f137637a;
        if (i7 != i8) {
            this.f137639c[i7] = obj;
            this.f137641e = i7 + 1;
            this.f137640d++;
        } else {
            Object[] objArr2 = new Object[i8 + 1];
            objArr2[0] = obj;
            this.f137639c[i8] = objArr2;
            this.f137639c = objArr2;
            this.f137641e = 1;
            this.f137640d++;
        }
    }

    public Object[] b() {
        return this.f137638b;
    }

    public int c() {
        return this.f137640d;
    }

    public String toString() {
        int i7 = this.f137637a;
        int i8 = this.f137640d;
        ArrayList arrayList = new ArrayList(i8 + 1);
        Object[] objArrB = b();
        int i9 = 0;
        while (true) {
            int i10 = 0;
            while (i9 < i8) {
                arrayList.add(objArrB[i10]);
                i9++;
                i10++;
                if (i10 == i7) {
                    break;
                }
            }
            return arrayList.toString();
            objArrB = objArrB[i7];
        }
    }
}
