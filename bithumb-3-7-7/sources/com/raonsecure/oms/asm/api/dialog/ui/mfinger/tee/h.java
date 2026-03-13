package com.raonsecure.oms.asm.api.dialog.ui.mfinger.tee;

import android.hardware.fingerprint.FingerprintManager;
import java.security.Signature;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h {
    public static /* synthetic */ FingerprintManager.CryptoObject a(Signature signature) {
        return new FingerprintManager.CryptoObject(signature);
    }
}
