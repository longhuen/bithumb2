package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface ASN1TaggedObjectParser extends ASN1Encodable, InMemoryRepresentable {
    ASN1Encodable getObjectParser(int i7, boolean z7) throws IOException;

    int getTagNo();
}
