package com.kakao.ad.g;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Date f106566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f106567b;

    public e(String str) {
        this.f106566a = null;
        this.f106567b = "";
        this.f106566a = new Date();
        this.f106567b = String.format("[%s] %s", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(this.f106566a), str);
    }

    public String a() {
        return this.f106567b;
    }

    public Date b() {
        return this.f106566a;
    }
}
