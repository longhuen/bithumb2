package com.google.android.datatransport.cct.internal;

import androidx.annotation.P;
import com.google.android.datatransport.cct.internal.q;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f93125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f93126b;

    static final class b extends q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f93127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f93128b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q a() {
            return new g(this.f93127a, this.f93128b);
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a b(@P byte[] bArr) {
            this.f93127a = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a c(@P byte[] bArr) {
            this.f93128b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.q
    @P
    public byte[] b() {
        return this.f93125a;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    @P
    public byte[] c() {
        return this.f93126b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        boolean z7 = qVar instanceof g;
        if (Arrays.equals(this.f93125a, z7 ? ((g) qVar).f93125a : qVar.b())) {
            if (Arrays.equals(this.f93126b, z7 ? ((g) qVar).f93126b : qVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f93125a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f93126b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f93125a) + ", encryptedBlob=" + Arrays.toString(this.f93126b) + "}";
    }

    private g(@P byte[] bArr, @P byte[] bArr2) {
        this.f93125a = bArr;
        this.f93126b = bArr2;
    }
}
