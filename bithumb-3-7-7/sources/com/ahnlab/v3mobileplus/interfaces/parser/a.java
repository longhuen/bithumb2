package com.ahnlab.v3mobileplus.interfaces.parser;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.UnsupportedEncodingException;
import kotlin.w0;
import org.apache.commons.lang3.e;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f33502a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33503b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33504c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33505d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33506e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33507f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ boolean f33508g = false;

    /* JADX INFO: renamed from: com.ahnlab.v3mobileplus.interfaces.parser.a$a, reason: collision with other inner class name */
    static abstract class AbstractC0276a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f33509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33510b;

        AbstractC0276a() {
        }

        public abstract int a(int i7);

        public abstract boolean b(byte[] bArr, int i7, int i8, boolean z7);
    }

    static class b extends AbstractC0276a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int[] f33511f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int[] f33512g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f33513h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f33514i = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f33515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f33516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f33517e;

        public b(int i7, byte[] bArr) {
            this.f33509a = bArr;
            this.f33517e = (i7 & 8) == 0 ? f33511f : f33512g;
            this.f33515c = 0;
            this.f33516d = 0;
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.parser.a.AbstractC0276a
        public int a(int i7) {
            return ((i7 * 3) / 4) + 10;
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.parser.a.AbstractC0276a
        public boolean b(byte[] bArr, int i7, int i8, boolean z7) {
            int i9 = this.f33515c;
            if (i9 == 6) {
                return false;
            }
            int i10 = i8 + i7;
            int i11 = this.f33516d;
            byte[] bArr2 = this.f33509a;
            int[] iArr = this.f33517e;
            int i12 = i11;
            int i13 = 0;
            int i14 = i9;
            int i15 = i7;
            while (i15 < i10) {
                if (i14 == 0) {
                    while (true) {
                        int i16 = i15 + 4;
                        if (i16 > i10 || (i12 = (iArr[bArr[i15] & w0.f144910d] << 18) | (iArr[bArr[i15 + 1] & w0.f144910d] << 12) | (iArr[bArr[i15 + 2] & w0.f144910d] << 6) | iArr[bArr[i15 + 3] & w0.f144910d]) < 0) {
                            break;
                        }
                        bArr2[i13 + 2] = (byte) i12;
                        bArr2[i13 + 1] = (byte) (i12 >> 8);
                        bArr2[i13] = (byte) (i12 >> 16);
                        i13 += 3;
                        i15 = i16;
                    }
                    if (i15 >= i10) {
                        break;
                    }
                }
                int i17 = i15 + 1;
                int i18 = iArr[bArr[i15] & w0.f144910d];
                if (i14 != 0) {
                    if (i14 == 1) {
                        if (i18 < 0) {
                            if (i18 != -1) {
                                this.f33515c = 6;
                                return false;
                            }
                        }
                        i18 |= i12 << 6;
                    } else if (i14 == 2) {
                        if (i18 < 0) {
                            if (i18 == -2) {
                                bArr2[i13] = (byte) (i12 >> 4);
                                i13++;
                                i14 = 4;
                            } else if (i18 != -1) {
                                this.f33515c = 6;
                                return false;
                            }
                        }
                        i18 |= i12 << 6;
                    } else if (i14 != 3) {
                        if (i14 != 4) {
                            if (i14 == 5 && i18 != -1) {
                                this.f33515c = 6;
                                return false;
                            }
                        } else if (i18 == -2) {
                            i14++;
                        } else if (i18 != -1) {
                            this.f33515c = 6;
                            return false;
                        }
                    } else if (i18 >= 0) {
                        int i19 = i18 | (i12 << 6);
                        bArr2[i13 + 2] = (byte) i19;
                        bArr2[i13 + 1] = (byte) (i19 >> 8);
                        bArr2[i13] = (byte) (i19 >> 16);
                        i13 += 3;
                        i12 = i19;
                        i14 = 0;
                    } else if (i18 == -2) {
                        bArr2[i13 + 1] = (byte) (i12 >> 2);
                        bArr2[i13] = (byte) (i12 >> 10);
                        i13 += 2;
                        i14 = 5;
                    } else if (i18 != -1) {
                        this.f33515c = 6;
                        return false;
                    }
                    i14++;
                    i12 = i18;
                } else if (i18 >= 0) {
                    i14++;
                    i12 = i18;
                } else if (i18 != -1) {
                    this.f33515c = 6;
                    return false;
                }
                i15 = i17;
            }
            if (!z7) {
                this.f33515c = i14;
                this.f33516d = i12;
                this.f33510b = i13;
                return true;
            }
            if (i14 == 1) {
                this.f33515c = 6;
                return false;
            }
            if (i14 == 2) {
                bArr2[i13] = (byte) (i12 >> 4);
                i13++;
            } else if (i14 == 3) {
                int i20 = i13 + 1;
                bArr2[i13] = (byte) (i12 >> 10);
                i13 += 2;
                bArr2[i20] = (byte) (i12 >> 2);
            } else if (i14 == 4) {
                this.f33515c = 6;
                return false;
            }
            this.f33515c = i14;
            this.f33510b = i13;
            return true;
        }
    }

    static class c extends AbstractC0276a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f33518j = 19;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final byte[] f33519k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final byte[] f33520l = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final /* synthetic */ boolean f33521m = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f33522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f33523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f33524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f33525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f33526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f33527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f33528i;

        public c(int i7, byte[] bArr) {
            this.f33509a = bArr;
            this.f33525f = (i7 & 1) == 0;
            boolean z7 = (i7 & 2) == 0;
            this.f33526g = z7;
            this.f33527h = (i7 & 4) != 0;
            this.f33528i = (i7 & 8) == 0 ? f33519k : f33520l;
            this.f33522c = new byte[2];
            this.f33523d = 0;
            this.f33524e = z7 ? 19 : -1;
        }

        @Override // com.ahnlab.v3mobileplus.interfaces.parser.a.AbstractC0276a
        public int a(int i7) {
            return ((i7 * 8) / 5) + 10;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x00e6 A[SYNTHETIC] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ahnlab.v3mobileplus.interfaces.parser.a.AbstractC0276a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean b(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 479
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ahnlab.v3mobileplus.interfaces.parser.a.c.b(byte[], int, int, boolean):boolean");
        }
    }

    private a() {
    }

    public static byte[] a(String str, int i7) {
        return b(str.getBytes(), i7);
    }

    public static byte[] b(byte[] bArr, int i7) {
        return c(bArr, 0, bArr.length, i7);
    }

    public static byte[] c(byte[] bArr, int i7, int i8, int i9) {
        b bVar = new b(i9, new byte[(i8 * 3) / 4]);
        if (!bVar.b(bArr, i7, i8, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i10 = bVar.f33510b;
        byte[] bArr2 = bVar.f33509a;
        if (i10 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        return bArr3;
    }

    public static byte[] d(byte[] bArr, int i7) {
        return e(bArr, 0, bArr.length, i7);
    }

    public static byte[] e(byte[] bArr, int i7, int i8, int i9) {
        c cVar = new c(i9, null);
        int i10 = (i8 / 3) * 4;
        if (!cVar.f33525f) {
            int i11 = i8 % 3;
            if (i11 == 1) {
                i10 += 2;
            } else if (i11 == 2) {
                i10 += 3;
            }
        } else if (i8 % 3 > 0) {
            i10 += 4;
        }
        if (cVar.f33526g && i8 > 0) {
            i10 += (((i8 - 1) / 57) + 1) * (cVar.f33527h ? 2 : 1);
        }
        cVar.f33509a = new byte[i10];
        cVar.b(bArr, i7, i8, true);
        return cVar.f33509a;
    }

    public static String f(byte[] bArr, int i7) {
        try {
            return new String(d(bArr, i7), e.f151013b);
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static String g(byte[] bArr, int i7, int i8, int i9) {
        try {
            return new String(e(bArr, i7, i8, i9), e.f151013b);
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }
}
