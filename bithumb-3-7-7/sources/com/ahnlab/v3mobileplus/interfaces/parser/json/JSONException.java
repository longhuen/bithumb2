package com.ahnlab.v3mobileplus.interfaces.parser.json;

/* JADX INFO: loaded from: classes.dex */
public class JSONException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f33537a = 0;

    public JSONException(String str) {
        super(str);
    }

    public JSONException(String str, Throwable th) {
        super(str, th);
    }

    public JSONException(Throwable th) {
        super(th.getMessage(), th);
    }
}
