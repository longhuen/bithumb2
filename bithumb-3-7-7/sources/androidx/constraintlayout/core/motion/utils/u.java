package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f12713m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f12714n = 10;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f12715o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f12716p = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f12717a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f12718b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12719c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f12720d = new int[10];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float[] f12721e = new float[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12722f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f12723g = new int[5];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String[] f12724h = new String[5];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f12725i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int[] f12726j = new int[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean[] f12727k = new boolean[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12728l = 0;

    public void a(int i7, float f7) {
        int i8 = this.f12722f;
        int[] iArr = this.f12720d;
        if (i8 >= iArr.length) {
            this.f12720d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f12721e;
            this.f12721e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f12720d;
        int i9 = this.f12722f;
        iArr2[i9] = i7;
        float[] fArr2 = this.f12721e;
        this.f12722f = i9 + 1;
        fArr2[i9] = f7;
    }

    public void b(int i7, int i8) {
        int i9 = this.f12719c;
        int[] iArr = this.f12717a;
        if (i9 >= iArr.length) {
            this.f12717a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f12718b;
            this.f12718b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f12717a;
        int i10 = this.f12719c;
        iArr3[i10] = i7;
        int[] iArr4 = this.f12718b;
        this.f12719c = i10 + 1;
        iArr4[i10] = i8;
    }

    public void c(int i7, String str) {
        int i8 = this.f12725i;
        int[] iArr = this.f12723g;
        if (i8 >= iArr.length) {
            this.f12723g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f12724h;
            this.f12724h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f12723g;
        int i9 = this.f12725i;
        iArr2[i9] = i7;
        String[] strArr2 = this.f12724h;
        this.f12725i = i9 + 1;
        strArr2[i9] = str;
    }

    public void d(int i7, boolean z7) {
        int i8 = this.f12728l;
        int[] iArr = this.f12726j;
        if (i8 >= iArr.length) {
            this.f12726j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f12727k;
            this.f12727k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f12726j;
        int i9 = this.f12728l;
        iArr2[i9] = i7;
        boolean[] zArr2 = this.f12727k;
        this.f12728l = i9 + 1;
        zArr2[i9] = z7;
    }

    public void e(int i7, String str) {
        if (str != null) {
            c(i7, str);
        }
    }

    public void f(w wVar) {
        for (int i7 = 0; i7 < this.f12719c; i7++) {
            wVar.a(this.f12717a[i7], this.f12718b[i7]);
        }
        for (int i8 = 0; i8 < this.f12722f; i8++) {
            wVar.b(this.f12720d[i8], this.f12721e[i8]);
        }
        for (int i9 = 0; i9 < this.f12725i; i9++) {
            wVar.e(this.f12723g[i9], this.f12724h[i9]);
        }
        for (int i10 = 0; i10 < this.f12728l; i10++) {
            wVar.c(this.f12726j[i10], this.f12727k[i10]);
        }
    }

    public void g() {
        this.f12728l = 0;
        this.f12725i = 0;
        this.f12722f = 0;
        this.f12719c = 0;
    }

    public int h(int i7) {
        for (int i8 = 0; i8 < this.f12719c; i8++) {
            if (this.f12717a[i8] == i7) {
                return this.f12718b[i8];
            }
        }
        return -1;
    }
}
