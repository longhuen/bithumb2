package com.tictactec.ta.lib;

/* JADX INFO: loaded from: classes5.dex */
public enum f {
    Adx,
    Adxr,
    Atr,
    Cmo,
    Dx,
    Ema,
    HtDcPeriod,
    HtDcPhase,
    HtPhasor,
    HtSine,
    HtTrendline,
    HtTrendMode,
    Kama,
    Mama,
    Mfi,
    MinusDI,
    MinusDM,
    Natr,
    PlusDI,
    PlusDM,
    Rsi,
    StochRsi,
    T3,
    All,
    None;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static f[] valuesCustom() {
        f[] fVarArrValuesCustom = values();
        int length = fVarArrValuesCustom.length;
        f[] fVarArr = new f[length];
        System.arraycopy(fVarArrValuesCustom, 0, fVarArr, 0, length);
        return fVarArr;
    }
}
