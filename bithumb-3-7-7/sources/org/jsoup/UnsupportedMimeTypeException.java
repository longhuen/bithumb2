package org.jsoup;

import com.xshield.dc;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f151572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f151573b;

    public UnsupportedMimeTypeException(String str, String str2, String str3) {
        super(str);
        this.f151572a = str2;
        this.f151573b = str3;
    }

    public String a() {
        return this.f151572a;
    }

    public String b() {
        return this.f151573b;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + dc.m996(-59831190) + this.f151572a + dc.m998(2054385119) + this.f151573b;
    }
}
