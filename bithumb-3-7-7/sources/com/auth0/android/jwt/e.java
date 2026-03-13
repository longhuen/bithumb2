package com.auth0.android.jwt;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f36673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f36674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Date f36675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Date f36676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Date f36677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f36678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final List<String> f36679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<String, c> f36680h;

    e(String str, String str2, Date date, Date date2, Date date3, String str3, List<String> list, Map<String, c> map) {
        this.f36673a = str;
        this.f36674b = str2;
        this.f36675c = date;
        this.f36676d = date2;
        this.f36677e = date3;
        this.f36678f = str3;
        this.f36679g = list;
        this.f36680h = Collections.unmodifiableMap(map);
    }

    c a(String str) {
        c cVar = this.f36680h.get(str);
        return cVar != null ? cVar : new a();
    }
}
