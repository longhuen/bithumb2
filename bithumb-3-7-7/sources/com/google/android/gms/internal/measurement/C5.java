package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class C5 implements InterfaceC6034p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC6060s5 f95578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f95579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f95580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f95581d;

    C5(InterfaceC6060s5 interfaceC6060s5, String str, Object[] objArr) {
        this.f95578a = interfaceC6060s5;
        this.f95579b = str;
        this.f95580c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f95581d = cCharAt;
            return;
        }
        int i7 = cCharAt & 8191;
        int i8 = 1;
        int i9 = 13;
        while (true) {
            int i10 = i8 + 1;
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 < 55296) {
                this.f95581d = i7 | (cCharAt2 << i9);
                return;
            } else {
                i7 |= (cCharAt2 & 8191) << i9;
                i9 += 13;
                i8 = i10;
            }
        }
    }

    final String a() {
        return this.f95579b;
    }

    final Object[] b() {
        return this.f95580c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6034p5
    public final InterfaceC6060s5 zza() {
        return this.f95578a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6034p5
    public final boolean zzb() {
        return (this.f95581d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6034p5
    public final int zzc() {
        return (this.f95581d & 1) == 1 ? 1 : 2;
    }
}
