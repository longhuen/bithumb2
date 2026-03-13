package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class HttpStatusException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f151570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f151571b;

    public HttpStatusException(String str, int i7, String str2) {
        super(str + ". Status=" + i7 + ", URL=[" + str2 + "]");
        this.f151570a = i7;
        this.f151571b = str2;
    }

    public int a() {
        return this.f151570a;
    }

    public String b() {
        return this.f151571b;
    }
}
