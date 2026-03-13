package R4;

/* JADX INFO: loaded from: classes5.dex */
public enum m {
    TA_Output_Real,
    TA_Output_Integer;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static m[] valuesCustom() {
        m[] mVarArrValuesCustom = values();
        int length = mVarArrValuesCustom.length;
        m[] mVarArr = new m[length];
        System.arraycopy(mVarArrValuesCustom, 0, mVarArr, 0, length);
        return mVarArr;
    }
}
