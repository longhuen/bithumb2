package com.raon.fido.o.n;

import com.raon.fido.o.i.oms_uh;
import com.raonsecure.oms.auth.utility.crypto.oms_la;
import com.raonsecure.oms.auth.utility.crypto.oms_za;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class oms_sn {
    public static byte[] L(int i7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i7);
        return byteBufferAllocate.array();
    }

    public static short j(byte[] bArr, int i7) throws oms_uh {
        try {
            return ByteBuffer.wrap(bArr, i7, 2).order(ByteOrder.LITTLE_ENDIAN).getShort();
        } catch (Exception unused) {
            throw new oms_uh(oms_la.L("벃팙읟E옆얈'뱳엗셹'킹귿M5뱱읳틝.E강육'정횋픍"));
        }
    }

    public static short m(byte[] bArr, int i7) throws oms_uh {
        try {
            return ByteBuffer.wrap(bArr, i7, 2).order(ByteOrder.LITTLE_ENDIAN).getShort();
        } catch (Exception unused) {
            throw new oms_uh(oms_za.L("볌팪윐v왉얻h뱀얘셊h깮으~;>'$<\u007fh걄윌v져훚픠"));
        }
    }

    public static void j(short s7, byte[] bArr, int i7) throws oms_uh {
        try {
            System.arraycopy(L(s7), 0, bArr, i7, 2);
        } catch (Exception unused) {
            throw new oms_uh(oms_za.L("볒팴윎h왗얥v뱞얆h걄윌v셬졃픠"));
        }
    }

    public static void m(short s7, byte[] bArr, int i7) throws oms_uh {
        j(s7, bArr, i7);
    }

    public static byte[] L(short s7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(s7);
        return byteBufferAllocate.array();
    }

    public static int L(byte[] bArr) throws oms_uh {
        return L(bArr, 0);
    }

    public static int L(byte[] bArr, int i7) throws oms_uh {
        try {
            return ByteBuffer.wrap(bArr, i7, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
        } catch (Exception unused) {
            throw new oms_uh(oms_za.L("볌팪윐v왉얻h뱀얘셊h?&\"h걄윌v져훚픠"));
        }
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static short m190L(byte[] bArr) throws oms_uh {
        return m191L(bArr, 0);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static short m191L(byte[] bArr, int i7) throws oms_uh {
        try {
            return ByteBuffer.wrap(bArr, i7, 2).order(ByteOrder.LITTLE_ENDIAN).getShort();
        } catch (Exception unused) {
            throw new oms_uh(oms_la.L("볡퍻윽'왤엪E밑억섛Et\rh\u0017sE강육'정횋픍"));
        }
    }

    public static byte[] L(byte[] bArr, int i7, int i8) throws oms_uh {
        if (i8 < 0) {
            throw new oms_uh(oms_la.L("잂례핛Ek\u0000i\u0002s\r'걷읳E7벑닣E잖윩"));
        }
        if (i8 == 0) {
            return null;
        }
        try {
            byte[] bArr2 = new byte[i8];
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            return bArr2;
        } catch (Exception unused) {
            throw new oms_uh(oms_za.L("볒팴윎h왗얥v뱞윎h걄윌v벽샺픠"));
        }
    }

    public static void L(int i7, byte[] bArr, int i8) throws oms_uh {
        try {
            System.arraycopy(L(i7), 0, bArr, i8, 4);
        } catch (Exception unused) {
            throw new oms_uh(oms_la.L("벃팙읟E옆얈'뱳엗E강육'셁젒픍"));
        }
    }

    public static void L(short s7, byte[] bArr, int i7) throws oms_uh {
        j(s7, bArr, i7);
    }

    public static void L(byte[] bArr, byte[] bArr2, int i7) throws oms_uh {
        try {
            System.arraycopy(bArr, 0, bArr2, i7, bArr.length);
        } catch (Exception unused) {
            throw new oms_uh(oms_la.L("벃팙읟E옆얈'뱳엗E강육'셁젒픍"));
        }
    }
}
