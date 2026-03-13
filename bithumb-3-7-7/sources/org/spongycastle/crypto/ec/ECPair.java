package org.spongycastle.crypto.ec;

import org.spongycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes6.dex */
public class ECPair {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ECPoint f154198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ECPoint f154199y;

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f154198x = eCPoint;
        this.f154199y = eCPoint2;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public ECPoint getX() {
        return this.f154198x;
    }

    public ECPoint getY() {
        return this.f154199y;
    }

    public int hashCode() {
        return this.f154198x.hashCode() + (this.f154199y.hashCode() * 37);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }
}
