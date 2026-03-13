package org.spongycastle.asn1;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DERInteger extends ASN1Integer {
    public DERInteger(byte[] bArr) {
        super(bArr, true);
    }

    public DERInteger(BigInteger bigInteger) {
        super(bigInteger);
    }

    public DERInteger(long j7) {
        super(j7);
    }
}
