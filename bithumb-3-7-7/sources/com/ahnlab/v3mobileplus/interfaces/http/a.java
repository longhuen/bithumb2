package com.ahnlab.v3mobileplus.interfaces.http;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f33399d = "GET";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f33400e = "User-agent";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f33401f = "Cookie";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f33402g = "AhnLabPlusDownloadManager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f33403h = "DQAAA...BLAHBLAHBLAHYOURTOKENHERE";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f33404i = "ANDROID=DQAAA...BLAHBLAHBLAHYOURTOKENHERE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpURLConnection f33405a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f33406b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private URL f33407c = null;

    public InputStream a() {
        if (this.f33406b != null) {
            this.f33406b = null;
        }
        try {
            this.f33405a.connect();
            int responseCode = this.f33405a.getResponseCode();
            if (responseCode >= 200 && responseCode < 300) {
                InputStream inputStream = this.f33405a.getInputStream();
                this.f33406b = inputStream;
                return inputStream;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public int b(String str, int i7) {
        try {
            this.f33407c = null;
            URL url = new URL(str);
            this.f33407c = url;
            this.f33405a = null;
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            this.f33405a = httpURLConnection;
            httpURLConnection.setRequestMethod("GET");
            this.f33405a.setRequestProperty(f33400e, f33402g);
            this.f33405a.setRequestProperty(f33401f, f33404i);
            this.f33405a.setConnectTimeout(i7);
            this.f33405a.setReadTimeout(i7);
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }
}
