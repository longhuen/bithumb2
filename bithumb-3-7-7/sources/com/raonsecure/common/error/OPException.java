package com.raonsecure.common.error;

import com.raonsecure.common.context.struct.CertInfo;
import com.raonsecure.common.logger.RSLogger;

/* JADX INFO: loaded from: classes4.dex */
public class OPException extends Exception {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f122092x = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f122093f;

    public OPException() {
        this.f122093f = 0;
    }

    public int getCode() {
        return this.f122093f;
    }

    public void setCode(int i7) {
        this.f122093f = i7;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, CertInfo.m(";!1\t\u0017\u0014\u0004\u0005\u001d\u001e\u001aQ/{\u0017\u001e\u0010\u0014I"));
        sbInsert.append(this.f122093f);
        sbInsert.append(RSLogger.m("x|R=\u0017#\u00011\u00155O"));
        sbInsert.append(super.toString());
        sbInsert.append(CertInfo.m("{)"));
        return sbInsert.toString();
    }

    public OPException(String str) {
        super(str);
        this.f122093f = 0;
    }

    public OPException(int i7, String str) {
        super(str);
        this.f122093f = i7;
    }

    public OPException(String str, int i7) {
        super(str);
        this.f122093f = i7;
    }
}
