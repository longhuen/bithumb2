package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1hSDK {
    private final int AFAdRevenueData;

    public AFd1hSDK(int i7) {
        this.AFAdRevenueData = i7;
    }

    @NonNull
    private static String getMediationNetwork(HttpURLConnection httpURLConnection) throws Throwable {
        BufferedReader bufferedReader;
        InputStream errorStream;
        InputStreamReader inputStreamReader = null;
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (Exception e7) {
                errorStream = httpURLConnection.getErrorStream();
                AFLogger.INSTANCE.e(AFh1ySDK.HTTP_CLIENT, e7.getMessage() != null ? e7.getMessage() : "", e7, false, false, false, false);
            }
            if (errorStream == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            InputStreamReader inputStreamReader2 = new InputStreamReader(errorStream, Charset.defaultCharset());
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                boolean z7 = true;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            String string = sb.toString();
                            inputStreamReader2.close();
                            bufferedReader2.close();
                            return string;
                        }
                        if (!z7) {
                            sb.append('\n');
                        }
                        sb.append(line);
                        z7 = false;
                    } catch (Throwable th) {
                        inputStreamReader = inputStreamReader2;
                        bufferedReader = bufferedReader2;
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
                inputStreamReader = inputStreamReader2;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        if (inputStreamReader != null) {
            inputStreamReader.close();
        }
        if (bufferedReader != null) {
            bufferedReader.close();
        }
        throw th;
    }

    public final AFe1zSDK<String> AFAdRevenueData(AFd1aSDK aFd1aSDK) throws IOException {
        HttpURLConnection httpURLConnection;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] revenue = aFd1aSDK.getRevenue();
            StringBuilder sb = new StringBuilder();
            sb.append(aFd1aSDK.getMediationNetwork);
            sb.append(":");
            sb.append(aFd1aSDK.getCurrencyIso4217Code);
            StringBuilder sb2 = new StringBuilder(sb.toString());
            byte[] revenue2 = aFd1aSDK.getRevenue();
            if (aFd1aSDK.getCurrencyIso4217Code() && revenue2 != null) {
                try {
                    String str = aFd1aSDK.getMediationNetwork() ? "<encrypted>" : new String(revenue2, Charset.defaultCharset());
                    sb2.append("\n payload: ");
                    sb2.append(str);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = null;
                    try {
                        AFd1eSDK aFd1eSDK = new AFd1eSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilder sb3 = new StringBuilder("error: ");
                        sb3.append(th);
                        sb3.append("\n took ");
                        sb3.append(aFd1eSDK.getRevenue);
                        sb3.append("ms");
                        String string = sb3.toString();
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFh1ySDK aFh1ySDK = AFh1ySDK.HTTP_CLIENT;
                        StringBuilder sb4 = new StringBuilder("[");
                        sb4.append(aFd1aSDK.hashCode());
                        sb4.append("] ");
                        sb4.append(string);
                        aFLogger.e(aFh1ySDK, sb4.toString(), th, false, false, false);
                        throw new HttpException(th, aFd1eSDK);
                    } catch (Throwable th2) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th2;
                    }
                }
            }
            for (Map.Entry<String, String> entry : aFd1aSDK.getRevenue.entrySet()) {
                sb2.append("\n ");
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
            }
            StringBuilder sb5 = new StringBuilder("[");
            sb5.append(aFd1aSDK.hashCode());
            sb5.append("] ");
            sb5.append((Object) sb2);
            AFLogger.INSTANCE.d(AFh1ySDK.HTTP_CLIENT, sb5.toString());
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(aFd1aSDK.getCurrencyIso4217Code).openConnection()));
            try {
                httpURLConnection2.setRequestMethod(aFd1aSDK.getMediationNetwork);
                if (aFd1aSDK.AFAdRevenueData()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aFd1aSDK.component3()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                try {
                    int i7 = this.AFAdRevenueData;
                    int i8 = aFd1aSDK.component3;
                    if (i8 != -1) {
                        i7 = i8;
                    }
                    httpURLConnection2.setConnectTimeout(i7);
                    httpURLConnection2.setReadTimeout(i7);
                    httpURLConnection2.addRequestProperty("Content-Type", aFd1aSDK.getMediationNetwork() ? "application/octet-stream" : com.posicube.reader.d.f118750o);
                    for (Map.Entry<String, String> entry2 : aFd1aSDK.getRevenue.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    if (revenue != null) {
                        httpURLConnection2.setDoOutput(true);
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(revenue.length);
                        httpURLConnection2.setRequestProperty("Content-Length", sb6.toString());
                        try {
                            bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                        try {
                            bufferedOutputStream2.write(revenue);
                            bufferedOutputStream2.close();
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            throw th;
                        }
                    }
                    boolean z7 = httpURLConnection2.getResponseCode() / 100 == 2;
                    String mediationNetwork = aFd1aSDK.getMonetizationNetwork() ? getMediationNetwork(httpURLConnection2) : "";
                    AFd1eSDK aFd1eSDK2 = new AFd1eSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilder sb7 = new StringBuilder("response code:");
                    sb7.append(httpURLConnection2.getResponseCode());
                    sb7.append(" ");
                    sb7.append(httpURLConnection2.getResponseMessage());
                    sb7.append("\n body:");
                    sb7.append(mediationNetwork);
                    sb7.append("\n took ");
                    sb7.append(aFd1eSDK2.getRevenue);
                    sb7.append("ms");
                    String string2 = sb7.toString();
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFh1ySDK aFh1ySDK2 = AFh1ySDK.HTTP_CLIENT;
                    StringBuilder sb8 = new StringBuilder("[");
                    sb8.append(aFd1aSDK.hashCode());
                    sb8.append("] ");
                    sb8.append(string2);
                    aFLogger2.d(aFh1ySDK2, sb8.toString());
                    HashMap map = new HashMap(httpURLConnection2.getHeaderFields());
                    map.remove(null);
                    AFe1zSDK<String> aFe1zSDK = new AFe1zSDK<>(mediationNetwork, httpURLConnection2.getResponseCode(), z7, map, aFd1eSDK2);
                    httpURLConnection2.disconnect();
                    return aFe1zSDK;
                } catch (Throwable th5) {
                    th = th5;
                    httpURLConnection = httpURLConnection2;
                    AFd1eSDK aFd1eSDK3 = new AFd1eSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilder sb32 = new StringBuilder("error: ");
                    sb32.append(th);
                    sb32.append("\n took ");
                    sb32.append(aFd1eSDK3.getRevenue);
                    sb32.append("ms");
                    String string3 = sb32.toString();
                    AFLogger aFLogger3 = AFLogger.INSTANCE;
                    AFh1ySDK aFh1ySDK3 = AFh1ySDK.HTTP_CLIENT;
                    StringBuilder sb42 = new StringBuilder("[");
                    sb42.append(aFd1aSDK.hashCode());
                    sb42.append("] ");
                    sb42.append(string3);
                    aFLogger3.e(aFh1ySDK3, sb42.toString(), th, false, false, false);
                    throw new HttpException(th, aFd1eSDK3);
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
        }
    }
}
