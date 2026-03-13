package org.spongycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class TlsFatalAlert extends IOException {
    private static final long serialVersionUID = 3584313123679111168L;
    protected Throwable alertCause;
    protected short alertDescription;

    public TlsFatalAlert(short s7) {
        this(s7, null);
    }

    public short getAlertDescription() {
        return this.alertDescription;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.alertCause;
    }

    public TlsFatalAlert(short s7, Throwable th) {
        super(AlertDescription.getText(s7));
        this.alertDescription = s7;
        this.alertCause = th;
    }
}
