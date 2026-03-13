package com.scichart.core.cpp;

/* JADX INFO: loaded from: classes5.dex */
public class LicensingMethodResultOutStringRetBool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient long f125461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient boolean f125462b;

    protected LicensingMethodResultOutStringRetBool(long j7, boolean z7) {
        this.f125462b = z7;
        this.f125461a = j7;
    }

    protected static long b(LicensingMethodResultOutStringRetBool licensingMethodResultOutStringRetBool) {
        if (licensingMethodResultOutStringRetBool == null) {
            return 0L;
        }
        return licensingMethodResultOutStringRetBool.f125461a;
    }

    public synchronized void a() {
        try {
            long j7 = this.f125461a;
            if (j7 != 0) {
                if (this.f125462b) {
                    this.f125462b = false;
                    SciChartCoreNativeJNI.delete_LicensingMethodResultOutStringRetBool(j7);
                }
                this.f125461a = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String c() {
        return SciChartCoreNativeJNI.LicensingMethodResultOutStringRetBool_OutString_get(this.f125461a, this);
    }

    public boolean d() {
        return SciChartCoreNativeJNI.LicensingMethodResultOutStringRetBool_ReturnValue_get(this.f125461a, this);
    }

    public void e(String str) {
        SciChartCoreNativeJNI.LicensingMethodResultOutStringRetBool_OutString_set(this.f125461a, this, str);
    }

    public void f(boolean z7) {
        SciChartCoreNativeJNI.LicensingMethodResultOutStringRetBool_ReturnValue_set(this.f125461a, this, z7);
    }

    protected void finalize() {
        a();
    }

    public LicensingMethodResultOutStringRetBool() {
        this(SciChartCoreNativeJNI.new_LicensingMethodResultOutStringRetBool(), true);
    }
}
