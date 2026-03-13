package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f12045A = 7;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f12046B = 8;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static int f12047C = 1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static int f12048D = 1;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static int f12049E = 1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static int f12050F = 1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static int f12051G = 1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    static final int f12052H = 9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final boolean f12053r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f12054s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f12055t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f12056u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f12057v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f12058w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f12059x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f12060y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f12061z = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f12069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f12070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b f12071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    androidx.constraintlayout.core.b[] f12072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f12075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f12076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f12077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<androidx.constraintlayout.core.b> f12078q;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12079a;

        static {
            int[] iArr = new int[b.values().length];
            f12079a = iArr;
            try {
                iArr[b.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12079a[b.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12079a[b.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12079a[b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12079a[b.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(String str, b bVar) {
        this.f12064c = -1;
        this.f12065d = -1;
        this.f12066e = 0;
        this.f12068g = false;
        this.f12069h = new float[9];
        this.f12070i = new float[9];
        this.f12072k = new androidx.constraintlayout.core.b[16];
        this.f12073l = 0;
        this.f12074m = 0;
        this.f12075n = false;
        this.f12076o = -1;
        this.f12077p = 0.0f;
        this.f12078q = null;
        this.f12063b = str;
        this.f12071j = bVar;
    }

    private static String e(b bVar, String str) {
        if (str != null) {
            return str + f12048D;
        }
        int i7 = a.f12079a[bVar.ordinal()];
        if (i7 == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("U");
            int i8 = f12049E + 1;
            f12049E = i8;
            sb.append(i8);
            return sb.toString();
        }
        if (i7 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("C");
            int i9 = f12050F + 1;
            f12050F = i9;
            sb2.append(i9);
            return sb2.toString();
        }
        if (i7 == 3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("S");
            int i10 = f12047C + 1;
            f12047C = i10;
            sb3.append(i10);
            return sb3.toString();
        }
        if (i7 == 4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(com.ahnlab.v3mobileplus.secureview.e.f33751a);
            int i11 = f12048D + 1;
            f12048D = i11;
            sb4.append(i11);
            return sb4.toString();
        }
        if (i7 != 5) {
            throw new AssertionError(bVar.name());
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("V");
        int i12 = f12051G + 1;
        f12051G = i12;
        sb5.append(i12);
        return sb5.toString();
    }

    static void f() {
        f12048D++;
    }

    public final void a(androidx.constraintlayout.core.b bVar) {
        int i7 = 0;
        while (true) {
            int i8 = this.f12073l;
            if (i7 >= i8) {
                androidx.constraintlayout.core.b[] bVarArr = this.f12072k;
                if (i8 >= bVarArr.length) {
                    this.f12072k = (androidx.constraintlayout.core.b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                androidx.constraintlayout.core.b[] bVarArr2 = this.f12072k;
                int i9 = this.f12073l;
                bVarArr2[i9] = bVar;
                this.f12073l = i9 + 1;
                return;
            }
            if (this.f12072k[i7] == bVar) {
                return;
            } else {
                i7++;
            }
        }
    }

    void b() {
        for (int i7 = 0; i7 < 9; i7++) {
            this.f12069h[i7] = 0.0f;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f12064c - iVar.f12064c;
    }

    public String d() {
        return this.f12063b;
    }

    public final void g(androidx.constraintlayout.core.b bVar) {
        int i7 = this.f12073l;
        int i8 = 0;
        while (i8 < i7) {
            if (this.f12072k[i8] == bVar) {
                while (i8 < i7 - 1) {
                    androidx.constraintlayout.core.b[] bVarArr = this.f12072k;
                    int i9 = i8 + 1;
                    bVarArr[i8] = bVarArr[i9];
                    i8 = i9;
                }
                this.f12073l--;
                return;
            }
            i8++;
        }
    }

    public void h() {
        this.f12063b = null;
        this.f12071j = b.UNKNOWN;
        this.f12066e = 0;
        this.f12064c = -1;
        this.f12065d = -1;
        this.f12067f = 0.0f;
        this.f12068g = false;
        this.f12075n = false;
        this.f12076o = -1;
        this.f12077p = 0.0f;
        int i7 = this.f12073l;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f12072k[i8] = null;
        }
        this.f12073l = 0;
        this.f12074m = 0;
        this.f12062a = false;
        Arrays.fill(this.f12070i, 0.0f);
    }

    public void i(e eVar, float f7) {
        this.f12067f = f7;
        this.f12068g = true;
        this.f12075n = false;
        this.f12076o = -1;
        this.f12077p = 0.0f;
        int i7 = this.f12073l;
        this.f12065d = -1;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f12072k[i8].a(eVar, this, false);
        }
        this.f12073l = 0;
    }

    public void k(String str) {
        this.f12063b = str;
    }

    public void m(e eVar, i iVar, float f7) {
        this.f12075n = true;
        this.f12076o = iVar.f12064c;
        this.f12077p = f7;
        int i7 = this.f12073l;
        this.f12065d = -1;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f12072k[i8].G(eVar, this, false);
        }
        this.f12073l = 0;
        eVar.z();
    }

    public void n(b bVar, String str) {
        this.f12071j = bVar;
    }

    String s() {
        String str = this + "[";
        boolean z7 = false;
        boolean z8 = true;
        for (int i7 = 0; i7 < this.f12069h.length; i7++) {
            String str2 = str + this.f12069h[i7];
            float[] fArr = this.f12069h;
            float f7 = fArr[i7];
            if (f7 > 0.0f) {
                z7 = false;
            } else if (f7 < 0.0f) {
                z7 = true;
            }
            if (f7 != 0.0f) {
                z8 = false;
            }
            str = i7 < fArr.length - 1 ? str2 + ", " : str2 + "] ";
        }
        if (z7) {
            str = str + " (-)";
        }
        if (!z8) {
            return str;
        }
        return str + " (*)";
    }

    public String toString() {
        if (this.f12063b != null) {
            return "" + this.f12063b;
        }
        return "" + this.f12064c;
    }

    public final void u(e eVar, androidx.constraintlayout.core.b bVar) {
        int i7 = this.f12073l;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f12072k[i8].c(eVar, bVar, false);
        }
        this.f12073l = 0;
    }

    public i(b bVar, String str) {
        this.f12064c = -1;
        this.f12065d = -1;
        this.f12066e = 0;
        this.f12068g = false;
        this.f12069h = new float[9];
        this.f12070i = new float[9];
        this.f12072k = new androidx.constraintlayout.core.b[16];
        this.f12073l = 0;
        this.f12074m = 0;
        this.f12075n = false;
        this.f12076o = -1;
        this.f12077p = 0.0f;
        this.f12078q = null;
        this.f12071j = bVar;
    }
}
