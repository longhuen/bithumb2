package com.raon.fido.n;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;

/* JADX INFO: loaded from: classes4.dex */
class oms_kk extends oms_qk {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ boolean f121690f = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f121693x = 19;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f121694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f121695c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f121696e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f121697i;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f121698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f121699s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f121700v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f121692w = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f121691o = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    public oms_kk(int i7, byte[] bArr) {
        this.f121717x = bArr;
        this.f121698r = (i7 & 1) == 0;
        boolean z7 = (i7 & 2) == 0;
        this.f121699s = z7;
        this.f121697i = (i7 & 4) != 0;
        this.f121696e = (i7 & 8) == 0 ? f121692w : f121691o;
        this.f121695c = new byte[2];
        this.f121700v = 0;
        this.f121694b = z7 ? 19 : -1;
    }

    @Override // com.raon.fido.n.oms_qk
    public int L(int i7) {
        return ((i7 * 8) / 5) + 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6 A[ADDED_TO_REGION] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.raon.fido.n.oms_qk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean L(byte[] r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.raon.fido.n.oms_kk.L(byte[], int, int, boolean):boolean");
    }
}
