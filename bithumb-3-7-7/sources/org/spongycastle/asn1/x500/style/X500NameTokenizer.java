package org.spongycastle.asn1.x500.style;

/* JADX INFO: loaded from: classes6.dex */
public class X500NameTokenizer {
    private StringBuffer buf;
    private int index;
    private char separator;
    private String value;

    public X500NameTokenizer(String str) {
        this(str, ',');
    }

    public boolean hasMoreTokens() {
        return this.index != this.value.length();
    }

    public String nextToken() {
        if (this.index == this.value.length()) {
            return null;
        }
        int i7 = this.index + 1;
        this.buf.setLength(0);
        boolean z7 = false;
        boolean z8 = false;
        while (i7 != this.value.length()) {
            char cCharAt = this.value.charAt(i7);
            if (cCharAt == '\"') {
                if (!z7) {
                    z8 = !z8;
                }
                this.buf.append(cCharAt);
            } else if (z7 || z8) {
                this.buf.append(cCharAt);
            } else {
                if (cCharAt == '\\') {
                    this.buf.append(cCharAt);
                    z7 = true;
                } else {
                    if (cCharAt == this.separator) {
                        break;
                    }
                    this.buf.append(cCharAt);
                }
                i7++;
            }
            z7 = false;
            i7++;
        }
        this.index = i7;
        return this.buf.toString();
    }

    public X500NameTokenizer(String str, char c7) {
        this.buf = new StringBuffer();
        this.value = str;
        this.index = -1;
        this.separator = c7;
    }
}
