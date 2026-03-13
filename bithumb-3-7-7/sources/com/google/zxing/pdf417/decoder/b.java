package com.google.zxing.pdf417.decoder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, Integer> f104276a = new HashMap();

    b() {
    }

    public Integer a(int i7) {
        return this.f104276a.get(Integer.valueOf(i7));
    }

    int[] b() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f104276a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return com.google.zxing.pdf417.a.c(arrayList);
    }

    void c(int i7) {
        Integer num = this.f104276a.get(Integer.valueOf(i7));
        if (num == null) {
            num = 0;
        }
        this.f104276a.put(Integer.valueOf(i7), Integer.valueOf(num.intValue() + 1));
    }
}
