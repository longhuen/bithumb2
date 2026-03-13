package com.kakao.ad.g;

import com.btckorea.bithumb.native_.utils.C5349k;
import com.scichart.core.utility.r;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ArrayList<e> f106568a;

    public static void a(String str) {
        f106568a.add(new e(str));
        if (f106568a.size() > 50) {
            f106568a.remove(0);
        }
        Date date = new Date();
        for (int size = f106568a.size() - 1; size >= 0; size--) {
            e eVar = f106568a.get(size);
            if (eVar != null && date.getTime() - eVar.b().getTime() > C5349k.f87573j2) {
                f106568a.remove(size);
            }
        }
    }

    public static void b() {
        ArrayList<e> arrayList = f106568a;
        if (arrayList == null) {
            f106568a = new ArrayList<>();
        } else {
            arrayList.clear();
        }
    }

    public static String a() {
        Date date = new Date();
        String str = "";
        for (int i7 = 0; i7 < f106568a.size(); i7++) {
            e eVar = f106568a.get(i7);
            if (eVar != null && date.getTime() - eVar.b().getTime() <= C5349k.f87573j2) {
                str = (str + eVar.a()) + r.f125598a;
            }
        }
        return str;
    }
}
