package com.xshield;

/* JADX INFO: compiled from: da.java */
/* JADX INFO: loaded from: classes6.dex */
class n implements Runnable {
    n() {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (da.iIiIIIIiii.isEmpty()) {
            da.IiIIIiIiII();
        } else {
            da.IIIIiIIiII.set(true);
            while (true) {
                String[] strArr = (String[]) da.iIiIIIIiii.poll();
                if (strArr == null) {
                    break;
                }
                da.iiiIIIiiiI(strArr);
                da.IIIiiiiIiI = strArr;
            }
            da.IIIIiIIiII.set(false);
        }
        da.iIiIIIiIII.postDelayed(da.IiIIiiiIIi, 64800000L);
    }
}
