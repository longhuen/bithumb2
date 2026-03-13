package com.airbnb.lottie.model;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f36031d = "\r";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f36033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f36034c;

    public h(String str, float f7, float f8) {
        this.f36032a = str;
        this.f36034c = f8;
        this.f36033b = f7;
    }

    public float a() {
        return this.f36034c;
    }

    public String b() {
        return this.f36032a;
    }

    public float c() {
        return this.f36033b;
    }

    public boolean d(String str) {
        if (this.f36032a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f36032a.endsWith(f36031d)) {
            String str2 = this.f36032a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
