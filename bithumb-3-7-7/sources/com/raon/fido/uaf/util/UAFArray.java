package com.raon.fido.uaf.util;

import com.raon.fido.uaf.protocol.UAFObject;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class UAFArray {
    public static UAFObject[] c(UAFObject uAFObject, UAFObject[] uAFObjectArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(uAFObjectArr));
        arrayList.add(uAFObject);
        return (UAFObject[]) arrayList.toArray(new UAFObject[arrayList.size()]);
    }

    public static Object[] c(Object obj, Object[] objArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
        arrayList.add(obj);
        return arrayList.toArray(new Object[arrayList.size()]);
    }
}
