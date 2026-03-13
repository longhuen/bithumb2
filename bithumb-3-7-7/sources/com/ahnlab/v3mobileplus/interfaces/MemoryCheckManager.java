package com.ahnlab.v3mobileplus.interfaces;

/* JADX INFO: loaded from: classes.dex */
public class MemoryCheckManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile MemoryCheckManager f33291a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33292b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33293c = 1;

    static {
        try {
            System.loadLibrary("authmanager");
        } catch (Throwable unused) {
        }
    }

    public static MemoryCheckManager b() {
        if (f33291a == null) {
            synchronized (MemoryCheckManager.class) {
                try {
                    if (f33291a == null) {
                        f33291a = new MemoryCheckManager();
                    }
                } finally {
                }
            }
        }
        return f33291a;
    }

    public static native int nativeCheckBaseMemoryMap();

    public int a() {
        try {
            return nativeCheckBaseMemoryMap();
        } catch (Exception unused) {
            return 0;
        }
    }
}
