package com.raonsecure.oms.asm.api.dialog.ui.mfinger.biometric;

import android.hardware.biometrics.BiometricPrompt;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i {
    public static /* synthetic */ BiometricPrompt.CryptoObject a(Mac mac) {
        return new BiometricPrompt.CryptoObject(mac);
    }
}
