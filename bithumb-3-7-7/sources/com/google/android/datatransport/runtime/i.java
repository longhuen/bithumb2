package com.google.android.datatransport.runtime;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.datatransport.e f93400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f93401b;

    public i(@NonNull com.google.android.datatransport.e eVar, @NonNull byte[] bArr) {
        if (eVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f93400a = eVar;
        this.f93401b = bArr;
    }

    public byte[] a() {
        return this.f93401b;
    }

    public com.google.android.datatransport.e b() {
        return this.f93400a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f93400a.equals(iVar.f93400a)) {
            return Arrays.equals(this.f93401b, iVar.f93401b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f93400a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f93401b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f93400a + ", bytes=[...]}";
    }
}
