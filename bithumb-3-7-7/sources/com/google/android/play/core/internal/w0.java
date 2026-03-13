package com.google.android.play.core.internal;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
final class w0 extends x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f101143b;

    public w0(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f101143b = bArr;
    }

    @Override // com.google.android.play.core.internal.x0, java.security.cert.Certificate
    public final byte[] getEncoded() throws CertificateEncodingException {
        return this.f101143b;
    }
}
