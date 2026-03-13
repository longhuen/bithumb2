package R4;

/* JADX INFO: loaded from: classes5.dex */
public enum e {
    TA_Input_Price,
    TA_Input_Real,
    TA_Input_Integer;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static e[] valuesCustom() {
        e[] eVarArrValuesCustom = values();
        int length = eVarArrValuesCustom.length;
        e[] eVarArr = new e[length];
        System.arraycopy(eVarArrValuesCustom, 0, eVarArr, 0, length);
        return eVarArr;
    }
}
