package com.tictactec.ta.lib.meta;

/* JADX INFO: loaded from: classes5.dex */
public class i implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f127493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Class[] f127494b;

    public i() {
    }

    public Class[] a() {
        return this.f127494b;
    }

    public String b() {
        return this.f127493a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        int iCompareTo = this.f127493a.compareTo(iVar.f127493a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Class[] clsArr = this.f127494b;
        int length = clsArr.length;
        Class[] clsArr2 = iVar.f127494b;
        if (length != clsArr2.length) {
            return clsArr.length - clsArr2.length;
        }
        int i7 = 0;
        while (true) {
            Class[] clsArr3 = this.f127494b;
            if (i7 >= clsArr3.length) {
                return 0;
            }
            int iCompareTo2 = clsArr3[i7].getName().compareTo(iVar.f127494b[i7].getName());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            i7++;
        }
    }

    public i(String str, Class[] clsArr) {
        this.f127493a = str;
        this.f127494b = clsArr;
    }
}
