package com.tictactec.ta.lib.test;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public List<Object[]> a(Object[] objArr) {
        List<Object[]> listA;
        if (objArr.length > 1) {
            Object[] objArr2 = new Object[objArr.length - 1];
            int i7 = 0;
            while (i7 < objArr.length - 1) {
                int i8 = i7 + 1;
                objArr2[i7] = objArr[i8];
                i7 = i8;
            }
            listA = a(objArr2);
        } else {
            listA = null;
        }
        ArrayList arrayList = new ArrayList();
        if (objArr.length == 0) {
            arrayList.add(objArr);
        } else if (objArr[0].getClass().isArray()) {
            for (Object obj : (Object[]) objArr[0]) {
                b(arrayList, listA, obj);
            }
        } else {
            b(arrayList, listA, objArr[0]);
        }
        return arrayList;
    }

    void b(List<Object[]> list, List<Object[]> list2, Object obj) {
        if (list2 == null) {
            list.add(new Object[]{obj});
            return;
        }
        for (Object[] objArr : list2) {
            Object[] objArr2 = new Object[objArr.length + 1];
            objArr2[0] = obj;
            int i7 = 0;
            while (i7 < objArr.length) {
                int i8 = i7 + 1;
                objArr2[i8] = objArr[i7];
                i7 = i8;
            }
            list.add(objArr2);
        }
    }
}
