package com.google.android.gms.cloudmessaging;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class z extends A {
    z(int i7, int i8, Bundle bundle) {
        super(i7, i8, bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.A
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new zzt(4, "Invalid response to one way request", null));
        }
    }

    @Override // com.google.android.gms.cloudmessaging.A
    final boolean b() {
        return true;
    }
}
