package com.appsflyer.internal;

import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFh1mSDK {

    @androidx.annotation.P
    public Map<String, Object> AFAdRevenueData;
    public String areAllFieldsValid;
    public String component1;
    public int component2;
    public String component3;
    public String component4;
    private final boolean copy;

    @androidx.annotation.P
    public String copydefault;
    public final Map<String, String> getCurrencyIso4217Code;

    @androidx.annotation.P
    public String getMediationNetwork;
    public Map<String, Object> getMonetizationNetwork;

    @androidx.annotation.P
    public AppsFlyerRequestListener getRevenue;
    private byte[] hashCode;

    public AFh1mSDK() {
        this(null, null, null);
    }

    public abstract AFe1oSDK AFAdRevenueData();

    public final AFh1mSDK AFAdRevenueData(String str, Object obj) {
        synchronized (this.getMonetizationNetwork) {
            this.getMonetizationNetwork.put(str, obj);
        }
        return this;
    }

    public boolean component1() {
        return true;
    }

    public boolean component3() {
        return true;
    }

    public boolean component4() {
        return false;
    }

    public final AFh1mSDK getCurrencyIso4217Code(int i7) {
        this.component2 = i7;
        synchronized (this.getMonetizationNetwork) {
            try {
                if (this.getMonetizationNetwork.containsKey("counter")) {
                    this.getMonetizationNetwork.put("counter", Integer.toString(i7));
                }
                if (this.getMonetizationNetwork.containsKey("launch_counter")) {
                    this.getMonetizationNetwork.put("launch_counter", Integer.toString(i7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public boolean getMediationNetwork() {
        return true;
    }

    public final AFh1mSDK getMonetizationNetwork(Map<String, ?> map) {
        synchronized (map) {
            this.getMonetizationNetwork.putAll(map);
        }
        return this;
    }

    public final boolean getRevenue() {
        return this.areAllFieldsValid == null && this.component3 == null;
    }

    public AFh1mSDK(@androidx.annotation.P String str, @androidx.annotation.P String str2, @androidx.annotation.P Boolean bool) {
        this.getMonetizationNetwork = new HashMap();
        this.getCurrencyIso4217Code = new HashMap();
        this.areAllFieldsValid = str;
        this.component4 = str2;
        this.copy = bool != null ? bool.booleanValue() : true;
    }

    public final byte[] getMonetizationNetwork() {
        return this.hashCode;
    }

    public static boolean getMonetizationNetwork(double d7) {
        if (d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d7 >= 1.0d) {
            return false;
        }
        if (d7 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return true;
        }
        int i7 = (int) (1.0d / d7);
        if (i7 + 1 > 0) {
            return ((int) ((Math.random() * ((double) i7)) + 1.0d)) != i7;
        }
        throw new IllegalArgumentException("Unsupported max value");
    }

    public final AFh1mSDK getCurrencyIso4217Code(byte[] bArr) {
        this.hashCode = bArr;
        return this;
    }

    public final boolean getCurrencyIso4217Code() {
        return this.copy;
    }
}
