package org.spongycastle.cms;

/* JADX INFO: loaded from: classes6.dex */
public class CMSRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f154052e;

    public CMSRuntimeException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f154052e;
    }

    public Exception getUnderlyingException() {
        return this.f154052e;
    }

    public CMSRuntimeException(String str, Exception exc) {
        super(str);
        this.f154052e = exc;
    }
}
