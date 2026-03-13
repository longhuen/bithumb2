package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6596g1 implements F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H0 f102989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f102990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f102991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f102992d;

    C6596g1(H0 h02, String str, Object[] objArr) {
        this.f102989a = h02;
        this.f102990b = str;
        this.f102991c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f102992d = cCharAt;
            return;
        }
        int i7 = cCharAt & 8191;
        int i8 = 13;
        int i9 = 1;
        while (true) {
            int i10 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 < 55296) {
                this.f102992d = i7 | (cCharAt2 << i8);
                return;
            } else {
                i7 |= (cCharAt2 & 8191) << i8;
                i8 += 13;
                i9 = i10;
            }
        }
    }

    @Override // com.google.protobuf.F0
    public boolean a() {
        return (this.f102992d & 2) == 2;
    }

    @Override // com.google.protobuf.F0
    public H0 b() {
        return this.f102989a;
    }

    Object[] c() {
        return this.f102991c;
    }

    String d() {
        return this.f102990b;
    }

    @Override // com.google.protobuf.F0
    public EnumC6581b1 e() {
        return (this.f102992d & 1) == 1 ? EnumC6581b1.PROTO2 : EnumC6581b1.PROTO3;
    }
}
