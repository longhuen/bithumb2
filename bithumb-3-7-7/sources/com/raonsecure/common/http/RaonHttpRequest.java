package com.raonsecure.common.http;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.common.logger.RSLogger;
import com.raonsecure.common.pat_t;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.Enumeration;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.TrustManager;
import javax.security.cert.CertificateEncodingException;
import javax.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
public class RaonHttpRequest {
    public static final String COMMAND_ID = "COMMAND_ID";
    public static final String DATA = "DATA";
    public static final String ERRORCODE = "ERRORCODE";
    public static final String ERRORMSG = "ERRORMSG";
    public static final short ERROR_NETWORK = 6019;
    public static final short ERROR_NETWORK_EXCEPTION = 6034;
    public static final short ERROR_OPTYPE = 6083;
    public static final short ERROR_PROTOCOL_NORECVDATA = 6021;
    public static final String JWT = "JWT";
    public static final String RESULT = "RESULT";
    public static final String SESSIONKEY = "sessionKey";
    public static final int UAF_Operation = 1;
    public static final int UAF_Operation_Completion = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f122113f = "RaonHTTPRequest";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f122114r;
    public static int timeout;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f122115t = RaonHttpManager.getConnectionTimeoutSec() * 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static int f122116x = RaonHttpManager.getReadTimeoutSec() * 1000;

    public static byte[] getServerCert(HttpsURLConnection httpsURLConnection) {
        byte[] encoded;
        OnePassLogger.d(f122113f, pat_t.m("3X n1O\"X&~1O "), RSLogger.m("\u0001$\u0013\"\u0006"));
        try {
            encoded = httpsURLConnection.getServerCertificates()[0].getEncoded();
        } catch (Exception e7) {
            OnePassLogger.d(f122113f, pat_t.m("3X n1O\"X&~1O "), e7.getMessage());
            encoded = null;
        }
        OnePassLogger.d(f122113f, RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006"), pat_t.m("1S0"));
        return encoded;
    }

    public static void response(Context context, String str, int i7, String str2, IRaonHTTPCallback iRaonHTTPCallback) {
        new pat_p(str, i7, str2, context, iRaonHTTPCallback).start();
    }

    public static void responseToAsync(Context context, String str, String str2, String str3, Handler handler) {
        OnePassLogger.d(f122113f, RSLogger.m("\u00005\u0001 \u001d>\u00015&?3#\u000b>\u0011"), pat_t.m("'I5O "));
        new pat_g(context, str, str2, str3, handler).start();
        OnePassLogger.e(f122113f, RSLogger.m("\u00005\u0001 \u001d>\u00015&?3#\u000b>\u0011"), "");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:19|(3:21|(2:24|22)|130)|25|(3:125|26|27)|(6:(3:32|33|(1:72))|129|45|(1:55)(1:50)|56|(0))|34|122|35|127|36|(3:120|37|(1:39)(1:131))|44) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:19|(3:21|(2:24|22)|130)|25|125|26|27|(6:(3:32|33|(1:72))|129|45|(1:55)(1:50)|56|(0))|34|122|35|127|36|(3:120|37|(1:39)(1:131))|44) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x037f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0380, code lost:
    
        r16 = r10;
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0383, code lost:
    
        r10 = null;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0387, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0388, code lost:
    
        r16 = r10;
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x038b, code lost:
    
        r10 = null;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x038e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x038f, code lost:
    
        r16 = r10;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0393, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0394, code lost:
    
        r16 = r10;
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0407 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x040e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0415 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle responseToSync(android.content.Context r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.raonsecure.common.http.RaonHttpRequest.responseToSync(android.content.Context, java.lang.String, java.lang.String, java.lang.String):android.os.Bundle");
    }

    public static SSLContext trustHosts(Context context, String str) {
        SSLContext sSLContext;
        OnePassLogger.d(f122113f, pat_t.m("I&H'I\u001cR'I'"), RSLogger.m("\u0001$\u0013\"\u0006"));
        SSLContext sSLContext2 = null;
        try {
            OnePassLogger.i(f122113f, pat_t.m("I&H'I\u001cR'I'"), RSLogger.m(";#$5\u00009\u0014)18\u00139\u001cp\u001b#R$\u0000%\u0017"));
            sSLContext = SSLContext.getInstance(pat_t.m("\u0000q\u0007"));
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    sSLContext.init(null, new TrustManager[]{new pat_w(context)}, new SecureRandom());
                } else {
                    sSLContext.init(null, new TrustManager[]{new pat_v(context)}, new SecureRandom());
                }
            } catch (IOException e7) {
                e = e7;
                sSLContext2 = sSLContext;
                String strM = RSLogger.m("$\u0000%\u0001$:?\u0001$\u0001");
                StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m("\u001dr\u0011E7X$I=R:\u001d=Nt"));
                sbInsert.append(e.getMessage());
                OnePassLogger.e(f122113f, strM, sbInsert.toString());
                sSLContext = sSLContext2;
            } catch (KeyManagementException e8) {
                e = e8;
                sSLContext2 = sSLContext;
                String strM2 = RSLogger.m("$\u0000%\u0001$:?\u0001$\u0001");
                StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_t.m("v1D\u0019\\:\\3X9X:I\u0011E7X$I=R:\u001d=Nt"));
                sbInsert2.append(e.getMessage());
                OnePassLogger.e(f122113f, strM2, sbInsert2.toString());
                sSLContext = sSLContext2;
            } catch (KeyStoreException e9) {
                e = e9;
                sSLContext2 = sSLContext;
                String strM3 = RSLogger.m("$\u0000%\u0001$:?\u0001$\u0001");
                StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_t.m("\u001fX-n R&X\u0011E7X$I=R:\u001d=Nt"));
                sbInsert3.append(e.getMessage());
                OnePassLogger.e(f122113f, strM3, sbInsert3.toString());
                sSLContext = sSLContext2;
            } catch (NoSuchAlgorithmException e10) {
                e = e10;
                sSLContext2 = sSLContext;
                String strM4 = RSLogger.m("$\u0000%\u0001$:?\u0001$\u0001");
                StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_t.m("s;n!^<|8Z;O=I<P\u0011E7X$I=R:\u001d=Nt"));
                sbInsert4.append(e.getMessage());
                OnePassLogger.e(f122113f, strM4, sbInsert4.toString());
                sSLContext = sSLContext2;
            } catch (CertificateException e11) {
                e = e11;
                sSLContext2 = sSLContext;
                String strM5 = RSLogger.m("$\u0000%\u0001$:?\u0001$\u0001");
                StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_t.m("~1O T2T7\\ X\u0011E7X$I=R:\u001d=Nt"));
                sbInsert5.append(e.getMessage());
                OnePassLogger.e(f122113f, strM5, sbInsert5.toString());
                sSLContext = sSLContext2;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (KeyManagementException e13) {
            e = e13;
        } catch (KeyStoreException e14) {
            e = e14;
        } catch (NoSuchAlgorithmException e15) {
            e = e15;
        } catch (CertificateException e16) {
            e = e16;
        }
        OnePassLogger.d(f122113f, RSLogger.m("$\u0000%\u0001$:?\u0001$\u0001"), pat_t.m("1S0"));
        return sSLContext;
    }

    public static void response(Context context, String str, String str2, String str3, Handler handler) {
        OnePassLogger.d(f122113f, RSLogger.m("\"\u0017#\u0002?\u001c#\u0017"), pat_t.m("'I5O "));
        responseToAsync(context, str, str2, str3, handler);
        OnePassLogger.i(f122113f, RSLogger.m("\"\u0017#\u0002?\u001c#\u0017"), pat_t.m("1S0"));
    }

    public static byte[] getServerCert(SSLContext sSLContext) {
        SSLSessionContext clientSessionContext;
        Enumeration<byte[]> ids;
        OnePassLogger.d(f122113f, RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006"), pat_t.m("'I5O "));
        byte[] encoded = null;
        if (sSLContext == null || (ids = (clientSessionContext = sSLContext.getClientSessionContext()).getIds()) == null || !ids.hasMoreElements()) {
            OnePassLogger.d(f122113f, RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006"), pat_t.m("1S0"));
            return null;
        }
        try {
            X509Certificate x509Certificate = clientSessionContext.getSession(ids.nextElement()).getPeerCertificateChain()[0];
            encoded = x509Certificate.getEncoded();
            OnePassLogger.i(f122113f, RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006"), pat_t.m("~\u0017~\u001d'X&K1Ot^1O T2T7\\ T;StT:[;\u001d~\u0017~"));
            String strM = RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006");
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m("t'N!X&y\u001a\u001d=Nt"));
            sbInsert.append(x509Certificate.getIssuerDN());
            OnePassLogger.i(f122113f, strM, sbInsert.toString());
            String strM2 = RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_t.m("\u0007H6W1^ y\u001a\u001d=Nt"));
            sbInsert2.append(x509Certificate.getSubjectDN());
            OnePassLogger.i(f122113f, strM2, sbInsert2.toString());
        } catch (SSLPeerUnverifiedException e7) {
            String strM3 = RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006");
            StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_t.m("n\u0007q\u0004X1O\u0001S\"X&T2T1Y\u0011E7X$I=R:\u001d=Nt"));
            sbInsert3.append(e7.getMessage());
            OnePassLogger.e(f122113f, strM3, sbInsert3.toString());
        } catch (CertificateEncodingException e8) {
            String strM4 = RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006");
            StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_t.m("~1O T2T7\\ X\u0011S7R0T:Z\u0011E7X$I=R:\u001d=Nt"));
            sbInsert4.append(e8.getMessage());
            OnePassLogger.e(f122113f, strM4, sbInsert4.toString());
        } catch (Exception e9) {
            String strM5 = RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006");
            StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_t.m("1E7X$I=R:\u001d=Nt"));
            sbInsert5.append(e9.getMessage());
            OnePassLogger.e(f122113f, strM5, sbInsert5.toString());
        }
        OnePassLogger.d(f122113f, RSLogger.m("\u00155\u0006\u0003\u0017\"\u00045\u0000\u0013\u0017\"\u0006"), pat_t.m("1S0"));
        return encoded;
    }
}
