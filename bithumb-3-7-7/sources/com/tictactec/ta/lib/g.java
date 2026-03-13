package com.tictactec.ta.lib;

/* JADX INFO: loaded from: classes5.dex */
public enum g {
    Sma,
    Ema,
    Wma,
    Dema,
    Tema,
    Trima,
    Kama,
    Mama,
    T3;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static g[] valuesCustom() {
        g[] gVarArrValuesCustom = values();
        int length = gVarArrValuesCustom.length;
        g[] gVarArr = new g[length];
        System.arraycopy(gVarArrValuesCustom, 0, gVarArr, 0, length);
        return gVarArr;
    }
}
