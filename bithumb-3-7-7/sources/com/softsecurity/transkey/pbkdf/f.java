package com.softsecurity.transkey.pbkdf;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.C7394o;

/* JADX INFO: loaded from: classes5.dex */
public class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f127078e = -1;

    private static /* synthetic */ SecretKeySpec p(String str, String str2, String str3, byte[] bArr, int i7, int i8) throws GeneralSecurityException, UnsupportedEncodingException {
        if (str3.length() == 0) {
            throw new IllegalArgumentException(com.softsecurity.transkey.util.a.h("c}`odsax3u`<vqchj"));
        }
        if (i7 < 1 || (i7 >= 32 && i7 < 64)) {
            throw new IllegalArgumentException(com.softsecurity.transkey.util.c.c("q\u001ej\u0018gn\u0001/U.D2F(I|H/\u00013T(\u00013G|S=O;D|\t1T/U|C9\u0001>D(V9D2\u0001m\u0001=O8\u0001o\u0010|G3S|D$Q3O9O(H=M|R(S9O;U4\u00013S|\u0017h\u0001=O8\u00014H;I9S|G3S|H(D.@(H3O|B3T2Uu"));
        }
        byte[] bytes = str3.getBytes(com.softsecurity.transkey.util.a.h("FHU1+"));
        if (i7 < 64) {
            i7 = 1 << i7;
        }
        return new SecretKeySpec(c.b(str, bytes, bArr, i7, i8 / 8), str2);
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public int a() {
        return this.f127078e;
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public int b() {
        return (j() + l()) / 8;
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public b c() {
        return new f();
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public String d() {
        return com.softsecurity.transkey.util.c.c("q\u001ej\u0018gn\f\u000fi\u001d\u0010q`\u0019rn\u0014j\f\u0014l\u001dbqr\u0014`n\u0014j");
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public void e(String str, int i7) throws GeneralSecurityException, UnsupportedEncodingException {
        this.f127075b = Cipher.getInstance(n());
        this.f127074a = p(k(), i(), str, q(), i7, j());
        this.f127077d = Mac.getInstance(m());
        this.f127076c = p(k(), m(), str, o(), i7, l());
        this.f127078e = i7;
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public void f(SecretKeySpec secretKeySpec, SecretKeySpec secretKeySpec2) throws GeneralSecurityException, UnsupportedEncodingException {
        this.f127075b = Cipher.getInstance(n());
        this.f127074a = secretKeySpec;
        this.f127077d = Mac.getInstance(m());
        this.f127076c = secretKeySpec2;
        this.f127078e = -1;
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public void g(byte[] bArr) throws GeneralSecurityException, UnsupportedEncodingException {
        int iJ = j() / 8;
        int iL = l() / 8;
        if (bArr.length != iJ + iL) {
            throw new InvalidKeySpecException(com.softsecurity.transkey.util.c.c("C=E|J9X|R5[9"));
        }
        this.f127075b = Cipher.getInstance(n());
        this.f127074a = new SecretKeySpec(bArr, 0, iJ, i());
        this.f127077d = Mac.getInstance(m());
        this.f127076c = new SecretKeySpec(bArr, iJ, iL, m());
        this.f127078e = -1;
    }

    @Override // com.softsecurity.transkey.pbkdf.b
    public boolean h() {
        try {
            this.f127075b = Cipher.getInstance(n());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    protected String i() {
        return com.softsecurity.transkey.util.c.c("\u001dd\u000f");
    }

    protected int j() {
        return 256;
    }

    protected String k() {
        return "HmacSHA1";
    }

    protected int l() {
        return 256;
    }

    protected String m() {
        return "HmacSHA256";
    }

    protected String n() {
        return com.softsecurity.transkey.util.a.h("]VO<_Q_<LX_@)C}wxzrt");
    }

    protected byte[] o() {
        return new byte[]{-42, -125, -113, 122, C7394o.f140444b, 92, 51, -118, -115, -58, 25, 45, 11, 11, 69, 62};
    }

    protected byte[] q() {
        return new byte[]{-23, 102, -105, -73, -90, -37, C7394o.f140445c, 74, 69, 87, 118, oms_ab.f122607w, -111, -122, 50, 110};
    }
}
