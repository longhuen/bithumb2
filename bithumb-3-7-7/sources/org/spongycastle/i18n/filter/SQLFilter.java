package org.spongycastle.i18n.filter;

/* JADX INFO: loaded from: classes6.dex */
public class SQLFilter implements Filter {
    @Override // org.spongycastle.i18n.filter.Filter
    public String doFilter(String str) {
        int i7;
        StringBuffer stringBuffer = new StringBuffer(str);
        int i8 = 0;
        while (i8 < stringBuffer.length()) {
            char cCharAt = stringBuffer.charAt(i8);
            if (cCharAt == '\n') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\n");
            } else if (cCharAt == '\r') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\r");
            } else if (cCharAt == '\"') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\\"");
            } else if (cCharAt == '\'') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\'");
            } else if (cCharAt == '-') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\-");
            } else if (cCharAt == '/') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\/");
            } else if (cCharAt == ';') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\;");
            } else if (cCharAt == '=') {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\=");
            } else if (cCharAt != '\\') {
                i8++;
            } else {
                i7 = i8 + 1;
                stringBuffer.replace(i8, i7, "\\\\");
            }
            i8 = i7;
            i8++;
        }
        return stringBuffer.toString();
    }

    @Override // org.spongycastle.i18n.filter.Filter
    public String doFilterUrl(String str) {
        return doFilter(str);
    }
}
