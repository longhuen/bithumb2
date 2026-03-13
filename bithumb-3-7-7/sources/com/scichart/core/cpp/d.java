package com.scichart.core.cpp;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static boolean a(String str) {
        return SciChartCoreNativeJNI.setDesigntimeLicenseKeyW(str);
    }

    public static LicensingMethodResultOutStringRetBool b(String str) {
        return new LicensingMethodResultOutStringRetBool(SciChartCoreNativeJNI.setRuntimeLicenseKeyReturnErrors(str), true);
    }
}
