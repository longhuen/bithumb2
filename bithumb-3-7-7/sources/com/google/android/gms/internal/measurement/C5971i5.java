package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5971i5 implements InterfaceC6043q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC6043q5[] f96096a;

    C5971i5(InterfaceC6043q5... interfaceC6043q5Arr) {
        this.f96096a = interfaceC6043q5Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6043q5
    public final InterfaceC6034p5 a(Class cls) {
        InterfaceC6043q5[] interfaceC6043q5Arr = this.f96096a;
        for (int i7 = 0; i7 < 2; i7++) {
            InterfaceC6043q5 interfaceC6043q5 = interfaceC6043q5Arr[i7];
            if (interfaceC6043q5.b(cls)) {
                return interfaceC6043q5.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6043q5
    public final boolean b(Class cls) {
        InterfaceC6043q5[] interfaceC6043q5Arr = this.f96096a;
        for (int i7 = 0; i7 < 2; i7++) {
            if (interfaceC6043q5Arr[i7].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
