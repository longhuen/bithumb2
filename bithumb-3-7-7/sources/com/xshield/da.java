package com.xshield;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.h;

/* JADX INFO: loaded from: classes6.dex */
public class da extends Application {
    public static String IIIIIiiIII;
    public static ActivityManager IIIiiiIiIi;
    public static String IIIiiiiIii;
    public static int IIiIIIiIii;
    public static PackageManager IiIIIiiIII;
    public static String iIIIiiIIII;
    public static PackageInfo iIIiIiiIii;
    private static int iIIiiiIIIi;
    public static String iIiIIiiiiI;
    private static int iIiIiIiIII;
    public static Context iiIiiIiIII;
    private static WeakReference<Context> IIiiiIIiii = new WeakReference<>(null);
    public static long IiiiiiiIII = 0;
    public static long iiIIiiIIIi = 0;
    public static int IiiIIiiiII = 0;
    private static String iiIiiiiiiI = null;
    private static String[] IIIiiiiIiI = null;
    private static final Queue<String[]> iIiIIIIiii = new ConcurrentLinkedQueue();
    private static final AtomicBoolean IIIIiIIiII = new AtomicBoolean(false);
    private static String iiiIiiIIiI = null;
    private static String IIiIIiIiiI = null;
    private static String IIiiiIIiII = null;
    private static String IIIiiIiIII = b.iiiIIIiiiI("\b");
    private static String IIIiIiIIii = null;
    private static String iiIiIiIIIi = null;
    private static String iIiiIIiiii = null;
    private static int iIIiIiIIIi = 0;
    private static int iIIIiIiIII = 0;
    private static int iIIIiiIiii = 0;
    private static int IiIIIIiIiI = 0;
    private static int IiiIIiIIIi = 0;
    private static int IiIIIiiIIi = 0;
    private static int IIIiIIIiiI = 0;
    private static volatile int IIIiIIiIIi = 0;
    private static int iIiiiiIiii = 0;
    private static final Handler iIiIIIiIII = new Handler(Looper.getMainLooper());
    private static final Runnable IiIIiiiIIi = new n();
    private static int IIiIIiIIII = 0;
    private static int iiIIiIIiIi = 0;
    private static String iIiIIiiIiI = null;
    private static final Application.ActivityLifecycleCallbacks IIIIiIIIII = new i();

    static native String d(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14);

    static native int o(int i7, int i8);

    static native String p(int i7, int i8);

    static native String q(Context context, int i7, String str);

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        m978(this, context);
        super.attachBaseContext(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        m977();
        super.onCreate();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        unregisterActivityLifecycleCallbacks(IIIIiIIIII);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0237  */
    /* JADX INFO: renamed from: Ǒǎ͓̎, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m978(android.app.Application r24, android.content.Context r25) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xshield.da.m978(android.app.Application, android.content.Context):void");
    }

    /* JADX INFO: renamed from: Ǒǎ͓̎, reason: contains not printable characters */
    public static void m977() {
        Context context;
        if (iiIiiIiIII == null && (context = IIiiiIIiii.get()) != null) {
            iiIiiIiIII = context.getApplicationContext();
            iiiiiiIIiI();
            try {
                if ((IiiiiiiIII & h.f150229p) == h.f150229p) {
                    q(iiIiiIiIII, 11, "");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (StackTraceElement stackTraceElement : new Exception().getStackTrace()) {
                        if (sb.isEmpty()) {
                            sb.append(b.iiiIIIiiiI("\u0003"));
                            sb.append(stackTraceElement.toString());
                        } else {
                            StringBuilder sbInsert = new StringBuilder().insert(0, b.iiiIIIiiiI("\u0003"));
                            sbInsert.append(stackTraceElement.toString());
                            sb.insert(0, sbInsert.toString());
                        }
                    }
                    q(iiIiiIiIII, 11, sb.toString());
                }
            } catch (Throwable unused) {
            }
            iIiIIIiIII.postDelayed(IiIIiiiIIi, 64800000L);
        }
    }

    private static /* synthetic */ void iiiiiiIIiI() {
        try {
            new Thread(new Runnable() { // from class: com.xshield.da$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    da.IiiIIiiIiI();
                }
            }).start();
        } catch (Throwable unused) {
            m983iiiIIIiiiI(51);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x005f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void IiiIIiiIiI() {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xshield.da.IiiIIiiIiI():void");
    }

    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    private static /* synthetic */ String m980iiiIIIiiiI() {
        String installerPackageName;
        StringBuilder sb = new StringBuilder();
        try {
            List<ApplicationInfo> installedApplications = IiIIIiiIII.getInstalledApplications(0);
            int size = installedApplications.size();
            for (int i7 = 0; i7 < size; i7++) {
                if ((installedApplications.get(i7).flags & 1) == 0) {
                    String str = installedApplications.get(i7).packageName;
                    String str2 = installedApplications.get(i7).sourceDir;
                    if (iIiIiIiIII >= 30) {
                        installerPackageName = IiIIIiiIII.getInstallSourceInfo(str).getInstallingPackageName();
                    } else {
                        installerPackageName = IiIIIiiIII.getInstallerPackageName(str);
                    }
                    int i8 = installedApplications.get(i7).uid;
                    if (installerPackageName == null) {
                        installerPackageName = b.iiiIIIiiiI("LWH");
                    }
                    sb.append(b.iiiIIIiiiI("\u0003"));
                    sb.append(str);
                    sb.append(b.iiiIIIiiiI("\u0003"));
                    sb.append(str2);
                    sb.append(b.iiiIIIiiiI("\u0003"));
                    sb.append(i8);
                    sb.append(b.iiiIIIiiiI("\u0003"));
                    sb.append(installerPackageName);
                }
            }
        } catch (Throwable unused) {
            sb.setLength(0);
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    private static /* synthetic */ int iiiIIIiiiI(Context context, String str, String str2) {
        int iIiiIIIiiiI;
        int i7 = 0;
        StringBuilder sbInsert = new StringBuilder().insert(0, str);
        sbInsert.append(b.iiiIIIiiiI("\u0017"));
        sbInsert.append(str2);
        String string = sbInsert.toString();
        File file = new File(string);
        if (!file.exists()) {
            iIiiIIIiiiI = i7;
        } else {
            if (iIiiiiIiii >= 34 && !file.setReadOnly()) {
                return -100;
            }
            LinkedList linkedList = new LinkedList();
            try {
                linkedList.add(new File(string));
                iIiiIIIiiiI = b.iiiIIIiiiI(context, str, linkedList);
            } catch (Throwable unused) {
                i7 = -1;
                iIiiIIIiiiI = i7;
            }
        }
        if (iIiiIIIiiiI >= 0) {
            context.getClassLoader();
        }
        return iIiiIIIiiiI;
    }

    private static /* synthetic */ void iiiIIIiiiI(Context context, String str) {
        try {
            context.getClassLoader().loadClass(str).getMethod(b.iiiIIIiiiI("kK"), ClassLoader.class).invoke(null, context.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: iIIIIIiIii, reason: collision with other method in class */
    private static /* synthetic */ void m979iIIIIIiIii() {
        if (IIiIIiIIII == 0) {
            IIiIIiIIII = -1;
            if (iiIiiIiIII.checkCallingOrSelfPermission(b.iiiIIIiiiI("YZ\\FW]\\\u001aHQJYQGK]WZ\u0016u{w}gkkvqlcwfskk`y`}")) == 0) {
                IIiIIiIIII = 1;
            }
        }
    }

    private static /* synthetic */ void iiiIIIiiiI(ConnectivityManager connectivityManager, Network network) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (network == null || networkCapabilities == null) {
            return;
        }
        if (networkCapabilities.hasTransport(4) || !networkCapabilities.hasCapability(15)) {
            q(iiIiiIiIII, 9, network.toString());
            IIiIIiIIII = -1;
        }
    }

    private static /* synthetic */ void IiIIiIIiiI() {
        if ((iiIIiiIIIi & 32) == 32) {
            try {
                new Thread(new Runnable() { // from class: com.xshield.da$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        da.IiiiIIiiiI();
                    }
                }).start();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void IiiiIIiiiI() {
        m979iIIIIIiIii();
        if (IIiIIiIIII == 1) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) iiIiiIiIII.getSystemService(b.iiiIIIiiiI("WWZVQ[@QBQ@A"));
                if (iIiIiIiIII >= 31) {
                    iiiIIIiiiI(connectivityManager, connectivityManager.getActiveNetwork());
                    return;
                }
                Network[] allNetworks = connectivityManager.getAllNetworks();
                int length = allNetworks.length;
                int i7 = 0;
                while (i7 < length) {
                    Network network = allNetworks[i7];
                    i7++;
                    iiiIIIiiiI(connectivityManager, network);
                }
            } catch (Throwable unused) {
                int i8 = iiIIiIIiIi;
                if (i8 > 8) {
                    IIiIIiIIII = -1;
                }
                iiIIiIIiIi = i8 + 1;
            }
        }
    }

    public static int iiiIIIiiiI(int i7) {
        if (IIiIIIiIii > 0) {
            try {
                Object objInvoke = Class.forName(iiIiiiiiiI).getMethod(b.iiiIIIiiiI("f]GH[VG]"), Integer.TYPE).invoke(null, Integer.valueOf(i7));
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void IiIIIiIiII() {
        if (IIiIIIiIii > 0) {
            try {
                new Thread(new Runnable() { // from class: com.xshield.da$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        da.IiIiIIIIIi();
                    }
                }).start();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void IiIiIIIIIi() {
        try {
            Class<?> cls = Class.forName(iiIiiiiiiI);
            String strIiiIIIiiiI = b.iiiIIIiiiI("{[VZ]WL");
            Class<?> cls2 = Integer.TYPE;
            String str = (String) cls.getMethod(strIiiIIIiiiI, String.class, String.class, String.class, cls2, String.class, cls2, String.class, String.class).invoke(null, iiiIiiIIiI, IIiIIiIiiI, IIiiiIIiII, Integer.valueOf(iIiIiIiIII), IIIiiIiIII, Integer.valueOf(iIIiiiIIIi), IIIiIiIIii, iIiIIiiIiI);
            if (str == null || str.equals(iIiIIiiIiI)) {
                return;
            }
            iIiIIiiIiI = str;
            iiIIiiIIIi = Long.parseLong(str, 16);
            q(iiIiiIiIII, 5, iIiIIiiIiI);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void iiiIIIiiiI(java.lang.String[] r20) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xshield.da.iiiIIIiiiI(java.lang.String[]):void");
    }

    private static /* synthetic */ void iiiIIIiiiI(String str, String str2) {
        StringBuilder sbInsert = new StringBuilder().insert(0, str);
        sbInsert.append(b.iiiIIIiiiI("\u0017"));
        sbInsert.append(str2);
        File file = new File(sbInsert.toString());
        if (file.exists()) {
            return;
        }
        try {
            if (file.mkdirs() && file.setExecutable(true, false)) {
                return;
            }
            m983iiiIIIiiiI(99);
        } catch (Throwable unused) {
        }
    }

    private static /* synthetic */ int iIIIIIiIii() {
        try {
            Intent intentRegisterReceiver = iiIiiIiIII.registerReceiver(null, new IntentFilter(b.iiiIIIiiiI("YZ\\FW]\\\u001aPUJPOUJQ\u0016AKV\u0016U[@Q[V\u001amgzkk`y`}")));
            if (intentRegisterReceiver == null || intentRegisterReceiver.getExtras() == null) {
                return 0;
            }
            return intentRegisterReceiver.getExtras().getBoolean(b.iiiIIIiiiI("[[VZ]WLQ\\")) ? 2 : 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    private static /* synthetic */ String m981iiiIIIiiiI(Context context) {
        String string;
        int i7 = IiiIIiiiII;
        if (i7 >= 90000 && i7 <= 99999) {
            return b.iiiIIIiiiI("]K[TULQ\\]K[TULQ\\");
        }
        try {
            string = Settings.Secure.getString(context.getContentResolver(), b.iiiIIIiiiI("UVPJ[QPg]\\"));
        } catch (Throwable unused) {
            string = null;
        }
        return string == null ? b.iiiIIIiiiI("\u0004\b\u0004\b\u0004\b\u0004\b\u0004\b\u0004\b\u0004\b\u0004\b") : string;
    }

    private static /* synthetic */ int iiiIIIiiiI(Context context) {
        int i7;
        int i8 = IiiIIiiiII;
        int iIIIIIIiIii = 0;
        if (i8 >= 90000 && i8 <= 99999) {
            return 0;
        }
        int i9 = 1;
        try {
            int i10 = Settings.Global.getInt(context.getContentResolver(), b.iiiIIIiiiI("YPZk]ZYVTQ\\"), 0);
            if (i10 <= 0) {
                i9 = i10;
            }
        } catch (Throwable unused) {
        }
        if (iIiIiIiIII >= 30) {
            try {
                i7 = Settings.Global.getInt(context.getContentResolver(), b.iiiIIIiiiI("U\\VgCQRQk]ZYVTQ\\"), 0);
            } catch (Throwable unused2) {
            }
            if (i7 > 0) {
                i7 = 4;
            }
        } else {
            i7 = 0;
        }
        if (iiIiiIiIII != null && i9 != 0) {
            try {
                Intent intentRegisterReceiver = iiIiiIiIII.registerReceiver(null, new IntentFilter(b.iiiIIIiiiI("YZ\\FW]\\\u001aQZLQV@\u0016U[@Q[V\u001azul`}fak{|yz\u007fq|")));
                if (intentRegisterReceiver != null) {
                    iIIIIIIiIii = intentRegisterReceiver.getIntExtra(b.iiiIIIiiiI("HXMS_Q\\"), -1) == 2 ? 2 : iIIIIIiIii();
                }
            } catch (Throwable unused3) {
            }
            i7 = (iIiIiIiIII == 29 && iIIIIIIiIii == 0) ? 4 : i7;
        }
        return i9 + iIIIIIIiIii + i7;
    }

    private static /* synthetic */ void iIIiiIiIIi() {
        int i7;
        if ((iiIIiiIIIi & 2048) == 2048 && (i7 = iIIIiIiIII) == 0) {
            iIIIiIiIII = i7 + 1;
            try {
                new Thread(new Runnable() { // from class: com.xshield.da$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        da.IIIiIiIiii();
                    }
                }).start();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void IIIiIiIiii() {
        try {
            Thread.sleep(512L);
        } catch (Throwable unused) {
        }
        int i7 = 0;
        while (true) {
            if ((i7 <= 3 || iiiIIIiiiI() == 0) && IiIIIiiIIi > 0 && (IIiIIIiIii > 0 || (w.IIIiiiiIii != null && w.IIIiiiiIii.get() != null))) {
                int iIiiIIIiiiI = iiiIIIiiiI(iiIiiIiIII);
                if (iIiiIIIiiiI == 1) {
                    q(iiIiiIiIII, 15, b.iiiIIIiiiI("`{d\u0017}h"));
                } else if (iIiiIIIiiiI > 0) {
                    q(iiIiiIiIII, 15, Integer.toString(iIiiIIIiiiI));
                }
                iIIiIiIIIi = iIiiIIIiiiI;
            }
            if (iIIiIiIIIi == 3) {
                return;
            }
            try {
                TimeUnit.MILLISECONDS.sleep(7000L);
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
            i7++;
        }
    }

    private static /* synthetic */ int iiiIIIiiiI() {
        int i7 = IiiIIiiiII;
        int i8 = 9;
        if (i7 >= 90000 && i7 <= 99999) {
            return 9;
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = IIIiiiIiIi.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                i8 = 0;
            } else {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (it.hasNext()) {
                    if (iIiIIiiiiI.equals(it.next().processName)) {
                        if (IiIIIiiIIi > 0) {
                            try {
                                iIiiIIiiii = dc.iiIiiIiIII;
                            } catch (Throwable unused) {
                            }
                        }
                        i8 = 0;
                    }
                }
            }
            if (i8 == 0) {
                IIIiIIIiiI++;
            }
            if (IiIIIiiIIi > 0 && w.IIIiiiiIii != null && w.IIIiiiiIii.get() != null) {
                if (iIiiIIiiii == null) {
                    try {
                        iIiiIIiiii = dc.iiIiiIiIII;
                    } catch (Throwable unused2) {
                    }
                }
                if (i8 > 0 && IIIiIIIiiI == 0) {
                    return 0;
                }
            }
            return i8;
        } catch (Throwable unused3) {
            IiiIIiiiII = 99999;
            return 9;
        }
    }

    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    private static /* synthetic */ void m982iiiIIIiiiI() {
        Context context = IIiiiIIiii.get();
        if (context == null) {
            return;
        }
        StringBuilder sbInsert = new StringBuilder().insert(0, b.iiiIIIiiiI("DYWSU_Q\u0002"));
        sbInsert.append(iIiIIiiiiI);
        context.startActivity(new Intent(b.iiiIIIiiiI("UVPJ[QP\u0016]V@]ZL\u001aYWL]WZ\u0016p}x}`}"), Uri.parse(sbInsert.toString())).setFlags(872415232));
    }

    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    private static /* synthetic */ void m983iiiIIIiiiI(int i7) {
        if (iiiIIIiiiI() == 0 && i7 < 0) {
            String strIiiIIIiiiI = b.iiiIIIiiiI("uVPJ[QPjAV@QY]");
            StringBuilder sbInsert = new StringBuilder().insert(0, b.iiiIIIiiiI("bu\u0014]LQ@QZ_\u0014O]L\\\u0018F]GMXL\u0014[[\\Q\u0018"));
            sbInsert.append(iIiIIiiiiI);
            sbInsert.append(b.iiiIIIiiiI("\u0018WTQYZMD\u0014\u0014]LQ@\u0018WWP]\u0014QG\u0018"));
            sbInsert.append(i7);
            sbInsert.append(b.iiiIIIiiiI("\u0016"));
            Log.w(strIiiIIIiiiI, sbInsert.toString());
            m982iiiIIIiiiI();
        }
        System.exit(0);
        try {
            Process.killProcess(Process.myPid());
        } catch (Throwable unused) {
        }
        StringBuilder sbInsert2 = new StringBuilder().insert(0, b.iiiIIIiiiI("2bu\u0014]LQ@QZ_\u0014O]L\\\u0018F]GMXL\u0014[[\\Q\u0018"));
        sbInsert2.append(i7);
        sbInsert2.append(b.iiiIIIiiiI("\u0018\u0018WTQYZMD\u0018Q@W]DL]WZ\u0016"));
        throw new NullPointerException(sbInsert2.toString());
    }

    public static int _o(int i7, int i8) {
        return o(i7 ^ IiIIIIiIiI, i8);
    }

    public static String _p(int i7, int i8) {
        if (i8 < 4) {
            i7 ^= IiIIIIiIiI;
        }
        return p(i7, i8);
    }

    public static void iiiIIIiiiI(int i7, String str) {
        try {
            q(iiIiiIiIII, i7, str);
        } catch (Throwable unused) {
        }
        if (i7 == 18) {
            if (iIIIiiIiii == 0) {
                iIIiiIiIIi();
            }
            iIIIiiIiii++;
        }
    }

    public static void cc(int i7, String str) {
        if (i7 == 1) {
            try {
                q(iiIiiIiIII, 21, str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void IiIIIIiIIi() {
        q(iiIiiIiIII, 56, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void IiiIIIIIII() {
        q(iiIiiIiIII, 57, "");
    }
}
