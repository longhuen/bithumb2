package org.spongycastle.cms;

/* JADX INFO: loaded from: classes6.dex */
public class CMSException extends Exception {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f154051e;

    public CMSException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f154051e;
    }

    public Exception getUnderlyingException() {
        return this.f154051e;
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.f154051e = exc;
    }
}
