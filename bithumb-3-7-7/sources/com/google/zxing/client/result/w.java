package com.google.zxing.client.result;

import kotlin.text.S;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f103743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f103744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f103745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103746e;

    public w(String str, String str2, String str3, String str4) {
        super(r.SMS);
        this.f103743b = new String[]{str};
        this.f103744c = new String[]{str2};
        this.f103745d = str3;
        this.f103746e = str4;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(100);
        q.d(this.f103743b, sb);
        q.c(this.f103745d, sb);
        q.c(this.f103746e, sb);
        return sb.toString();
    }

    public String e() {
        return this.f103746e;
    }

    public String[] f() {
        return this.f103743b;
    }

    public String g() {
        StringBuilder sb = new StringBuilder();
        sb.append("sms:");
        boolean z7 = true;
        for (int i7 = 0; i7 < this.f103743b.length; i7++) {
            if (z7) {
                z7 = false;
            } else {
                sb.append(',');
            }
            sb.append(this.f103743b[i7]);
            String[] strArr = this.f103744c;
            if (strArr != null && strArr[i7] != null) {
                sb.append(";via=");
                sb.append(this.f103744c[i7]);
            }
        }
        boolean z8 = this.f103746e != null;
        boolean z9 = this.f103745d != null;
        if (z8 || z9) {
            sb.append('?');
            if (z8) {
                sb.append("body=");
                sb.append(this.f103746e);
            }
            if (z9) {
                if (z8) {
                    sb.append(S.f144675d);
                }
                sb.append("subject=");
                sb.append(this.f103745d);
            }
        }
        return sb.toString();
    }

    public String h() {
        return this.f103745d;
    }

    public String[] i() {
        return this.f103744c;
    }

    public w(String[] strArr, String[] strArr2, String str, String str2) {
        super(r.SMS);
        this.f103743b = strArr;
        this.f103744c = strArr2;
        this.f103745d = str;
        this.f103746e = str2;
    }
}
