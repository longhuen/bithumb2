package com.ahnlab.v3mobileplus.interfaces.http;

import com.bithumb.bithumbchart.indicator.upper.d;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33408a = "https://qaverify.tds.ahnlab.com/verify.jsp?token=";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33409b = FirebasePerformance.HttpMethod.GET;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33410c = d.f43678j;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f33411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC0275b f33412b;

        a(String str, InterfaceC0275b interfaceC0275b) {
            this.f33411a = str;
            this.f33412b = interfaceC0275b;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL("https://qaverify.tds.ahnlab.com/verify.jsp?token=" + b.this.b(this.f33411a)).openConnection()));
                httpsURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.GET);
                httpsURLConnection.setConnectTimeout(d.f43678j);
                httpsURLConnection.setReadTimeout(d.f43678j);
                if (httpsURLConnection.getResponseCode() != 200) {
                    this.f33412b.a("");
                    return;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        httpsURLConnection.disconnect();
                        this.f33412b.a(sb.toString());
                        return;
                    }
                    sb.append(line);
                }
            } catch (Exception unused) {
                this.f33412b.a("");
            }
        }
    }

    /* JADX INFO: renamed from: com.ahnlab.v3mobileplus.interfaces.http.b$b, reason: collision with other inner class name */
    public interface InterfaceC0275b {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20").replaceAll("\\%21", "!").replaceAll("\\%27", "'").replaceAll("\\%28", "(").replaceAll("\\%29", ")").replaceAll("\\%7E", "~");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public void c(String str, InterfaceC0275b interfaceC0275b) {
        new Thread(new a(str, interfaceC0275b)).start();
    }
}
