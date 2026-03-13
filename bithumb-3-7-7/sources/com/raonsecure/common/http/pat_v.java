package com.raonsecure.common.http;

import android.content.Context;
import com.raonsecure.common.constant.OPAuthnrResultCode;
import com.raonsecure.common.logger.OPLoggerManager;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.common.logger.RSLogger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class pat_v implements X509TrustManager {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f122128f = "RaonTrustManager";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private X509TrustManager f122129r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private X509Certificate[] f122130t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private X509TrustManager f122131x;

    public pat_v(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.f122129r = null;
        this.f122130t = null;
        OnePassLogger.d(f122128f, f122128f, OPAuthnrResultCode.m("6f$`1"));
        this.f122129r = null;
        if (RaonHttpManager.getCertificationCA() != null) {
            this.f122129r = m(context);
        }
        X509TrustManager x509TrustManagerM = m();
        this.f122131x = x509TrustManagerM;
        if (x509TrustManagerM != null) {
            OnePassLogger.d(f122128f, f122128f, OPAuthnrResultCode.m(" |!"));
        } else {
            OnePassLogger.e(f122128f, f122128f, RSLogger.m("\u00165\u00141\u0007<\u0006\u0004\u0000%\u0001$?1\u001c1\u00155\u0000p\u001b#R>\u0007<\u001e"));
            OnePassLogger.d(f122128f, f122128f, OPAuthnrResultCode.m(" |!"));
            throw new IOException(RSLogger.m("\u0013\u001d%\u001e4\u001cw\u0006p\u001e?\u00134R\bG`K\u0004\u0000%\u0001$?1\u001c1\u00155\u0000"));
        }
    }

    private /* synthetic */ void m(ArrayList<X509Certificate> arrayList, X509TrustManager x509TrustManager) {
        OnePassLogger.d(f122128f, OPAuthnrResultCode.m("$v!F*S&q b1w!"), RSLogger.m("\u0001$\u0013\"\u0006"));
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        int length = acceptedIssuers.length;
        int i7 = 0;
        while (i7 < length) {
            X509Certificate x509Certificate = acceptedIssuers[i7];
            i7++;
            arrayList.add(x509Certificate);
        }
        OnePassLogger.d(f122128f, OPAuthnrResultCode.m("$v!F*S&q b1w!"), RSLogger.m("\u0017>\u0016"));
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        OnePassLogger.d(f122128f, RSLogger.m("3\u001a5\u0011;1<\u001b5\u001c$&\"\u0007#\u00065\u0016"), OPAuthnrResultCode.m("6f$`1"));
        X509TrustManager x509TrustManager = this.f122129r;
        if (x509TrustManager != null) {
            try {
                x509TrustManager.checkClientTrusted(x509CertificateArr, str);
            } catch (CertificateException e7) {
                String strM = RSLogger.m("3\u001a5\u0011;1<\u001b5\u001c$&\"\u0007#\u00065\u0016");
                StringBuilder sbInsert = new StringBuilder().insert(0, OPAuthnrResultCode.m("Q `1{#{&s1w\u0000j&w5f,}+2,ae"));
                sbInsert.append(e7.getMessage());
                OnePassLogger.e(f122128f, strM, sbInsert.toString());
                OnePassLogger.e(f122128f, RSLogger.m("3\u001a5\u0011;1<\u001b5\u001c$&\"\u0007#\u00065\u0016"), OPAuthnrResultCode.m("#s,~ef*2&z q.2)}&s)F7g6f\bs+s\"w7"));
                this.f122131x.checkClientTrusted(x509CertificateArr, str);
            }
        } else {
            this.f122131x.checkClientTrusted(x509CertificateArr, str);
        }
        OnePassLogger.d(f122128f, RSLogger.m("3\u001a5\u0011;1<\u001b5\u001c$&\"\u0007#\u00065\u0016"), OPAuthnrResultCode.m(" |!"));
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        OnePassLogger.d(f122128f, OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!"), RSLogger.m("\u0001$\u0013\"\u0006"));
        if (OPLoggerManager.GetIsWritableLog()) {
            int length = x509CertificateArr.length;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length) {
                X509Certificate x509Certificate = x509CertificateArr[i7];
                String strM = OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!");
                StringBuilder sbInsert = new StringBuilder().insert(0, RSLogger.m("#\u0017\"\u00045\u0000p\u00115\u0000$\u001b6\u001b3\u0013$\u001b?\u001cp\u001b>\u0014?R"));
                sbInsert.append(i8);
                OnePassLogger.i(f122128f, strM, sbInsert.toString());
                i8++;
                String strM2 = OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!");
                StringBuilder sbInsert2 = new StringBuilder().insert(0, RSLogger.m("\u0019\u0001#\u00075\u0000\u0014<p\u001b#R"));
                sbInsert2.append(x509Certificate.getIssuerDN());
                OnePassLogger.i(f122128f, strM2, sbInsert2.toString());
                String strM3 = OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!");
                StringBuilder sbInsert3 = new StringBuilder().insert(0, RSLogger.m("!%\u0010:\u00173\u0006\u0014<p\u001b#R"));
                i7++;
                sbInsert3.append(x509Certificate.getSubjectDN());
                OnePassLogger.i(f122128f, strM3, sbInsert3.toString());
            }
        }
        X509TrustManager x509TrustManager = this.f122129r;
        if (x509TrustManager != null) {
            try {
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
            } catch (CertificateException e7) {
                String strM4 = OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!");
                StringBuilder sbInsert4 = new StringBuilder().insert(0, RSLogger.m("\u0013\u0017\"\u00069\u00149\u00111\u000657(\u00115\u0002$\u001b?\u001cp\u001b#R"));
                sbInsert4.append(e7.getMessage());
                OnePassLogger.e(f122128f, strM4, sbInsert4.toString());
                OnePassLogger.e(f122128f, OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!"), RSLogger.m("\u00141\u001b<R$\u001dp\u00118\u00173\u0019p\u001e?\u00111\u001e\u0004\u0000%\u0001$?1\u001c1\u00155\u0000"));
                this.f122131x.checkServerTrusted(x509CertificateArr, str);
            }
        } else {
            this.f122131x.checkServerTrusted(x509CertificateArr, str);
        }
        OnePassLogger.d(f122128f, OPAuthnrResultCode.m("q-w&y\u0016w7d `\u0011`0a1w!"), RSLogger.m("\u0017>\u0016"));
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] acceptedIssuers;
        OnePassLogger.d(f122128f, RSLogger.m("7\u0017$33\u00115\u0002$\u00174;#\u0001%\u0017\"\u0001"), OPAuthnrResultCode.m("6f$`1"));
        if (this.f122129r != null) {
            OnePassLogger.i(f122128f, RSLogger.m("7\u0017$33\u00115\u0002$\u00174;#\u0001%\u0017\"\u0001"), OPAuthnrResultCode.m("~*q$~ef("));
            acceptedIssuers = this.f122129r.getAcceptedIssuers();
        } else {
            OnePassLogger.i(f122128f, RSLogger.m("7\u0017$33\u00115\u0002$\u00174;#\u0001%\u0017\"\u0001"), OPAuthnrResultCode.m("v t$g)fef("));
            acceptedIssuers = this.f122131x.getAcceptedIssuers();
        }
        OnePassLogger.d(f122128f, RSLogger.m("7\u0017$33\u00115\u0002$\u00174;#\u0001%\u0017\"\u0001"), OPAuthnrResultCode.m(" |!"));
        return acceptedIssuers;
    }

    private /* synthetic */ X509TrustManager m(TrustManagerFactory trustManagerFactory) {
        OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\bG`K\u0004\u0000%\u0001$?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m("6f$`1"));
        for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
            if (trustManager instanceof X509TrustManager) {
                OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\bG`K\u0004\u0000%\u0001$?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m(" |!"));
                return (X509TrustManager) trustManager;
            }
        }
        OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\bG`K\u0004\u0000%\u0001$?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m(" |!"));
        return null;
    }

    private /* synthetic */ X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\u0014\u00176\u0013%\u001e$?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m("6f$`1"));
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\u0014\u00176\u0013%\u001e$?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m(" |!"));
        return m(trustManagerFactory);
    }

    public pat_v() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this(null);
    }

    private /* synthetic */ X509TrustManager m(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\u001c\u001d3\u0013<?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m("6f$`1"));
        if (RaonHttpManager.getCertificationCA() == null) {
            OnePassLogger.e(f122128f, RSLogger.m("\u00155\u0006\u001c\u001d3\u0013<?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m("q$2&w7f,t,q$f,}+2,ae|0~)"));
            OnePassLogger.d(f122128f, RSLogger.m("\u00155\u0006\u001c\u001d3\u0013<?1\u001c1\u00155\u0000"), OPAuthnrResultCode.m(" |!"));
            return null;
        }
        X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(RaonHttpManager.getCertificationCA()));
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null);
        keyStore.setCertificateEntry(RSLogger.m("3\u0013"), x509Certificate);
        trustManagerFactory.init(keyStore);
        OnePassLogger.d(f122128f, OPAuthnrResultCode.m("\"w1^*q$~\bs+s\"w7"), RSLogger.m("\u0017>\u0016"));
        return m(trustManagerFactory);
    }
}
