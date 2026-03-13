package org.spongycastle.asn1;

import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class ASN1EncodableVector {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Vector f153976v = new Vector();

    public void add(ASN1Encodable aSN1Encodable) {
        this.f153976v.addElement(aSN1Encodable);
    }

    public void addAll(ASN1EncodableVector aSN1EncodableVector) {
        Enumeration enumerationElements = aSN1EncodableVector.f153976v.elements();
        while (enumerationElements.hasMoreElements()) {
            this.f153976v.addElement(enumerationElements.nextElement());
        }
    }

    public ASN1Encodable get(int i7) {
        return (ASN1Encodable) this.f153976v.elementAt(i7);
    }

    public int size() {
        return this.f153976v.size();
    }
}
