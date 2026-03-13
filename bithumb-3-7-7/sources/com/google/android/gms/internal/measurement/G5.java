package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class G5 extends R5 {
    G5(int i7) {
        super(i7, null);
    }

    @Override // com.google.android.gms.internal.measurement.R5
    public final void c() {
        if (!n()) {
            for (int i7 = 0; i7 < d(); i7++) {
                Map.Entry entryJ = j(i7);
                if (((B4) entryJ.getKey()).zzc()) {
                    entryJ.setValue(Collections.unmodifiableList((List) entryJ.getValue()));
                }
            }
            for (Map.Entry entry : e()) {
                if (((B4) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.c();
    }
}
