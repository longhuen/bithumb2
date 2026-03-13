package org.spongycastle.asn1.eac;

import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes6.dex */
public class Flags {
    int value;

    private class StringJoiner {
        boolean First = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        StringBuffer f153993b = new StringBuffer();
        String mSeparator;

        public StringJoiner(String str) {
            this.mSeparator = str;
        }

        public void add(String str) {
            if (this.First) {
                this.First = false;
            } else {
                this.f153993b.append(this.mSeparator);
            }
            this.f153993b.append(str);
        }

        public String toString() {
            return this.f153993b.toString();
        }
    }

    public Flags() {
        this.value = 0;
    }

    String decode(Hashtable hashtable) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            if (isSet(num.intValue())) {
                stringJoiner.add((String) hashtable.get(num));
            }
        }
        return stringJoiner.toString();
    }

    public int getFlags() {
        return this.value;
    }

    public boolean isSet(int i7) {
        return (i7 & this.value) != 0;
    }

    public void set(int i7) {
        this.value = i7 | this.value;
    }

    public Flags(int i7) {
        this.value = i7;
    }
}
