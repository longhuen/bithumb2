package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1ySDK {
    final int AFAdRevenueData;
    final int getCurrencyIso4217Code;

    @NotNull
    final String getMediationNetwork;
    final int getMonetizationNetwork;
    final int getRevenue;

    public AFg1ySDK(int i7, int i8, int i9, int i10, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.getMonetizationNetwork = i7;
        this.AFAdRevenueData = i8;
        this.getRevenue = i9;
        this.getCurrencyIso4217Code = i10;
        this.getMediationNetwork = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFg1ySDK)) {
            return false;
        }
        AFg1ySDK aFg1ySDK = (AFg1ySDK) obj;
        return this.getMonetizationNetwork == aFg1ySDK.getMonetizationNetwork && this.AFAdRevenueData == aFg1ySDK.AFAdRevenueData && this.getRevenue == aFg1ySDK.getRevenue && this.getCurrencyIso4217Code == aFg1ySDK.getCurrencyIso4217Code && Intrinsics.g(this.getMediationNetwork, aFg1ySDK.getMediationNetwork);
    }

    public final int hashCode() {
        return (((((((this.getMonetizationNetwork * 31) + this.AFAdRevenueData) * 31) + this.getRevenue) * 31) + this.getCurrencyIso4217Code) * 31) + this.getMediationNetwork.hashCode();
    }

    @NotNull
    public final String toString() {
        return "CmpTcfData(policyVersion=" + this.getMonetizationNetwork + ", gdprApplies=" + this.AFAdRevenueData + ", cmpSdkId=" + this.getRevenue + ", cmpSdkVersion=" + this.getCurrencyIso4217Code + ", tcString=" + this.getMediationNetwork + ")";
    }
}
