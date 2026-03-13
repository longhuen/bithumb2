package org.spongycastle.crypto.params;

/* JADX INFO: loaded from: classes6.dex */
public class GOST3410ValidationParameters {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f154383c;
    private long cL;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f154384x0;
    private long x0L;

    public GOST3410ValidationParameters(int i7, int i8) {
        this.f154384x0 = i7;
        this.f154383c = i8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410ValidationParameters)) {
            return false;
        }
        GOST3410ValidationParameters gOST3410ValidationParameters = (GOST3410ValidationParameters) obj;
        return gOST3410ValidationParameters.f154383c == this.f154383c && gOST3410ValidationParameters.f154384x0 == this.f154384x0 && gOST3410ValidationParameters.cL == this.cL && gOST3410ValidationParameters.x0L == this.x0L;
    }

    public int getC() {
        return this.f154383c;
    }

    public long getCL() {
        return this.cL;
    }

    public int getX0() {
        return this.f154384x0;
    }

    public long getX0L() {
        return this.x0L;
    }

    public int hashCode() {
        int i7 = this.f154384x0 ^ this.f154383c;
        long j7 = this.x0L;
        int i8 = (i7 ^ ((int) j7)) ^ ((int) (j7 >> 32));
        long j8 = this.cL;
        return (i8 ^ ((int) j8)) ^ ((int) (j8 >> 32));
    }

    public GOST3410ValidationParameters(long j7, long j8) {
        this.x0L = j7;
        this.cL = j8;
    }
}
