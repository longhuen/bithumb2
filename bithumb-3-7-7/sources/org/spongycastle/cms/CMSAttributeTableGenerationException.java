package org.spongycastle.cms;

/* JADX INFO: loaded from: classes6.dex */
public class CMSAttributeTableGenerationException extends CMSRuntimeException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f154050e;

    public CMSAttributeTableGenerationException(String str) {
        super(str);
    }

    @Override // org.spongycastle.cms.CMSRuntimeException, java.lang.Throwable
    public Throwable getCause() {
        return this.f154050e;
    }

    @Override // org.spongycastle.cms.CMSRuntimeException
    public Exception getUnderlyingException() {
        return this.f154050e;
    }

    public CMSAttributeTableGenerationException(String str, Exception exc) {
        super(str);
        this.f154050e = exc;
    }
}
