package com.google.android.datatransport;

import androidx.annotation.P;
import com.google.android.datatransport.g;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f92985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f92986c;

    /* JADX INFO: renamed from: com.google.android.datatransport.b$b, reason: collision with other inner class name */
    static final class C0840b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f92987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f92988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f92989c;

        C0840b() {
        }

        @Override // com.google.android.datatransport.g.a
        public g a() {
            return new b(this.f92987a, this.f92988b, this.f92989c);
        }

        @Override // com.google.android.datatransport.g.a
        public g.a b(byte[] bArr) {
            this.f92988b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.g.a
        public g.a c(byte[] bArr) {
            this.f92989c = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.g.a
        public g.a d(String str) {
            this.f92987a = str;
            return this;
        }
    }

    @Override // com.google.android.datatransport.g
    @P
    public byte[] b() {
        return this.f92985b;
    }

    @Override // com.google.android.datatransport.g
    @P
    public byte[] c() {
        return this.f92986c;
    }

    @Override // com.google.android.datatransport.g
    @P
    public String d() {
        return this.f92984a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        String str = this.f92984a;
        if (str != null ? str.equals(gVar.d()) : gVar.d() == null) {
            boolean z7 = gVar instanceof b;
            if (Arrays.equals(this.f92985b, z7 ? ((b) gVar).f92985b : gVar.b())) {
                if (Arrays.equals(this.f92986c, z7 ? ((b) gVar).f92986c : gVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f92984a;
        return (((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f92985b)) * 1000003) ^ Arrays.hashCode(this.f92986c);
    }

    public String toString() {
        return "EventContext{pseudonymousId=" + this.f92984a + ", experimentIdsClear=" + Arrays.toString(this.f92985b) + ", experimentIdsEncrypted=" + Arrays.toString(this.f92986c) + "}";
    }

    private b(@P String str, @P byte[] bArr, @P byte[] bArr2) {
        this.f92984a = str;
        this.f92985b = bArr;
        this.f92986c = bArr2;
    }
}
