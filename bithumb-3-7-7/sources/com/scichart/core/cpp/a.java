package com.scichart.core.cpp;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient long f125463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient boolean f125464b;

    protected a(long j7, boolean z7) {
        this.f125464b = z7;
        this.f125463a = j7;
    }

    public static String A() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameMac2d();
    }

    public static String B() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameMac3d();
    }

    public static String C() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameWpf2d();
    }

    public static String D() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameWpf3d();
    }

    public static int E() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseType();
    }

    public static String F() {
        return SciChartCoreNativeJNI.NativeCredentials_getOrderId();
    }

    public static String G() {
        return SciChartCoreNativeJNI.NativeCredentials_getProductCode();
    }

    public static String H() {
        return SciChartCoreNativeJNI.NativeCredentials_getRuntimeKeyStatus();
    }

    public static int I(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_hasFeature(str);
    }

    public static String J(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_hash256Encode64(str);
    }

    public static boolean K(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_mergeRuntimeLicenseKey(str);
    }

    public static boolean L(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_mergeRuntimeLicenseKeyW(str);
    }

    public static boolean M() {
        return SciChartCoreNativeJNI.NativeCredentials_requiresValidation();
    }

    public static void N() {
        SciChartCoreNativeJNI.NativeCredentials_resetRuntimeLicense();
    }

    public static boolean O(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_setAssemblyName(str);
    }

    public static boolean P(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_setDesigntimeLicenseKey(str);
    }

    public static boolean Q(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_setDesigntimeLicenseKeyW(str);
    }

    public static boolean R(String str, c cVar) {
        return SciChartCoreNativeJNI.NativeCredentials_setRuntimeLicenseKey(str, c.a(cVar));
    }

    public static LicensingMethodResultOutStringRetBool S(String str) {
        return new LicensingMethodResultOutStringRetBool(SciChartCoreNativeJNI.NativeCredentials_setRuntimeLicenseKeyReturnErrors(str), true);
    }

    public static boolean T(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_setRuntimeLicenseKeyW(str);
    }

    public static String U(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_validateChallenge(str);
    }

    public static int a(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_applyLicenseResponse(str);
    }

    public static boolean b(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_checkDomain(str);
    }

    public static boolean c() {
        return SciChartCoreNativeJNI.NativeCredentials_checkLicenseByUrl();
    }

    public static boolean d() {
        return SciChartCoreNativeJNI.NativeCredentials_checkLicenseValid();
    }

    public static boolean e() {
        return SciChartCoreNativeJNI.NativeCredentials_checkMachineIdValid();
    }

    public static String g() {
        return SciChartCoreNativeJNI.NativeCredentials_dump();
    }

    public static boolean h() {
        return SciChartCoreNativeJNI.NativeCredentials_getAllowDebugging();
    }

    public static String i() {
        return SciChartCoreNativeJNI.NativeCredentials_getBuildStamp();
    }

    protected static long j(a aVar) {
        if (aVar == null) {
            return 0L;
        }
        return aVar.f125463a;
    }

    public static int k() {
        return SciChartCoreNativeJNI.NativeCredentials_getDeveloperCount();
    }

    public static String l(String str) {
        return SciChartCoreNativeJNI.NativeCredentials_getEncrypted(str);
    }

    public static String m() {
        return SciChartCoreNativeJNI.NativeCredentials_getEncryptedOrderId();
    }

    public static String n() {
        return SciChartCoreNativeJNI.NativeCredentials_getExpiryDate();
    }

    public static String o() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseChallenge();
    }

    public static int p() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseDaysRemaining();
    }

    public static String q() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseErrors();
    }

    public static String r() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureName2d();
    }

    public static String s() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureName3d();
    }

    public static String t() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameAndroid2d();
    }

    public static String u() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameAndroid3d();
    }

    public static String v() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameEnterprise();
    }

    public static String w() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameIos2d();
    }

    public static String x() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameIos3d();
    }

    public static String y() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameJS2d();
    }

    public static String z() {
        return SciChartCoreNativeJNI.NativeCredentials_getLicenseFeatureNameJS3d();
    }

    public synchronized void f() {
        try {
            long j7 = this.f125463a;
            if (j7 != 0) {
                if (this.f125464b) {
                    this.f125464b = false;
                    SciChartCoreNativeJNI.delete_NativeCredentials(j7);
                }
                this.f125463a = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void finalize() {
        f();
    }

    public a() {
        this(SciChartCoreNativeJNI.new_NativeCredentials(), true);
    }
}
