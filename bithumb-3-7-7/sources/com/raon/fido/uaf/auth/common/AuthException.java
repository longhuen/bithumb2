package com.raon.fido.uaf.auth.common;

import com.raon.fido.uaf.metadata.MetadataTOCJwt;
import com.raon.fido.uaf.protocol.Operation;

/* JADX INFO: loaded from: classes4.dex */
public class AuthException extends Exception {
    private static final long serialVersionUID = 1;
    private int code;
    private String message;

    public AuthException() {
        this.code = 0;
        this.message = "정의되지 않은 에러";
    }

    public int c() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, MetadataTOCJwt.c("pWEJtZRGAVXM_\u0002jA^FT\u001f"));
        sbInsert.append(this.code);
        sbInsert.append(Operation.c("I\f\bI\u0016_\u0004K\u0000\u0011"));
        sbInsert.append(this.message);
        sbInsert.append(MetadataTOCJwt.c("\u007f"));
        return sbInsert.toString();
    }

    public void c(int i7) {
        this.code = i7;
    }

    public void c(String str) {
        this.message = str;
    }

    public AuthException(int i7) {
        this.code = i7;
    }

    public AuthException(String str) {
        this.code = 0;
        this.message = str;
    }
}
