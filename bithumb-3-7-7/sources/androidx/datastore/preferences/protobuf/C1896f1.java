package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1896f1 implements E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G0 f20870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f20872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20873d;

    C1896f1(G0 g02, String str, Object[] objArr) {
        this.f20870a = g02;
        this.f20871b = str;
        this.f20872c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f20873d = cCharAt;
            return;
        }
        int i7 = cCharAt & 8191;
        int i8 = 13;
        int i9 = 1;
        while (true) {
            int i10 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 < 55296) {
                this.f20873d = i7 | (cCharAt2 << i8);
                return;
            } else {
                i7 |= (cCharAt2 & 8191) << i8;
                i8 += 13;
                i9 = i10;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.E0
    public boolean a() {
        return (this.f20873d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.E0
    public G0 b() {
        return this.f20870a;
    }

    Object[] c() {
        return this.f20872c;
    }

    String d() {
        return this.f20871b;
    }

    @Override // androidx.datastore.preferences.protobuf.E0
    public EnumC1881a1 e() {
        return (this.f20873d & 1) == 1 ? EnumC1881a1.PROTO2 : EnumC1881a1.PROTO3;
    }
}
