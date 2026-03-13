package com.raonsecure.oms.auth.utility.crypto;

import com.raonsecure.oms.auth.o.oms_ub;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes5.dex */
public class oms_la {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f122803v = 300000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Socket f122804f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f122805o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected DataOutputStream f122806s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected DataInputStream f122807u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected byte f122808x;

    public oms_la(String str, int i7) throws oms_wa {
        this.f122804f = null;
        this.f122806s = null;
        this.f122807u = null;
        this.f122805o = false;
        try {
            this.f122804f = new Socket(InetAddress.getByName(str), i7);
            this.f122806s = new DataOutputStream(this.f122804f.getOutputStream());
            this.f122807u = new DataInputStream(this.f122804f.getInputStream());
        } catch (IOException unused) {
            throw new oms_wa(oms_e.L("k\u000fq%u\u000fkJ`\u0018w\u0005w"));
        }
    }

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'e');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 7);
        }
        return new String(cArr);
    }

    public void j(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i7 = 0;
        while (length > 0) {
            int i8 = this.f122807u.read(bArr, i7, length);
            if (i8 == -1) {
                return;
            }
            length -= i8;
            i7 += i8;
        }
    }

    public void m(byte[] bArr) throws IOException {
        this.f122806s.write(bArr);
    }

    public void L() throws oms_wa {
        try {
            DataInputStream dataInputStream = this.f122807u;
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            DataOutputStream dataOutputStream = this.f122806s;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
            Socket socket = this.f122804f;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e7) {
            StringBuilder sbInsert = new StringBuilder().insert(0, oms_ub.L("L\nV,N\u0000Q\n\u0002\nP\u001dM\u001d\u0002U\u0002"));
            sbInsert.append(e7.getMessage());
            throw new oms_wa(sbInsert.toString());
        }
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m765L() throws oms_wa {
        byte[] bArr = new byte[3];
        try {
            this.f122807u.readFully(bArr);
            this.f122808x = bArr[0];
            int i7 = ((bArr[1] & 255) * 256) + (bArr[2] & 255);
            if (i7 < 0 || i7 > 65536) {
                StringBuilder sbInsert = new StringBuilder().insert(0, oms_ub.L("&L\u0019C\u0003K\u000b\u0002\u000bC\u001bCON\nL\bV\u0007\u0002U\u0002"));
                sbInsert.append(i7);
                throw new oms_wa(sbInsert.toString());
            }
            if (i7 == 0) {
                return null;
            }
            byte[] bArr2 = new byte[i7];
            this.f122807u.readFully(bArr2);
            return bArr2;
        } catch (IOException unused) {
            throw new oms_wa(oms_e.L("\u0018`\u000ba>j\u0001`\u0004%\u000fw\u0018j\u0018%"));
        }
    }

    public oms_la(String str, int i7, String str2, int i8) throws oms_wa {
        this.f122804f = null;
        this.f122806s = null;
        this.f122807u = null;
        this.f122805o = false;
        try {
            this.f122804f = new Socket(InetAddress.getByName(str), i7);
            this.f122806s = new DataOutputStream(this.f122804f.getOutputStream());
            this.f122807u = new DataInputStream(this.f122804f.getInputStream());
            this.f122805o = true;
        } catch (IOException unused) {
        }
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_ub.L("\u001cG\u001dT\nP<V\u000eV\n\u0002"));
        sbInsert.append(this.f122805o);
        oms_va.j("lumen", sbInsert.toString());
        if (!this.f122805o) {
            try {
                InetAddress byName = InetAddress.getByName(str2);
                oms_va.j("lumen", oms_e.L("N9K\u000fqJ4"));
                StringBuilder sbInsert2 = new StringBuilder().insert(0, oms_ub.L("Q\nP\u0019G\u001dc\u000bF\u001d\u0002"));
                sbInsert2.append(byName);
                sbInsert2.append(oms_e.L("\u0019U\u0005w\u001e%"));
                sbInsert2.append(i8);
                oms_va.j("lumen", sbInsert2.toString());
                this.f122804f = new Socket(byName, i8);
                oms_va.j("lumen", oms_ub.L("i<l\nVO\u0010"));
                this.f122806s = new DataOutputStream(this.f122804f.getOutputStream());
                this.f122807u = new DataInputStream(this.f122804f.getInputStream());
            } catch (IOException unused2) {
                throw new oms_wa(oms_e.L("k\u000fq%u\u000fkJ`\u0018w\u0005w"));
            }
        }
        try {
            this.f122804f.setSoTimeout(f122803v);
        } catch (SocketException e7) {
            e7.printStackTrace();
        }
    }

    public void L(byte[] bArr, byte b7) throws oms_wa {
        try {
            byte[] bArr2 = new byte[bArr.length + 3];
            bArr2[0] = b7;
            bArr2[1] = (byte) ((bArr.length >> 8) & 255);
            bArr2[2] = (byte) (bArr.length & 255);
            System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
            this.f122806s.write(bArr2);
        } catch (IOException unused) {
            throw new oms_wa(oms_ub.L("U\u001dK\u001bG;M\u0004G\u0001\u0002\nP\u001dM\u001d\u0002"));
        }
    }

    public void L(byte[] bArr) throws Exception {
        this.f122807u.read(bArr);
    }
}
