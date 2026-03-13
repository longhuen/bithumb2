package com.scichart.charting.utility;

import com.scichart.charting.visuals.InterfaceC6762d;
import com.scichart.charting.visuals.axes.C;
import com.scichart.charting.visuals.renderableSeries.Q;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static void a(List<? extends com.scichart.charting.visuals.f> list, o oVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).e(oVar);
        }
    }

    public static void b(List<? extends com.scichart.charting.visuals.h> list, com.scichart.core.observable.a<? extends Q> aVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).f(aVar);
        }
    }

    public static void c(List<? extends com.scichart.charting.visuals.h> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).h();
        }
    }

    public static void d(List<? extends com.scichart.charting.visuals.h> list, com.scichart.core.observable.a<? extends Q> aVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).q(aVar);
        }
    }

    public static void e(List<? extends InterfaceC6762d> list, com.scichart.core.observable.a<C> aVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).z(aVar);
        }
    }

    public static void f(List<? extends InterfaceC6762d> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).D();
        }
    }

    public static void g(List<? extends InterfaceC6762d> list, com.scichart.core.observable.a<C> aVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).c(aVar);
        }
    }

    public static void h(List<? extends InterfaceC6762d> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.get(i7).u();
        }
    }
}
