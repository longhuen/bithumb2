package org.spongycastle.i18n.filter;

/* JADX INFO: loaded from: classes6.dex */
public class HTMLFilter implements Filter {
    @Override // org.spongycastle.i18n.filter.Filter
    public String doFilter(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int i7 = 0;
        while (i7 < stringBuffer.length()) {
            char cCharAt = stringBuffer.charAt(i7);
            if (cCharAt == '\"') {
                stringBuffer.replace(i7, i7 + 1, "&#34");
            } else if (cCharAt == '#') {
                stringBuffer.replace(i7, i7 + 1, "&#35");
            } else if (cCharAt == '+') {
                stringBuffer.replace(i7, i7 + 1, "&#43");
            } else if (cCharAt == '-') {
                stringBuffer.replace(i7, i7 + 1, "&#45");
            } else if (cCharAt == '>') {
                stringBuffer.replace(i7, i7 + 1, "&#62");
            } else if (cCharAt == ';') {
                stringBuffer.replace(i7, i7 + 1, "&#59");
            } else if (cCharAt != '<') {
                switch (cCharAt) {
                    case '%':
                        stringBuffer.replace(i7, i7 + 1, "&#37");
                        break;
                    case '&':
                        stringBuffer.replace(i7, i7 + 1, "&#38");
                        break;
                    case '\'':
                        stringBuffer.replace(i7, i7 + 1, "&#39");
                        break;
                    case '(':
                        stringBuffer.replace(i7, i7 + 1, "&#40");
                        break;
                    case ')':
                        stringBuffer.replace(i7, i7 + 1, "&#41");
                        break;
                    default:
                        i7 -= 3;
                        break;
                }
            } else {
                stringBuffer.replace(i7, i7 + 1, "&#60");
            }
            i7 += 4;
        }
        return stringBuffer.toString();
    }

    @Override // org.spongycastle.i18n.filter.Filter
    public String doFilterUrl(String str) {
        return doFilter(str);
    }
}
