package org.spongycastle.x509;

import java.security.cert.CertPath;
import org.spongycastle.i18n.ErrorBundle;
import org.spongycastle.i18n.LocalizedException;

/* JADX INFO: loaded from: classes6.dex */
public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath;
    private int index;

    public CertPathReviewerException(ErrorBundle errorBundle, Throwable th) {
        super(errorBundle, th);
        this.index = -1;
        this.certPath = null;
    }

    public CertPath getCertPath() {
        return this.certPath;
    }

    public int getIndex() {
        return this.index;
    }

    public CertPathReviewerException(ErrorBundle errorBundle) {
        super(errorBundle);
        this.index = -1;
        this.certPath = null;
    }

    public CertPathReviewerException(ErrorBundle errorBundle, Throwable th, CertPath certPath, int i7) {
        super(errorBundle, th);
        this.index = -1;
        this.certPath = null;
        if (certPath != null && i7 != -1) {
            if (i7 >= -1 && i7 < certPath.getCertificates().size()) {
                this.certPath = certPath;
                this.index = i7;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    public CertPathReviewerException(ErrorBundle errorBundle, CertPath certPath, int i7) {
        super(errorBundle);
        this.index = -1;
        this.certPath = null;
        if (certPath != null && i7 != -1) {
            if (i7 >= -1 && i7 < certPath.getCertificates().size()) {
                this.certPath = certPath;
                this.index = i7;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }
}
