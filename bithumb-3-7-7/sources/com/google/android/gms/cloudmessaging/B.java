package com.google.android.gms.cloudmessaging;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class B extends A {
    B(int i7, int i8, Bundle bundle) {
        super(i7, i8, bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.A
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // com.google.android.gms.cloudmessaging.A
    final boolean b() {
        return false;
    }
}
