package com.google.zxing.oned.rss.expanded;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class a {
    private a() {
    }

    static com.google.zxing.common.a a(List<b> list) {
        int size = list.size() << 1;
        int i7 = size - 1;
        if (list.get(list.size() - 1).d() == null) {
            i7 = size - 2;
        }
        com.google.zxing.common.a aVar = new com.google.zxing.common.a(i7 * 12);
        int i8 = 0;
        int iB = list.get(0).d().b();
        for (int i9 = 11; i9 >= 0; i9--) {
            if (((1 << i9) & iB) != 0) {
                aVar.q(i8);
            }
            i8++;
        }
        for (int i10 = 1; i10 < list.size(); i10++) {
            b bVar = list.get(i10);
            int iB2 = bVar.c().b();
            for (int i11 = 11; i11 >= 0; i11--) {
                if (((1 << i11) & iB2) != 0) {
                    aVar.q(i8);
                }
                i8++;
            }
            if (bVar.d() != null) {
                int iB3 = bVar.d().b();
                for (int i12 = 11; i12 >= 0; i12--) {
                    if (((1 << i12) & iB3) != 0) {
                        aVar.q(i8);
                    }
                    i8++;
                }
            }
        }
        return aVar;
    }
}
