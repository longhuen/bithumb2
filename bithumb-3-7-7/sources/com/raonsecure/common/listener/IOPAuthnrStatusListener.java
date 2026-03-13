package com.raonsecure.common.listener;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public interface IOPAuthnrStatusListener {
    void onAuthnrFinish(View view, int i7, Bundle bundle);

    void onAuthnrStart(View view, int i7, IOPAuthnrCancelCallback iOPAuthnrCancelCallback, Bundle bundle);
}
