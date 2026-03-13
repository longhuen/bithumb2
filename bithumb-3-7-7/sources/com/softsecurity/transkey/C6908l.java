package com.softsecurity.transkey;

import android.content.Context;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.google.firebase.database.core.ValidationPath;

/* JADX INFO: renamed from: com.softsecurity.transkey.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6908l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f126643i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f126644j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f126645k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f126646l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f126647m = 6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f126648n = 10;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f126649o = 11;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f126650p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f126651q = "DeviceProperty";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f126652r = 7;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f126653s = "TransKey";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f126654t = 4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f126655u = 9;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f126656v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f126657w = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f126658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f126659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f126660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f126661d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f126662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f126663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f126664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f126665h;

    private /* synthetic */ void d(Context context) {
        try {
            String[] strArrSplit = new String(Build.VERSION.RELEASE).split(com.softsecurity.transkey.util.c.c("}r"));
            if (strArrSplit != null && strArrSplit.length > 0) {
                this.f126661d = Integer.valueOf(strArrSplit[0]).intValue();
            }
        } catch (Exception e7) {
            com.softsecurity.transkey.util.d.c(com.softsecurity.transkey.util.c.c("r\b`\u001fj\bs\u001db\u0019"), e7.getStackTrace().toString());
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService(com.softsecurity.transkey.util.c.c("V5O8N+"))).getDefaultDisplay();
        this.f126658a = defaultDisplay.getWidth();
        this.f126665h = defaultDisplay.getHeight();
        this.f126662e = context.getResources().getConfiguration().orientation == 1;
        this.f126659b = context.getResources().getDisplayMetrics().densityDpi;
        this.f126664g = context.getResources().getDisplayMetrics().scaledDensity;
        this.f126660c = 0;
        int i7 = this.f126658a;
        switch (i7) {
            case 240:
                int i8 = this.f126665h;
                if (i8 == 400) {
                    this.f126660c = 2;
                } else if (i8 == 432) {
                    this.f126660c = 3;
                } else if (i8 == 320) {
                    this.f126660c = 1;
                }
                break;
            case 320:
                int i9 = this.f126665h;
                if (i9 == 480) {
                    this.f126660c = 4;
                } else if (i9 == 240) {
                    this.f126660c = 1;
                }
                break;
            case 400:
                if (this.f126665h == 240) {
                    this.f126660c = 2;
                }
                break;
            case 432:
                if (this.f126665h == 240) {
                    this.f126660c = 3;
                }
                break;
            case 480:
                int i10 = this.f126665h;
                if (i10 == 800) {
                    this.f126660c = 5;
                } else if (i10 == 854) {
                    this.f126660c = 6;
                } else if (i10 == 320) {
                    this.f126660c = 4;
                }
                break;
            case 540:
                if (this.f126665h == 960) {
                    this.f126660c = 7;
                }
                break;
            case 600:
                if (this.f126665h == 1024) {
                    this.f126660c = 8;
                }
                break;
            case 720:
            case ValidationPath.MAX_PATH_LENGTH_BYTES /* 768 */:
            case f102446t:
                int i11 = this.f126665h;
                if (i11 == 480) {
                    this.f126660c = 5;
                } else if (i11 == 1280 || i11 == 1232) {
                    this.f126660c = 9;
                } else if (i11 == 1024) {
                    this.f126660c = 11;
                }
                break;
            case 854:
                if (this.f126665h == 480) {
                    this.f126660c = 6;
                }
                break;
            case 960:
                if (this.f126665h == 540) {
                    this.f126660c = 7;
                }
                break;
            case 1024:
                int i12 = this.f126665h;
                if (i12 == 600) {
                    this.f126660c = 8;
                } else if (i12 == 768) {
                    this.f126660c = 11;
                }
                break;
            case 1280:
                int i13 = this.f126665h;
                if (i13 == 800 || i13 == 752 || i13 == 720) {
                    this.f126660c = 9;
                }
                break;
            default:
                this.f126660c = 0;
                break;
        }
        if (this.f126660c == 0 && (i7 > 1024 || this.f126665h > 1024)) {
            this.f126660c = 10;
        }
        switch (this.f126660c) {
            case 1:
                this.f126663f = "RES 240x320 device(ex. Sony X10...)";
                break;
            case 2:
                this.f126663f = "RES 240x400 device(ex. WQVGA400)";
                break;
            case 3:
                this.f126663f = "RES 240x430 device(ex. WQVGA432)";
                break;
            case 4:
                this.f126663f = "RES 320x480 device(ex. Optimus One...)";
                break;
            case 5:
                this.f126663f = "RES 480x800 device(ex. Galaxy S...)";
                break;
            case 6:
                this.f126663f = "RES 480x854 device(ex. Motoroi...)";
                break;
            case 7:
                this.f126663f = "RES 540x960 device(ex. Atrix...)";
                break;
            case 8:
                this.f126663f = "RES 600x1024 device(ex. Galaxy Tab...)";
                break;
            case 9:
                this.f126663f = "RES 800x1280 device(ex. Motorola Xoom...)";
                break;
            case 10:
            default:
                this.f126663f = "unknown device";
                break;
            case 11:
                this.f126663f = "RES 768x1024 device(ex. Motorola Xoom...)";
                break;
        }
    }

    public int a() {
        return this.f126660c;
    }

    public float b() {
        return this.f126664g;
    }

    public int c() {
        return this.f126658a;
    }

    public boolean e() {
        return this.f126662e;
    }

    public float f() {
        return this.f126659b;
    }

    public int g() {
        return this.f126665h;
    }

    public String h() {
        return this.f126663f;
    }

    public void i(Context context) {
        d(context);
        StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.util.c.c(".D/N0T(H3O|\u001c|"));
        sbInsert.append(this.f126663f);
        com.softsecurity.transkey.util.d.b(f126651q, sbInsert.toString());
        StringBuilder sbInsert2 = new StringBuilder().insert(0, com.softsecurity.transkey.util.c.c(".D/N0T(H3O|\u001c|"));
        sbInsert2.append(this.f126660c);
        com.softsecurity.transkey.util.d.b(f126651q, sbInsert2.toString());
        StringBuilder sbInsert3 = new StringBuilder().insert(0, com.softsecurity.transkey.util.c.c("\fN.U.@5U|\u001c|"));
        sbInsert3.append(this.f126662e);
        com.softsecurity.transkey.util.d.b(f126651q, sbInsert3.toString());
        StringBuilder sbInsert4 = new StringBuilder().insert(0, com.softsecurity.transkey.util.c.c("\u000eD/N0T(H3O|V5E(It"));
        sbInsert4.append(this.f126658a);
        sbInsert4.append(com.softsecurity.transkey.util.c.c("u\u0001s\u00014D5F4Ut"));
        sbInsert4.append(this.f126665h);
        sbInsert4.append(com.softsecurity.transkey.util.c.c("u"));
        com.softsecurity.transkey.util.d.b(f126651q, sbInsert4.toString());
        StringBuilder sbInsert5 = new StringBuilder().insert(0, com.softsecurity.transkey.util.c.c("8D2R5U%e,H|\u001c|"));
        sbInsert5.append(this.f126659b);
        com.softsecurity.transkey.util.d.b(f126651q, sbInsert5.toString());
    }

    public boolean j() {
        return !this.f126662e;
    }
}
