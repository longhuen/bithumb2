package com.kakao.ad.g;

import android.content.Context;
import com.scichart.core.utility.r;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f106565a;

    b(Context context) {
        this.f106565a = context;
    }

    public void a(c cVar, String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            fileOutputStreamOpenFileOutput = this.f106565a.openFileOutput(str, 0);
            StringBuilder sb = new StringBuilder(200);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStreamOpenFileOutput, "ISO8859-1");
            for (Map.Entry<m, String> entry : cVar.entrySet()) {
                a(sb, entry.getKey().toString(), true);
                sb.append('=');
                a(sb, entry.getValue(), false);
                sb.append(r.f125598a);
                outputStreamWriter.write(sb.toString());
                sb.setLength(0);
            }
            outputStreamWriter.flush();
            d.a(fileOutputStreamOpenFileOutput);
        } catch (Exception unused) {
            d.a(fileOutputStreamOpenFileOutput);
        } catch (Throwable th) {
            d.a(fileOutputStreamOpenFileOutput);
            throw th;
        }
    }

    public c b(String str) throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        FileInputStream fileInputStream = null;
        c cVarA = null;
        try {
            fileInputStreamOpenFileInput = this.f106565a.openFileInput(str);
        } catch (Exception unused) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStreamOpenFileInput, 8192);
            bufferedInputStream.mark(Integer.MAX_VALUE);
            boolean zA = a(bufferedInputStream);
            bufferedInputStream.reset();
            cVarA = !zA ? a(new InputStreamReader(bufferedInputStream, "ISO8859-1")) : a(new InputStreamReader(bufferedInputStream));
            d.a(fileInputStreamOpenFileInput);
        } catch (Exception unused2) {
            d.a(fileInputStreamOpenFileInput);
        } catch (Throwable th2) {
            fileInputStream = fileInputStreamOpenFileInput;
            th = th2;
            d.a(fileInputStream);
            throw th;
        }
        return cVarA;
    }

    private boolean a(BufferedInputStream bufferedInputStream) {
        byte b7;
        do {
            b7 = (byte) bufferedInputStream.read();
            if (b7 == -1 || b7 == 35 || b7 == 10 || b7 == 61) {
                return false;
            }
        } while (b7 != 21);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x013f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8 A[PHI: r12
      0x00c8: PHI (r12v3 char) = (r12v1 char), (r12v1 char), (r12v4 char), (r12v5 char), (r12v8 char), (r12v1 char) binds: [B:112:0x0140, B:115:0x0145, B:68:0x00e1, B:67:0x00de, B:64:0x00d1, B:174:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized com.kakao.ad.g.c a(java.io.Reader r17) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.ad.g.b.a(java.io.Reader):com.kakao.ad.g.c");
    }

    private void a(StringBuilder sb, String str, boolean z7) {
        int i7;
        if (z7 || str.length() <= 0 || str.charAt(0) != ' ') {
            i7 = 0;
        } else {
            sb.append("\\ ");
            i7 = 1;
        }
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            switch (cCharAt) {
                case '\t':
                    sb.append("\\t");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case 11:
                default:
                    if ("\\#!=:".indexOf(cCharAt) >= 0 || (z7 && cCharAt == ' ')) {
                        sb.append('\\');
                    }
                    if (cCharAt >= ' ' && cCharAt <= '~') {
                        sb.append(cCharAt);
                    } else {
                        String hexString = Integer.toHexString(cCharAt);
                        sb.append("\\u");
                        for (int i8 = 0; i8 < 4 - hexString.length(); i8++) {
                            sb.append("0");
                        }
                        sb.append(hexString);
                    }
                    break;
                case '\f':
                    sb.append("\\f");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
            }
            i7++;
        }
    }

    public void a(String str) {
        Context context = this.f106565a;
        if (context == null) {
            return;
        }
        context.deleteFile(str);
    }
}
