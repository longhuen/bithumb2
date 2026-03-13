package com.raonsecure.oms.validator;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public interface IOnePassPinValidateResultCallback {
    void onError(String str, Bundle bundle);

    void onSuccess(Bundle bundle);
}
