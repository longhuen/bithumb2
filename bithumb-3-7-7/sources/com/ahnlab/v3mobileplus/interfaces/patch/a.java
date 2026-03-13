package com.ahnlab.v3mobileplus.interfaces.patch;

import android.content.Context;
import com.ahnlab.v3mobileplus.interfaces.n;
import com.ahnlab.v3mobileplus.interfaces.o;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f33601e = "\\.";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f33602f = "Build";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f33603g = "BuildNumber";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f33604h = "com.ahnlab.v3mobileplus";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f33605i = "http://webclinic.ahnlab.com/v3mobileplus/BldInfo.ini";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f33606j = 20000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33607a = 20000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0279a f33608b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<n> f33609c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<o> f33610d = null;

    /* JADX INFO: renamed from: com.ahnlab.v3mobileplus.interfaces.patch.a$a, reason: collision with other inner class name */
    class C0279a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f33611a;

        C0279a(Context context) {
            this.f33611a = context;
        }

        private int a() {
            try {
                return this.f33611a.getPackageManager().getPackageInfo(a.f33604h, 128).versionCode;
            } catch (Exception unused) {
                return 0;
            }
        }

        private int b() {
            InputStream inputStreamA;
            try {
                com.ahnlab.v3mobileplus.interfaces.http.a aVar = new com.ahnlab.v3mobileplus.interfaces.http.a();
                if (aVar.b(a.f33605i, a.this.f33607a) < 0 || (inputStreamA = aVar.a()) == null) {
                    return 0;
                }
                com.ahnlab.v3mobileplus.interfaces.parser.b bVar = new com.ahnlab.v3mobileplus.interfaces.parser.b();
                bVar.f(inputStreamA);
                String strE = bVar.e(a.f33602f, a.f33603g);
                return Integer.valueOf(((strE == null || strE.length() <= 0) ? null : strE.split(a.f33601e))[3]).intValue();
            } catch (Exception unused) {
                return 0;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                boolean z7 = b() > a();
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                a.this.e(z7);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z7) {
        ArrayList<n> arrayList = this.f33609c;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<n> it = this.f33609c.iterator();
            while (it.hasNext()) {
                it.next().a(z7);
            }
        }
        ArrayList<o> arrayList2 = this.f33610d;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        Iterator<o> it2 = this.f33610d.iterator();
        while (it2.hasNext()) {
            it2.next().a(z7);
        }
    }

    public void c(Context context, ArrayList<n> arrayList) {
        this.f33609c = arrayList;
        C0279a c0279a = new C0279a(context);
        this.f33608b = c0279a;
        c0279a.start();
    }

    public void d(Context context, ArrayList<o> arrayList) {
        this.f33610d = arrayList;
        C0279a c0279a = new C0279a(context);
        this.f33608b = c0279a;
        c0279a.start();
    }

    public void f(int i7) {
        this.f33607a = i7;
    }

    public void g() {
        C0279a c0279a = this.f33608b;
        if (c0279a == null || !c0279a.isAlive()) {
            return;
        }
        this.f33608b.interrupt();
        e(false);
    }
}
