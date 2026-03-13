package com.raon.fido.uaf.util;

import com.raon.fido.uaf.auth.common.AuthException;
import com.raon.fido.uaf.metadata.VerificationMethodDescriptor;
import com.raon.fido.uaf.protocol.Operation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class TLVHelper {
    public static short J(byte[] bArr, int i7) throws AuthException {
        try {
            return ByteBuffer.wrap(bArr, i7, 2).order(ByteOrder.LITTLE_ENDIAN).getShort();
        } catch (Exception unused) {
            throw new AuthException(VerificationMethodDescriptor.m309c("벏팖읓J옊얇+뱼엛셶+\u0019c\u0005y\u001e+걸읏J졻훦핣"));
        }
    }

    public static short M(byte[] bArr, int i7) throws AuthException {
        try {
            return ByteBuffer.wrap(bArr, i7, 2).order(ByteOrder.LITTLE_ENDIAN).getShort();
        } catch (Exception unused) {
            throw new AuthException(Operation.c("벨팙이E옭얈\f뱳염셹\f깝의M_\rC\u0017XL\f걷읨E졜훩필"));
        }
    }

    public static byte[] c(int i7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i7);
        return byteBufferAllocate.array();
    }

    public static void J(short s7, byte[] bArr, int i7) throws AuthException {
        c(s7, bArr, i7);
    }

    public static void M(short s7, byte[] bArr, int i7) throws AuthException {
        c(s7, bArr, i7);
    }

    public static byte[] c(short s7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(s7);
        return byteBufferAllocate.array();
    }

    public static int c(byte[] bArr) throws AuthException {
        return c(bArr, 0);
    }

    public static int c(byte[] bArr, int i7) throws AuthException {
        try {
            return ByteBuffer.wrap(bArr, i7, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
        } catch (Exception unused) {
            throw new AuthException(VerificationMethodDescriptor.m309c("벏팖읓J옊얇+뱼엛셶+\u0003e\u001e+걸읏J졻훦핣"));
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static short m443c(byte[] bArr) throws AuthException {
        return J(bArr, 0);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static short m444c(byte[] bArr, int i7) throws AuthException {
        try {
            return ByteBuffer.wrap(bArr, i7, 2).order(ByteOrder.LITTLE_ENDIAN).getShort();
        } catch (Exception unused) {
            throw new AuthException(VerificationMethodDescriptor.m309c("볮퍷윲+왫엦J밝얺섗J탗궒#X밟윞튳C+걸읏J졻훦핣"));
        }
    }

    public static byte[] c(byte[] bArr, int i7, int i8) throws AuthException {
        if (i8 < 0) {
            throw new AuthException(Operation.c("쟠렉픹\f\tI\u000bK\u0011DE갾윑\fU볘늁\f쟴읠"));
        }
        if (i8 == 0) {
            return null;
        }
        try {
            byte[] bArr2 = new byte[i8];
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            return bArr2;
        } catch (Exception unused) {
            throw new AuthException(VerificationMethodDescriptor.m309c("볮퍷윲+왫엦J밝윲+걸읏J볾샆핣"));
        }
    }

    public static void c(int i7, byte[] bArr, int i8) throws AuthException {
        try {
            System.arraycopy(c(i7), 0, bArr, i8, 4);
        } catch (Exception unused) {
            throw new AuthException(VerificationMethodDescriptor.m309c("볮퍷윲+왫엦J밝얺+걸읏J섯졿핣"));
        }
    }

    public static void c(short s7, byte[] bArr, int i7) throws AuthException {
        try {
            System.arraycopy(c(s7), 0, bArr, i7, 2);
        } catch (Exception unused) {
            throw new AuthException(Operation.c("볡퍐윽\f왤엁E밺억\f걷읨E섈조필"));
        }
    }

    public static void c(byte[] bArr, byte[] bArr2, int i7) throws AuthException {
        try {
            System.arraycopy(bArr, 0, bArr2, i7, bArr.length);
        } catch (Exception unused) {
            throw new AuthException(Operation.c("볡퍐윽\f왤엁E밺억\f걷읨E섈조필"));
        }
    }
}
