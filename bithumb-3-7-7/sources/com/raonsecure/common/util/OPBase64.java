package com.raonsecure.common.util;

import com.raonsecure.common.constant.OPAuthnrResultCode;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.UnsupportedEncodingException;
import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
class OPBase64 {
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final /* synthetic */ boolean f122163x = true;

    static abstract class Coder {
        public int op;
        public byte[] output;

        Coder() {
        }

        public abstract int maxOutputSize(int i7);

        public abstract boolean process(byte[] bArr, int i7, int i8, boolean z7);
    }

    static class Decoder extends Coder {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final int f122166u = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final int f122167x = -2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f122168e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f122169f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int[] f122170p;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final int[] f122165t = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int[] f122164r = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        public Decoder(int i7, byte[] bArr) {
            this.output = bArr;
            this.f122170p = (i7 & 8) == 0 ? f122165t : f122164r;
            this.f122169f = 0;
            this.f122168e = 0;
        }

        @Override // com.raonsecure.common.util.OPBase64.Coder
        public int maxOutputSize(int i7) {
            return ((i7 * 3) / 4) + 10;
        }

        @Override // com.raonsecure.common.util.OPBase64.Coder
        public boolean process(byte[] bArr, int i7, int i8, boolean z7) {
            int i9 = this.f122169f;
            if (i9 == 6) {
                return false;
            }
            int i10 = i8 + i7;
            int i11 = this.f122168e;
            byte[] bArr2 = this.output;
            int[] iArr = this.f122170p;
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
                        i15 = i16;
                        i13 += 3;
                    }
                    if (i15 >= i10) {
                        break;
                    }
                }
                int i17 = bArr[i15] & w0.f144910d;
                i15++;
                int i18 = iArr[i17];
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            if (i14 != 3) {
                                if (i14 != 4) {
                                    if (i14 == 5 && i18 != -1) {
                                        this.f122169f = 6;
                                        return false;
                                    }
                                } else if (i18 == -2) {
                                    i14++;
                                } else if (i18 != -1) {
                                    this.f122169f = 6;
                                    return false;
                                }
                            } else if (i18 >= 0) {
                                i12 = (i12 << 6) | i18;
                                bArr2[i13 + 2] = (byte) i12;
                                bArr2[i13 + 1] = (byte) (i12 >> 8);
                                bArr2[i13] = (byte) (i12 >> 16);
                                i13 += 3;
                                i14 = 0;
                            } else if (i18 == -2) {
                                bArr2[i13 + 1] = (byte) (i12 >> 2);
                                bArr2[i13] = (byte) (i12 >> 10);
                                i13 += 2;
                                i14 = 5;
                            } else if (i18 != -1) {
                                this.f122169f = 6;
                                return false;
                            }
                        } else if (i18 >= 0) {
                            i14++;
                            i12 = (i12 << 6) | i18;
                        } else if (i18 == -2) {
                            bArr2[i13] = (byte) (i12 >> 4);
                            i13++;
                            i14 = 4;
                        } else if (i18 != -1) {
                            this.f122169f = 6;
                            return false;
                        }
                    } else if (i18 >= 0) {
                        i14++;
                        i12 = (i12 << 6) | i18;
                    } else if (i18 != -1) {
                        this.f122169f = 6;
                        return false;
                    }
                } else if (i18 >= 0) {
                    i14++;
                    i12 = i18;
                } else if (i18 != -1) {
                    this.f122169f = 6;
                    return false;
                }
            }
            if (!z7) {
                this.f122169f = i14;
                this.f122168e = i12;
                this.op = i13;
                return true;
            }
            if (i14 == 1) {
                this.f122169f = 6;
                return false;
            }
            if (i14 == 2) {
                bArr2[i13] = (byte) (i12 >> 4);
                i13++;
            } else if (i14 == 3) {
                int i19 = i13 + 1;
                bArr2[i13] = (byte) (i12 >> 10);
                i13 += 2;
                bArr2[i19] = (byte) (i12 >> 2);
            } else if (i14 == 4) {
                this.f122169f = 6;
                return false;
            }
            this.f122169f = i14;
            this.op = i13;
            return true;
        }
    }

    static class Encoder extends Coder {
        public static final int LINE_GROUPS = 19;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final /* synthetic */ boolean f122172u = true;
        public final boolean do_cr;
        public final boolean do_newline;
        public final boolean do_padding;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f122174f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f122175p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f122176r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final byte[] f122177t;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f122171e = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final byte[] f122173x = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        public Encoder(int i7, byte[] bArr) {
            this.output = bArr;
            this.do_padding = (i7 & 1) == 0;
            boolean z7 = (i7 & 2) == 0;
            this.do_newline = z7;
            this.do_cr = (i7 & 4) != 0;
            this.f122174f = (i7 & 8) == 0 ? f122171e : f122173x;
            this.f122177t = new byte[2];
            this.f122175p = 0;
            this.f122176r = z7 ? 19 : -1;
        }

        @Override // com.raonsecure.common.util.OPBase64.Coder
        public int maxOutputSize(int i7) {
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
        @Override // com.raonsecure.common.util.OPBase64.Coder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean process(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 506
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.raonsecure.common.util.OPBase64.Encoder.process(byte[], int, int, boolean):boolean");
        }
    }

    private /* synthetic */ OPBase64() {
    }

    public static byte[] decode(byte[] bArr, int i7) {
        return decode(bArr, 0, bArr.length, i7);
    }

    public static byte[] encode(byte[] bArr, int i7) {
        return encode(bArr, 0, bArr.length, i7);
    }

    public static String encodeToString(byte[] bArr, int i7) {
        try {
            return new String(encode(bArr, i7), OPAuthnrResultCode.m("G\u0016?\u0004A\u0006[\f"));
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static byte[] decode(byte[] bArr, int i7, int i8, int i9) {
        Decoder decoder = new Decoder(i9, new byte[(i8 * 3) / 4]);
        if (!decoder.process(bArr, i7, i8, true)) {
            throw new IllegalArgumentException(OPAuthnrResultCode.m("'s!2's6wh$q"));
        }
        int i10 = decoder.op;
        byte[] bArr2 = decoder.output;
        if (i10 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        return bArr3;
    }

    public static byte[] encode(byte[] bArr, int i7, int i8, int i9) {
        Encoder encoder = new Encoder(i9, null);
        int i10 = (i8 / 3) * 4;
        if (!encoder.do_padding) {
            int i11 = i8 % 3;
            if (i11 == 1) {
                i10 += 2;
            } else if (i11 == 2) {
                i10 += 3;
            }
        } else if (i8 % 3 > 0) {
            i10 += 4;
        }
        if (encoder.do_newline && i8 > 0) {
            i10 += (((i8 - 1) / 57) + 1) * (encoder.do_cr ? 2 : 1);
        }
        encoder.output = new byte[i10];
        encoder.process(bArr, i7, i8, true);
        if (f122163x || encoder.op == i10) {
            return encoder.output;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i7, int i8, int i9) {
        try {
            return new String(encode(bArr, i7, i8, i9), OPAuthnrResultCode.m("G\u0016?\u0004A\u0006[\f"));
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static byte[] decode(String str, int i7) {
        return decode(str.getBytes(), i7);
    }
}
