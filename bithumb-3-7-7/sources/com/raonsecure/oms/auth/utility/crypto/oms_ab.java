package com.raonsecure.oms.auth.utility.crypto;

import com.raonsecure.oms.asm.n.oms_el;
import com.raonsecure.oms.asm.utility.oms_pc;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;

/* JADX INFO: loaded from: classes5.dex */
public class oms_ab {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte f122596b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte f122597c = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte f122598e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte f122599f = 19;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte f122600i = 24;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte f122601o = 49;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte f122602r = 22;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte f122603s = 6;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte f122604t = 48;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte f122605u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte f122606v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte f122607w = -96;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte f122608x = 5;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte f122609y = 23;

    public oms_ga C(byte[] bArr, int i7) throws oms_ya {
        int i8 = i7 + 1;
        if (bArr[i7] != 22) {
            throw new oms_ya(oms_pc.L("<6\u000fw\u0001$H9\u0007#H\u001e)b;\u0003:\u001e&\u0010H\u007fZeA"));
        }
        oms_ga oms_gaVarM = M(bArr, i8);
        int i9 = i8 + oms_gaVarM.f122709u;
        int i10 = oms_gaVarM.f122708s;
        byte[] bArr2 = new byte[i10];
        oms_gaVarM.f122707o = bArr2;
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        oms_gaVarM.f122709u = (i9 + oms_gaVarM.f122708s) - i7;
        return oms_gaVarM;
    }

    public oms_ga F(byte[] bArr, int i7) throws oms_ya {
        byte b7 = bArr[i7];
        int i8 = i7 + 1;
        if (b7 != 49) {
            throw new oms_ya(oms_el.m550L(",&\u001fg\u00114X)\u00173X\u0014=\u0013XoL~Q"));
        }
        oms_ga oms_gaVarM = M(bArr, i8);
        oms_gaVarM.f122709u++;
        return oms_gaVarM;
    }

    public oms_ga I(byte[] bArr, int i7) throws oms_ya {
        int i8 = i7 + 1;
        if (bArr[i7] != 2) {
            throw new oms_ya(oms_el.m550L("\u0013\u0019 X.\u000bg\u0016(\fg1\t,\u0002?\u0002*gPuQ"));
        }
        oms_ga oms_gaVarM = M(bArr, i8);
        int i9 = i8 + oms_gaVarM.f122709u;
        int i10 = oms_gaVarM.f122708s;
        byte[] bArr2 = new byte[i10];
        oms_gaVarM.f122707o = bArr2;
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        int i11 = 1;
        while (true) {
            int i12 = oms_gaVarM.f122708s;
            if (i11 > i12) {
                oms_gaVarM.f122709u = i9 - i7;
                return oms_gaVarM;
            }
            byte b7 = bArr[i9];
            i9++;
            int i13 = b7 << ((i12 - i11) * 8);
            i11++;
            oms_gaVarM.f122705c += i13;
        }
    }

    public oms_ga K(byte[] bArr, int i7) throws oms_ya {
        byte b7 = bArr[i7];
        int i8 = i7 + 1;
        if (b7 != 48) {
            throw new oms_ya(oms_pc.L("\u0003\t0H>\u001bw\u00068\u001cw;\u00129\u0002-\u0019+\u0012H\u007f\\oA"));
        }
        oms_ga oms_gaVarM = M(bArr, i8);
        oms_gaVarM.f122709u++;
        return oms_gaVarM;
    }

    public int L(byte b7) {
        return b7 & w0.f144910d;
    }

    public oms_ga M(byte[] bArr, int i7) {
        int i8;
        oms_ga oms_gaVar = new oms_ga();
        if (L(bArr[i7]) < 128) {
            oms_gaVar.f122708s = L(bArr[i7]);
            i8 = i7 + 1;
        } else {
            int i9 = i7 + 1;
            if (L(bArr[i7]) == 129) {
                oms_gaVar.f122708s = L(bArr[i9]);
                i8 = i7 + 2;
            } else {
                int iL = L(bArr[i9]) * 256;
                oms_gaVar.f122708s = iL;
                int iL2 = iL + L(bArr[i7 + 2]);
                i8 = i7 + 3;
                oms_gaVar.f122708s = iL2;
            }
        }
        oms_gaVar.f122709u = i8 - i7;
        return oms_gaVar;
    }

    public oms_ga b(byte[] bArr, int i7) throws oms_ya {
        int i8 = bArr[i7] & w0.f144910d;
        int i9 = i7 + 1;
        if ((i8 >>> 6) != 2) {
            throw new oms_ya(oms_pc.L("\u0003\t0HiVw^w\u0001$H9\u0007#Hg\u0010gZ"));
        }
        int i10 = (i8 >>> 5) == 8 ? i8 - 128 : i8 - 160;
        oms_ga oms_gaVarM = M(bArr, i9);
        oms_gaVarM.f122709u++;
        oms_gaVarM.f122706f = i10;
        return oms_gaVarM;
    }

    public oms_ga e(byte[] bArr, int i7) throws oms_ya {
        int i8 = i7 + 1;
        if (bArr[i7] != 4) {
            throw new oms_ya(oms_el.m550L("\u0013\u0019 X.\u000bg\u0016(\fg7\u0004,\u0002,\u0014,\u00151\t?gPsQ"));
        }
        oms_ga oms_gaVarM = M(bArr, i8);
        int i9 = i8 + oms_gaVarM.f122709u;
        int i10 = oms_gaVarM.f122708s;
        byte[] bArr2 = new byte[i10];
        oms_gaVarM.f122707o = bArr2;
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        oms_gaVarM.f122709u = (i9 + oms_gaVarM.f122708s) - i7;
        return oms_gaVarM;
    }

    public byte[] j(byte[] bArr) {
        return L(f122601o, bArr);
    }

    public byte[] m(byte[] bArr) {
        return L(f122604t, bArr);
    }

    public int L(byte[] bArr, int i7, byte[] bArr2, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (bArr[i7 + i10] != bArr2[i8 + i10]) {
                return i10 + 1;
            }
        }
        return 0;
    }

    public oms_ga j(byte[] bArr, int i7) throws oms_ya {
        oms_ga oms_gaVar = new oms_ga();
        int i8 = i7 + 1;
        if (bArr[i7] != 1) {
            throw new oms_ya(oms_pc.L("\u0003\t0H>\u001bw\u00068\u001cw*\u0018'\u001b-\u0016&w@fA"));
        }
        byte b7 = bArr[i8];
        int i9 = i7 + 2;
        if (b7 != 1) {
            throw new oms_ya(oms_el.m550L("\u000e\u00161\u0019+\u0011#X%\u0017(\u0014\"\u0019)X+\u001d)\u001f3\u0010"));
        }
        int i10 = i7 + 3;
        if (bArr[i9] == 0) {
            oms_gaVar.f122710v = false;
        } else {
            oms_gaVar.f122710v = true;
        }
        oms_gaVar.f122709u = i10 - i7;
        return oms_gaVar;
    }

    public byte[] m(byte[] bArr, byte b7) {
        return L((byte) (b7 + C7394o.f140444b), bArr);
    }

    public int L(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (bArr[i7] != bArr2[i7]) {
                return i7 + 1;
            }
        }
        return 0;
    }

    public oms_ga m(byte[] bArr, int i7) throws oms_ya {
        int i8 = i7 + 1;
        if (bArr[i7] == 3) {
            oms_ga oms_gaVarM = M(bArr, i8);
            int i9 = i8 + oms_gaVarM.f122709u;
            oms_gaVarM.f122711x = bArr[i9];
            int i10 = i9 + 1;
            int i11 = oms_gaVarM.f122708s - 1;
            oms_gaVarM.f122708s = i11;
            byte[] bArr2 = new byte[i11];
            oms_gaVarM.f122707o = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            oms_gaVarM.f122709u = (i10 + oms_gaVarM.f122708s) - i7;
            return oms_gaVarM;
        }
        throw new oms_ya(oms_pc.L("\u0003\t0H>\u001bw\u00068\u001cw*\u001e<\u0004<\u0005!\u0019/w@dA"));
    }

    public oms_ga L(int i7) {
        oms_ga oms_gaVar = new oms_ga();
        if (i7 >= 128 && i7 < 256) {
            oms_gaVar.f122708s = 2;
            oms_gaVar.f122707o = new byte[]{-127, (byte) (i7 % 256)};
            return oms_gaVar;
        }
        if (i7 >= 256) {
            oms_gaVar.f122708s = 3;
            oms_gaVar.f122707o = new byte[]{-126, (byte) (i7 / 256), (byte) (i7 % 256)};
            return oms_gaVar;
        }
        oms_gaVar.f122708s = 1;
        oms_gaVar.f122707o = new byte[]{(byte) (i7 % 256)};
        return oms_gaVar;
    }

    public byte[] L(byte b7, byte[] bArr) {
        return L(b7, bArr, bArr.length);
    }

    public byte[] L(byte b7, byte[] bArr, int i7) {
        byte[] bArr2;
        int i8 = 3;
        if (i7 >= 128 && i7 < 256) {
            bArr2 = new byte[i7 + 3];
            bArr2[0] = b7;
            bArr2[1] = -127;
            bArr2[2] = (byte) (i7 % 256);
        } else if (i7 >= 256) {
            bArr2 = new byte[i7 + 4];
            bArr2[0] = b7;
            bArr2[1] = -126;
            bArr2[2] = (byte) (i7 / 256);
            bArr2[3] = (byte) (i7 % 256);
            i8 = 4;
        } else {
            bArr2 = new byte[i7 + 2];
            bArr2[0] = b7;
            bArr2[1] = (byte) (i7 % 256);
            i8 = 2;
        }
        System.arraycopy(bArr, 0, bArr2, i8, i7);
        return bArr2;
    }

    public byte[] L(byte[] bArr) {
        return L((byte) 4, bArr);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m745L(int i7) {
        byte[] bArrL = oms_aa.L(i7);
        if (i7 == 0) {
            return new byte[]{2, 1, 0};
        }
        int i8 = 0;
        while (i8 < 4 && bArrL[i8] == 0) {
            i8++;
        }
        byte[] bArr = new byte[6 - i8];
        bArr[0] = 2;
        int i9 = 4 - i8;
        bArr[1] = (byte) i9;
        System.arraycopy(bArrL, i8, bArr, 2, i9);
        return bArr;
    }

    public byte[] L(byte[] bArr, byte b7) {
        return L((byte) (b7 + f122607w), bArr);
    }

    public oms_ga L(byte[] bArr, int i7) throws oms_ya {
        int i8 = i7 + 1;
        if (bArr[i7] == 6) {
            oms_ga oms_gaVarM = M(bArr, i8);
            int i9 = i8 + oms_gaVarM.f122709u;
            int i10 = oms_gaVarM.f122708s;
            byte[] bArr2 = new byte[i10];
            oms_gaVarM.f122707o = bArr2;
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            oms_gaVarM.f122709u = (i9 + oms_gaVarM.f122708s) - i7;
            return oms_gaVarM;
        }
        throw new oms_ya(oms_el.m550L(",&\u001fg\u00114X)\u00173X\b:\r=\u0004,\u000e<\u00026\u00131\u00011\u0002*gPqQ"));
    }
}
