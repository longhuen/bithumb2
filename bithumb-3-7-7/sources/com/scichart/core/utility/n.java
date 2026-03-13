package com.scichart.core.utility;

import com.xshield.dc;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ArrayList f125587a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f125588b = "core";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f125589c = "data";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f125590d = "drawing";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f125591e = "charting";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f125592f = "charting3d";

    public static void a() {
        f(dc.m998(2052102135));
        f(dc.m986(1246925680));
    }

    public static void b() {
        f(dc.m985(-85739372));
    }

    public static void c() {
        f(dc.m998(2052102135));
    }

    public static void d() {
        f(dc.m998(2052069287));
    }

    public static void e() {
        f(dc.m985(-85739324));
    }

    public static void f(String str) throws UnsatisfiedLinkError {
        ArrayList arrayList = f125587a;
        if (arrayList.contains(str)) {
            return;
        }
        System.loadLibrary(str);
        arrayList.add(str);
    }
}
