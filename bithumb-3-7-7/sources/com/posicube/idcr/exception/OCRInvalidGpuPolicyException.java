package com.posicube.idcr.exception;

import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class OCRInvalidGpuPolicyException extends OCRException {
    public OCRInvalidGpuPolicyException() {
        super(dc.m990(1112006481));
        this.responseMessage = dc.m985(-85979588);
        this.code = dc.m996(-61796550);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return dc.m996(-61796622) + this.responseMessage + '\'' + dc.m991(-621526130) + this.code + '\'' + dc.m996(-62798102) + getMessage() + "'}";
    }

    public OCRInvalidGpuPolicyException(String str) {
        super(str);
        this.responseMessage = "INVALID_GPU_POLICY";
        this.code = "400.2";
    }
}
