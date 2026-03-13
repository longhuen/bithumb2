package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public class AFd1eSDK {
    public final long getRevenue;

    public AFd1eSDK(long j7) {
        this.getRevenue = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.getRevenue == ((AFd1eSDK) obj).getRevenue;
    }

    public int hashCode() {
        long j7 = this.getRevenue;
        return (int) (j7 ^ (j7 >>> 32));
    }
}
