package com.google.android.datatransport;

import androidx.annotation.P;

/* JADX INFO: loaded from: classes2.dex */
final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f92990a;

    c(@P Integer num) {
        this.f92990a = num;
    }

    @Override // com.google.android.datatransport.i
    @P
    public Integer a() {
        return this.f92990a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        Integer num = this.f92990a;
        Integer numA = ((i) obj).a();
        return num == null ? numA == null : num.equals(numA);
    }

    public int hashCode() {
        Integer num = this.f92990a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f92990a + "}";
    }
}
