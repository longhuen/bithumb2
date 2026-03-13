package v0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.xshield.dc;
import java.util.List;

/* JADX INFO: renamed from: v0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8252b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f160294a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f160295b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f160296c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f160297d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f160298e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f160299f = "android.lgt.appstore";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f160300g = "com.lguplus.appstore";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f160301h = "com.kt.olleh.storefront";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f160302i = "com.kt.olleh.istore";

    public static int a(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        for (int i7 = 0; i7 < installedPackages.size(); i7++) {
            PackageInfo packageInfo = installedPackages.get(i7);
            if (packageInfo.packageName.equals(dc.m985(-83935340))) {
                return 1;
            }
            if (packageInfo.packageName.equals(dc.m985(-83936220))) {
                return 2;
            }
        }
        return 0;
    }

    public static int b(Context context) {
        Intent intent = new Intent(dc.m996(-61981422));
        intent.addFlags(R4.a.f7193d);
        intent.setData(Uri.parse(dc.m997(-720945635)));
        context.startActivity(intent);
        return 0;
    }

    public static int c(Context context) {
        int iA = a(context);
        if (iA == 0) {
            return -1;
        }
        if (1 != iA) {
            Intent intent = new Intent(dc.m997(-720952579));
            intent.setFlags(R4.a.f7193d);
            intent.setData(Uri.parse(dc.m991(-622104858)));
            context.startActivity(intent);
            return 0;
        }
        Intent intent2 = new Intent();
        intent2.setClassName(dc.m985(-83935340), dc.m997(-720953163));
        intent2.addFlags(R4.a.f7193d);
        intent2.putExtra(dc.m990(1113126473), dc.m998(2052210511));
        context.startActivity(intent2);
        return 0;
    }

    public static int d(Context context) {
        if (!h(context)) {
            return -1;
        }
        Intent intent = new Intent();
        intent.setDataAndType(Uri.parse(dc.m998(2052208855)), dc.m990(1113125209));
        context.startService(intent);
        return 0;
    }

    public static int e(Context context) {
        Intent intent = new Intent(dc.m996(-61981422));
        intent.addFlags(R4.a.f7193d);
        intent.setData(Uri.parse(dc.m991(-622105674)));
        context.startActivity(intent);
        return 0;
    }

    public static int f(Context context) {
        if (!i(context)) {
            return -1;
        }
        Intent intent = new Intent(dc.m996(-61981422));
        intent.addFlags(R4.a.f7193d);
        intent.setData(Uri.parse(dc.m990(1113125865)));
        context.startActivity(intent);
        return 0;
    }

    public static boolean g(Context context, String str) {
        if (str == null) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo(str, 16384);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean h(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        for (int i7 = 0; i7 < installedPackages.size(); i7++) {
            PackageInfo packageInfo = installedPackages.get(i7);
            if (packageInfo.packageName.equals(dc.m990(1113128129)) || packageInfo.packageName.equals(dc.m986(1246626008))) {
                return true;
            }
        }
        return false;
    }

    public static boolean i(Context context) {
        List<ApplicationInfo> installedApplications = context.getPackageManager().getInstalledApplications(0);
        int size = installedApplications.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (installedApplications.get(i7).packageName.indexOf("com.skt.skaf.A000Z00040") != -1) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 16384).enabled;
        } catch (Exception unused) {
            return true;
        }
    }

    public static int k(Context context, String str) throws Exception {
        if (str == null) {
            return -1;
        }
        Intent intent = new Intent(dc.m996(-61981422));
        intent.addFlags(R4.a.f7193d);
        intent.setData(Uri.parse(str));
        context.startActivity(intent);
        return 0;
    }
}
