package com.google.zxing.client.result;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f103716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f103717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f103718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103719e;

    m(double d7, double d8, double d9, String str) {
        super(r.GEO);
        this.f103716b = d7;
        this.f103717c = d8;
        this.f103718d = d9;
        this.f103719e = str;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(20);
        sb.append(this.f103716b);
        sb.append(", ");
        sb.append(this.f103717c);
        if (this.f103718d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            sb.append(", ");
            sb.append(this.f103718d);
            sb.append('m');
        }
        if (this.f103719e != null) {
            sb.append(" (");
            sb.append(this.f103719e);
            sb.append(')');
        }
        return sb.toString();
    }

    public double e() {
        return this.f103718d;
    }

    public String f() {
        StringBuilder sb = new StringBuilder();
        sb.append("geo:");
        sb.append(this.f103716b);
        sb.append(',');
        sb.append(this.f103717c);
        if (this.f103718d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            sb.append(',');
            sb.append(this.f103718d);
        }
        if (this.f103719e != null) {
            sb.append('?');
            sb.append(this.f103719e);
        }
        return sb.toString();
    }

    public double g() {
        return this.f103716b;
    }

    public double h() {
        return this.f103717c;
    }

    public String i() {
        return this.f103719e;
    }
}
