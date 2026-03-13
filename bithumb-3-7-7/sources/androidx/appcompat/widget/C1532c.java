package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1532c extends DataSetObservable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Object f9584A = new Object();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Map<String, C1532c> f9585B = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final boolean f9586n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f9587o = "c";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f9588p = "historical-records";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f9589q = "historical-record";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f9590r = "activity";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f9591s = "time";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f9592t = "weight";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f9593u = "activity_choser_model_history.xml";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f9594v = 50;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f9595w = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f9596x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f9597y = ".xml";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f9598z = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Context f9602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f9603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f9604f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f9611m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9599a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f9600b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<e> f9601c = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC0077c f9605g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9606h = 50;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f9607i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9608j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9609k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9610l = false;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    public interface a {
        void setActivityChooserModel(C1532c c1532c);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResolveInfo f9612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f9613b;

        public b(ResolveInfo resolveInfo) {
            this.f9612a = resolveInfo;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Float.floatToIntBits(bVar.f9613b) - Float.floatToIntBits(this.f9613b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && b.class == obj.getClass() && Float.floatToIntBits(this.f9613b) == Float.floatToIntBits(((b) obj).f9613b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f9613b) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.f9612a.toString() + "; weight:" + new BigDecimal(this.f9613b) + "]";
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public interface InterfaceC0077c {
        void a(Intent intent, List<b> list, List<e> list2);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    private static final class d implements InterfaceC0077c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final float f9614b = 0.95f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<ComponentName, b> f9615a = new HashMap();

        d() {
        }

        @Override // androidx.appcompat.widget.C1532c.InterfaceC0077c
        public void a(Intent intent, List<b> list, List<e> list2) {
            Map<ComponentName, b> map = this.f9615a;
            map.clear();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                b bVar = list.get(i7);
                bVar.f9613b = 0.0f;
                ActivityInfo activityInfo = bVar.f9612a.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), bVar);
            }
            float f7 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                e eVar = list2.get(size2);
                b bVar2 = map.get(eVar.f9616a);
                if (bVar2 != null) {
                    bVar2.f9613b += eVar.f9618c * f7;
                    f7 *= f9614b;
                }
            }
            Collections.sort(list);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f9616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f9618c;

        public e(String str, long j7, float f7) {
            this(ComponentName.unflattenFromString(str), j7, f7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            ComponentName componentName = this.f9616a;
            if (componentName == null) {
                if (eVar.f9616a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.f9616a)) {
                return false;
            }
            return this.f9617b == eVar.f9617b && Float.floatToIntBits(this.f9618c) == Float.floatToIntBits(eVar.f9618c);
        }

        public int hashCode() {
            ComponentName componentName = this.f9616a;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j7 = this.f9617b;
            return ((((iHashCode + 31) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + Float.floatToIntBits(this.f9618c);
        }

        public String toString() {
            return "[; activity:" + this.f9616a + "; time:" + this.f9617b + "; weight:" + new BigDecimal(this.f9618c) + "]";
        }

        public e(ComponentName componentName, long j7, float f7) {
            this.f9616a = componentName;
            this.f9617b = j7;
            this.f9618c = f7;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    public interface f {
        boolean a(C1532c c1532c, Intent intent);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$g */
    private final class g extends AsyncTask<Object, Void, Void> {
        g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Void doInBackground(java.lang.Object... r15) {
            /*
                Method dump skipped, instruction units count: 248
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C1532c.g.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }

    private C1532c(Context context, String str) {
        this.f9602d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(f9597y)) {
            this.f9603e = str;
            return;
        }
        this.f9603e = str + f9597y;
    }

    private boolean a(e eVar) {
        boolean zAdd = this.f9601c.add(eVar);
        if (zAdd) {
            this.f9609k = true;
            n();
            m();
            v();
            notifyChanged();
        }
        return zAdd;
    }

    private void c() {
        boolean zL = l() | o();
        n();
        if (zL) {
            v();
            notifyChanged();
        }
    }

    public static C1532c d(Context context, String str) {
        C1532c c1532c;
        synchronized (f9584A) {
            try {
                Map<String, C1532c> map = f9585B;
                c1532c = map.get(str);
                if (c1532c == null) {
                    c1532c = new C1532c(context, str);
                    map.put(str, c1532c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1532c;
    }

    private boolean l() {
        if (!this.f9610l || this.f9604f == null) {
            return false;
        }
        this.f9610l = false;
        this.f9600b.clear();
        List<ResolveInfo> listQueryIntentActivities = this.f9602d.getPackageManager().queryIntentActivities(this.f9604f, 0);
        int size = listQueryIntentActivities.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f9600b.add(new b(listQueryIntentActivities.get(i7)));
        }
        return true;
    }

    private void m() {
        if (!this.f9608j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f9609k) {
            this.f9609k = false;
            if (TextUtils.isEmpty(this.f9603e)) {
                return;
            }
            new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f9601c), this.f9603e);
        }
    }

    private void n() {
        int size = this.f9601c.size() - this.f9606h;
        if (size <= 0) {
            return;
        }
        this.f9609k = true;
        for (int i7 = 0; i7 < size; i7++) {
            this.f9601c.remove(0);
        }
    }

    private boolean o() {
        if (!this.f9607i || !this.f9609k || TextUtils.isEmpty(this.f9603e)) {
            return false;
        }
        this.f9607i = false;
        this.f9608j = true;
        p();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void p() {
        /*
            r10 = this;
            java.lang.String r0 = "Error reading historical recrod file: "
            android.content.Context r1 = r10.f9602d     // Catch: java.io.FileNotFoundException -> Lc5
            java.lang.String r2 = r10.f9603e     // Catch: java.io.FileNotFoundException -> Lc5
            java.io.FileInputStream r1 = r1.openFileInput(r2)     // Catch: java.io.FileNotFoundException -> Lc5
            org.xmlpull.v1.XmlPullParser r2 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            java.lang.String r3 = "UTF-8"
            r2.setInput(r1, r3)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            r3 = 0
        L14:
            r4 = 1
            if (r3 == r4) goto L27
            r5 = 2
            if (r3 == r5) goto L27
            int r3 = r2.next()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            goto L14
        L1f:
            r0 = move-exception
            goto Lbf
        L22:
            r2 = move-exception
            goto L8c
        L24:
            r2 = move-exception
            goto La5
        L27:
            java.lang.String r3 = "historical-records"
            java.lang.String r5 = r2.getName()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            boolean r3 = r3.equals(r5)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            if (r3 == 0) goto L84
            java.util.List<androidx.appcompat.widget.c$e> r3 = r10.f9601c     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            r3.clear()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
        L38:
            int r5 = r2.next()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            if (r5 != r4) goto L45
            if (r1 == 0) goto Lbe
        L40:
            r1.close()     // Catch: java.io.IOException -> Lbe
            goto Lbe
        L45:
            r6 = 3
            if (r5 == r6) goto L38
            r6 = 4
            if (r5 != r6) goto L4c
            goto L38
        L4c:
            java.lang.String r5 = r2.getName()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            java.lang.String r6 = "historical-record"
            boolean r5 = r6.equals(r5)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            if (r5 == 0) goto L7c
            java.lang.String r5 = "activity"
            r6 = 0
            java.lang.String r5 = r2.getAttributeValue(r6, r5)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            java.lang.String r7 = "time"
            java.lang.String r7 = r2.getAttributeValue(r6, r7)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            long r7 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            java.lang.String r9 = "weight"
            java.lang.String r6 = r2.getAttributeValue(r6, r9)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            float r6 = java.lang.Float.parseFloat(r6)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            androidx.appcompat.widget.c$e r9 = new androidx.appcompat.widget.c$e     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            r9.<init>(r5, r7, r6)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            r3.add(r9)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            goto L38
        L7c:
            org.xmlpull.v1.XmlPullParserException r2 = new org.xmlpull.v1.XmlPullParserException     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            java.lang.String r3 = "Share records file not well-formed."
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            throw r2     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
        L84:
            org.xmlpull.v1.XmlPullParserException r2 = new org.xmlpull.v1.XmlPullParserException     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            java.lang.String r3 = "Share records file does not start with historical-records tag."
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
            throw r2     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22 org.xmlpull.v1.XmlPullParserException -> L24
        L8c:
            java.lang.String r3 = androidx.appcompat.widget.C1532c.f9587o     // Catch: java.lang.Throwable -> L1f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1f
            r4.<init>()     // Catch: java.lang.Throwable -> L1f
            r4.append(r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = r10.f9603e     // Catch: java.lang.Throwable -> L1f
            r4.append(r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L1f
            android.util.Log.e(r3, r0, r2)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto Lbe
            goto L40
        La5:
            java.lang.String r3 = androidx.appcompat.widget.C1532c.f9587o     // Catch: java.lang.Throwable -> L1f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1f
            r4.<init>()     // Catch: java.lang.Throwable -> L1f
            r4.append(r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = r10.f9603e     // Catch: java.lang.Throwable -> L1f
            r4.append(r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L1f
            android.util.Log.e(r3, r0, r2)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto Lbe
            goto L40
        Lbe:
            return
        Lbf:
            if (r1 == 0) goto Lc4
            r1.close()     // Catch: java.io.IOException -> Lc4
        Lc4:
            throw r0
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C1532c.p():void");
    }

    private boolean v() {
        if (this.f9605g == null || this.f9604f == null || this.f9600b.isEmpty() || this.f9601c.isEmpty()) {
            return false;
        }
        this.f9605g.a(this.f9604f, this.f9600b, Collections.unmodifiableList(this.f9601c));
        return true;
    }

    public Intent b(int i7) {
        synchronized (this.f9599a) {
            try {
                if (this.f9604f == null) {
                    return null;
                }
                c();
                ActivityInfo activityInfo = this.f9600b.get(i7).f9612a.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f9604f);
                intent.setComponent(componentName);
                if (this.f9611m != null) {
                    if (this.f9611m.a(this, new Intent(intent))) {
                        return null;
                    }
                }
                a(new e(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo e(int i7) {
        ResolveInfo resolveInfo;
        synchronized (this.f9599a) {
            c();
            resolveInfo = this.f9600b.get(i7).f9612a;
        }
        return resolveInfo;
    }

    public int f() {
        int size;
        synchronized (this.f9599a) {
            c();
            size = this.f9600b.size();
        }
        return size;
    }

    public int g(ResolveInfo resolveInfo) {
        synchronized (this.f9599a) {
            try {
                c();
                List<b> list = this.f9600b;
                int size = list.size();
                for (int i7 = 0; i7 < size; i7++) {
                    if (list.get(i7).f9612a == resolveInfo) {
                        return i7;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo h() {
        synchronized (this.f9599a) {
            try {
                c();
                if (this.f9600b.isEmpty()) {
                    return null;
                }
                return this.f9600b.get(0).f9612a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int i() {
        int i7;
        synchronized (this.f9599a) {
            i7 = this.f9606h;
        }
        return i7;
    }

    public int j() {
        int size;
        synchronized (this.f9599a) {
            c();
            size = this.f9601c.size();
        }
        return size;
    }

    public Intent k() {
        Intent intent;
        synchronized (this.f9599a) {
            intent = this.f9604f;
        }
        return intent;
    }

    public void q(InterfaceC0077c interfaceC0077c) {
        synchronized (this.f9599a) {
            try {
                if (this.f9605g == interfaceC0077c) {
                    return;
                }
                this.f9605g = interfaceC0077c;
                if (v()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i7) {
        synchronized (this.f9599a) {
            try {
                c();
                b bVar = this.f9600b.get(i7);
                b bVar2 = this.f9600b.get(0);
                float f7 = bVar2 != null ? (bVar2.f9613b - bVar.f9613b) + 5.0f : 1.0f;
                ActivityInfo activityInfo = bVar.f9612a.activityInfo;
                a(new e(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f7));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(int i7) {
        synchronized (this.f9599a) {
            try {
                if (this.f9606h == i7) {
                    return;
                }
                this.f9606h = i7;
                n();
                if (v()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(Intent intent) {
        synchronized (this.f9599a) {
            try {
                if (this.f9604f == intent) {
                    return;
                }
                this.f9604f = intent;
                this.f9610l = true;
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(f fVar) {
        synchronized (this.f9599a) {
            this.f9611m = fVar;
        }
    }
}
