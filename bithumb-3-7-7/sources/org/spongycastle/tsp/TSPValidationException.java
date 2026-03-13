package org.spongycastle.tsp;

/* JADX INFO: loaded from: classes6.dex */
public class TSPValidationException extends TSPException {
    private int failureCode;

    public TSPValidationException(String str) {
        super(str);
        this.failureCode = -1;
    }

    public int getFailureCode() {
        return this.failureCode;
    }

    public TSPValidationException(String str, int i7) {
        super(str);
        this.failureCode = i7;
    }
}
