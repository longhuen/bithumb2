package com.raonsecure.oms.auth.n;

import com.raon.fido.n.oms_mk;
import com.raon.fido.o.i.oms_uh;
import com.raon.fido.o.n.oms_sn;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.oms.asm.o.oms_qn;
import com.raonsecure.oms.asm.oms_rk;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class oms_fb {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f122415u = "UserNameKeyHandle";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f122416f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f122417x;

    public oms_fb() {
    }

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'C');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'x');
        }
        return new String(cArr);
    }

    public byte[] j() throws oms_uh {
        OnePassLogger.d(f122415u, oms_qn.L(">\u001b8\u001a?\u0010"), oms_rk.L(".7<1)"));
        try {
            int iL = L();
            byte[] bArr = new byte[iL];
            oms_sn.m((short) 14338, bArr, 0);
            oms_sn.L((short) (iL - 4), bArr, 2);
            oms_sn.m((short) 10246, bArr, 4);
            oms_sn.L((short) this.f122417x.length, bArr, 6);
            oms_sn.L(this.f122417x, bArr, 8);
            int length = this.f122417x.length;
            int i7 = length + 8;
            oms_sn.m((short) 10241, bArr, i7);
            oms_sn.L((short) this.f122416f.length, bArr, length + 10);
            oms_sn.L(this.f122416f, bArr, length + 12);
            if (i7 + this.f122416f.length + 4 == iL) {
                OnePassLogger.d(f122415u, oms_rk.L("&3 2'8"), oms_qn.L("\u00105\u0011"));
                return bArr;
            }
            OnePassLogger.e(f122415u, oms_qn.L(">\u001b8\u001a?\u0010"), oms_rk.L("윻켉땪둁c\t\u000f\u000bc퀱깳옝c윥켗땴둟}웗쇑뒧윅c퀱깳}픪윩c셁렟}튃맡"));
            OnePassLogger.d(f122415u, oms_qn.L(">\u001b8\u001a?\u0010"), oms_rk.L("8-9"));
            throw new oms_uh(oms_qn.L("윣켡땲둩{!\u0017#{퀙깫옵{윍켏땜둇U웏쇹뒿윭{퀙깫U픲윁{셩렇U튛막"));
        } catch (IndexOutOfBoundsException unused) {
            OnePassLogger.e(f122415u, oms_rk.L("&3 2'8"), oms_qn.L("윣켡땲U볟팉{뱣윃U왚얘얋U걉윱{셑졎픭롿픝"));
            OnePassLogger.d(f122415u, oms_rk.L("&3 2'8"), oms_qn.L("\u00105\u0011"));
            throw new oms_uh(oms_rk.L("윻켉땪}볇팡c뱋윛}왂얰얓}걑윙c셹졖픅롧픵"));
        }
    }

    public byte[] m() {
        return this.f122417x;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_qn.L("\u000e\u0006>\u0007\u0015\u00146\u0010\u0010\u0010\"=:\u001b?\u0019>U\u0000\u0000(\u0010);:\u0018>H"));
        sbInsert.append(Arrays.toString(this.f122417x));
        sbInsert.append(oms_rk.L("o}(8:\u0015\"3'1&`"));
        sbInsert.append(Arrays.toString(this.f122416f));
        sbInsert.append(oms_qn.L("("));
        return sbInsert.toString();
    }

    public oms_fb(byte[] bArr, byte[] bArr2) {
        this.f122417x = bArr;
        this.f122416f = bArr2;
    }

    public static oms_fb L(byte[] bArr) throws oms_uh {
        OnePassLogger.d(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L(".7<1)"));
        try {
            oms_fb oms_fbVar = new oms_fb();
            if (bArr == null) {
                OnePassLogger.e(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L(")/+c40}-(/1"));
                OnePassLogger.d(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("8-9"));
                throw new oms_uh();
            }
            if (oms_sn.j(bArr, 0) != 14338) {
                OnePassLogger.e(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("킟궥걃}\u0017<$\u0002\u0016.&/\r<.8\u001c<-9\u001c\u0016&$\u000b<-9/8걃}씇늅"));
                OnePassLogger.d(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("8-9"));
                throw new oms_uh(oms_qn.L("킇궍걛U\u000f\u0014<*\u000e\u0006>\u0007\u0015\u00146\u0010\u0004\u00145\u0011\u0004>>\f\u0013\u00145\u00117\u0010걛U씟늭"));
            }
            if (oms_sn.m(bArr, 2) + 4 != bArr.length) {
                OnePassLogger.e(f122415u, oms_rk.L("'8 2'8"), oms_qn.L("!:\u0012\u0004 (\u0010);:\u0018>*:\u001b?*\u0010\u0010\"=:\u001b?\u0019>윭{깍윯U픟뒩{걧윯U쟃U뫠둝"));
                OnePassLogger.d(f122415u, oms_rk.L("'8 2'8"), oms_qn.L("\u00105\u0011"));
                throw new oms_uh(oms_rk.L("\t\":\u001c\b081\u0013\"0&\u0002\"3'\u0002\b8:\u0015\"3'1&윅c깥윷}픇뒁c걏윷}쟛}뫸둵"));
            }
            if (oms_sn.j(bArr, 4) != 10246) {
                OnePassLogger.e(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("킟궥걃}\u0017<$\u0002\u0016.&/\r<.8윷}씇늅"));
                OnePassLogger.d(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("8-9"));
                throw new oms_uh(oms_qn.L("킇궍걛U\u000f\u0014<*\u000e\u0006>\u0007\u0015\u00146\u0010윯U씟늭"));
            }
            short sM = oms_sn.m(bArr, 6);
            oms_fbVar.m(oms_sn.L(bArr, 8, sM));
            int i7 = sM + 8;
            if (oms_sn.j(bArr, i7) != 10241) {
                OnePassLogger.e(f122415u, oms_rk.L("'8 2'8"), oms_qn.L("킩궣걵{!:\u0012\u0004>>\f\u0013\u00145\u00117\u0010윯U씟늭"));
                OnePassLogger.d(f122415u, oms_rk.L("'8 2'8"), oms_qn.L("\u00105\u0011"));
                throw new oms_uh(oms_rk.L("킁궻걝c\t\":\u001c\u0016&$\u000b<-9/8윷}씇늅"));
            }
            short sM2 = oms_sn.m(bArr, sM + 10);
            oms_fbVar.m616L(oms_sn.L(bArr, sM + 12, sM2));
            if (i7 + sM2 + 4 == bArr.length) {
                return oms_fbVar;
            }
            OnePassLogger.e(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("땗켉땪}볇팡윛}퀯깭옃}땗켉땪둁c웉쇏윅c퀱깳}픪윩c셁렟}튃맡"));
            OnePassLogger.d(f122415u, oms_qn.L("?\u00108\u001a?\u0010"), oms_rk.L("8-9"));
            throw new oms_uh(oms_qn.L("땏켡땲U볟팉윃U퀷깅옛U땏켡땲둩{웡쇗윭{퀙깫U픲윁{셩렇U튛막"));
        } catch (IndexOutOfBoundsException e7) {
            String strL = oms_rk.L("'8 2'8");
            StringBuilder sbInsert = new StringBuilder().insert(0, oms_qn.L("<5\u0011>\r\u0014\u0000/:=74\u00005\u0011(0#\u0016>\u0005/\u001c4\u001b{\u001c(U"));
            sbInsert.append(e7.getMessage());
            OnePassLogger.e(f122415u, strL, sbInsert.toString());
            OnePassLogger.e(f122415u, oms_rk.L("'8 2'8"), oms_qn.L("땏켡땲U\u000f9\rU왚얘{뱣윃U댫윁킛얥{졤궧픝"));
            OnePassLogger.d(f122415u, oms_rk.L("'8 2'8"), oms_qn.L("\u00105\u0011"));
            throw new oms_uh(oms_rk.L("땗켉땪}\u0017\u0011\u0015}왂얰c뱋윛}댳윩킃얍c졌궿픵"));
        }
    }

    public void m(byte[] bArr) {
        this.f122417x = bArr;
    }

    short L() throws oms_uh {
        OnePassLogger.d(f122415u, oms_qn.L("\u0016:\u00198!\u0017#\b\u001c!\u0010"), oms_rk.L(".7<1)"));
        try {
            m617L();
            short length = (short) (((short) (((short) 4) + this.f122417x.length + 4)) + this.f122416f.length + 4);
            OnePassLogger.d(f122415u, oms_qn.L("\u0016:\u00198!\u0017#\b\u001c!\u0010"), oms_rk.L("8-9"));
            return length;
        } catch (oms_uh e7) {
            String strL = oms_qn.L("\u0016:\u00198!\u0017#\b\u001c!\u0010");
            StringBuilder sbInsert = new StringBuilder().insert(0, oms_rk.L("\u001c6)+\u0018;>&-74,3c40}"));
            sbInsert.append(e7.getMessage());
            OnePassLogger.e(f122415u, strL, sbInsert.toString());
            OnePassLogger.d(f122415u, oms_qn.L("\u0016:\u00198!\u0017#\b\u001c!\u0010"), oms_rk.L("8-9"));
            throw e7;
        }
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    boolean m617L() throws oms_uh {
        OnePassLogger.d(f122415u, oms_rk.L(" 5&>(\u001b*8/90\u000b\"1*9"), oms_qn.L("\u0006/\u0014)\u0001"));
        if (this.f122417x != null) {
            if (this.f122416f != null) {
                OnePassLogger.d(f122415u, oms_rk.L(" 5&>(\u001b*8/90\u000b\"1*9"), oms_qn.L("\u00105\u0011"));
                return true;
            }
            OnePassLogger.e(f122415u, oms_qn.L("8\u001d>\u0016032\u00107\u0011(#:\u00192\u0011"), oms_rk.L("6&$\u000b<-9/8c40}-(/1"));
            OnePassLogger.d(f122415u, oms_qn.L("8\u001d>\u0016032\u00107\u0011(#:\u00192\u0011"), oms_rk.L("8-9"));
            throw new oms_uh(oms_qn.L("0\u0010\"=:\u001b?\u0019>윁{\u001b.\u00197쟱"));
        }
        OnePassLogger.e(f122415u, oms_rk.L(" 5&>(\u001b*8/90\u000b\"1*9"), oms_qn.L(".\u0006>\u0007\u0015\u00146\u0010{\u001c(U5\u00007\u0019"));
        OnePassLogger.d(f122415u, oms_rk.L(" 5&>(\u001b*8/90\u000b\"1*9"), oms_qn.L("\u00105\u0011"));
        throw new oms_uh(oms_rk.L("(081\u0013\"0&윩c361/쟙"));
    }

    public boolean L(oms_fb oms_fbVar) {
        return oms_fbVar != null && oms_mk.L(this.f122417x, oms_fbVar.m()) && oms_mk.L(this.f122416f, oms_fbVar.m618L());
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m618L() {
        return this.f122416f;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public void m616L(byte[] bArr) {
        this.f122416f = bArr;
    }
}
