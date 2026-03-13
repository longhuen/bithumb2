package com.xshield;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: db.java */
/* JADX INFO: loaded from: classes6.dex */
final class k {
    private /* synthetic */ k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int iiiIIIiiiI(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        ArrayList arrayList;
        Object[] objArrIiiIIIiiiI;
        IOException[] iOExceptionArr;
        Object obj = b.iiiIIIiiiI((Object) classLoader, b.iiiIIIiiiI("DY@PxQGL")).get(classLoader);
        if (obj == null || (objArrIiiIIIiiiI = iiiIIIiiiI(obj, new ArrayList(list), file, (arrayList = new ArrayList()), classLoader)) == null) {
            return -1;
        }
        b.iiiIIIiiiI(obj, objArrIiiIIIiiiI);
        if (!arrayList.isEmpty()) {
            Field fieldIiiIIIiiiI = b.iiiIIIiiiI(obj, b.iiiIIIiiiI("\\Q@qTQUQV@KgMDHF]GKQ\\q@W]DL]WZK"));
            IOException[] iOExceptionArr2 = (IOException[]) fieldIiiIIIiiiI.get(obj);
            if (iOExceptionArr2 == null) {
                iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[0]);
            } else {
                IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                arrayList.toArray(iOExceptionArr3);
                System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                iOExceptionArr = iOExceptionArr3;
            }
            fieldIiiIIIiiiI.set(obj, iOExceptionArr);
        }
        return 0;
    }

    private static /* synthetic */ Object[] iiiIIIiiiI(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2, ClassLoader classLoader) {
        try {
            Method methodM963iiiIIIiiiI = b.m963iiiIIIiiiI(obj, b.iiiIIIiiiI("UUSQ|Q@qTQUQV@K"));
            return b.IIiIIiIIII == 4 ? (Object[]) methodM963iiiIIIiiiI.invoke(obj, arrayList, file, arrayList2, classLoader) : (Object[]) methodM963iiiIIIiiiI.invoke(obj, arrayList, file, arrayList2);
        } catch (Throwable unused) {
            return null;
        }
    }
}
