package com.posicube.idcr.exception;

import com.google.firebase.crashlytics.internal.common.IdManager;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class OCRException extends Exception {
    public String code;
    public String responseMessage;

    public OCRException() {
        this.responseMessage = dc.m986(1246831192);
        this.code = dc.m997(-720534283);
    }

    public OCRException(String str) {
        super(str);
        this.responseMessage = "UNKNOWN";
        this.code = IdManager.DEFAULT_VERSION_NAME;
    }
}
