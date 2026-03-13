package org.spongycastle.asn1.crmf;

import org.spongycastle.asn1.ASN1Integer;

/* JADX INFO: loaded from: classes6.dex */
public class SubsequentMessage extends ASN1Integer {
    public static final SubsequentMessage encrCert = new SubsequentMessage(0);
    public static final SubsequentMessage challengeResp = new SubsequentMessage(1);

    private SubsequentMessage(int i7) {
        super(i7);
    }

    public static SubsequentMessage valueOf(int i7) {
        if (i7 == 0) {
            return encrCert;
        }
        if (i7 == 1) {
            return challengeResp;
        }
        throw new IllegalArgumentException("unknown value: " + i7);
    }
}
