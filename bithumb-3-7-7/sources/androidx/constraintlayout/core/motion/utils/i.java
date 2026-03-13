package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class i {

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f12595d = 999;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f12596a = new int[101];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.motion.a[] f12597b = new androidx.constraintlayout.core.motion.a[101];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12598c;

        public a() {
            b();
        }

        public void a(int i7, androidx.constraintlayout.core.motion.a aVar) {
            if (this.f12597b[i7] != null) {
                e(i7);
            }
            this.f12597b[i7] = aVar;
            int[] iArr = this.f12596a;
            int i8 = this.f12598c;
            this.f12598c = i8 + 1;
            iArr[i8] = i7;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f12596a, 999);
            Arrays.fill(this.f12597b, (Object) null);
            this.f12598c = 0;
        }

        public void c() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f12596a, this.f12598c)));
            printStream.print("K: [");
            int i7 = 0;
            while (i7 < this.f12598c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i7 == 0 ? "" : ", ");
                sb.append(g(i7));
                printStream2.print(sb.toString());
                i7++;
            }
            System.out.println("]");
        }

        public int d(int i7) {
            return this.f12596a[i7];
        }

        public void e(int i7) {
            this.f12597b[i7] = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.f12598c;
                if (i8 >= i10) {
                    this.f12598c = i10 - 1;
                    return;
                }
                int[] iArr = this.f12596a;
                if (i7 == iArr[i8]) {
                    iArr[i8] = 999;
                    i9++;
                }
                if (i8 != i9) {
                    iArr[i8] = iArr[i9];
                }
                i9++;
                i8++;
            }
        }

        public int f() {
            return this.f12598c;
        }

        public androidx.constraintlayout.core.motion.a g(int i7) {
            return this.f12597b[this.f12596a[i7]];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f12599d = 999;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f12600a = new int[101];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.motion.b[] f12601b = new androidx.constraintlayout.core.motion.b[101];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12602c;

        public b() {
            b();
        }

        public void a(int i7, androidx.constraintlayout.core.motion.b bVar) {
            if (this.f12601b[i7] != null) {
                e(i7);
            }
            this.f12601b[i7] = bVar;
            int[] iArr = this.f12600a;
            int i8 = this.f12602c;
            this.f12602c = i8 + 1;
            iArr[i8] = i7;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f12600a, 999);
            Arrays.fill(this.f12601b, (Object) null);
            this.f12602c = 0;
        }

        public void c() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f12600a, this.f12602c)));
            printStream.print("K: [");
            int i7 = 0;
            while (i7 < this.f12602c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i7 == 0 ? "" : ", ");
                sb.append(g(i7));
                printStream2.print(sb.toString());
                i7++;
            }
            System.out.println("]");
        }

        public int d(int i7) {
            return this.f12600a[i7];
        }

        public void e(int i7) {
            this.f12601b[i7] = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.f12602c;
                if (i8 >= i10) {
                    this.f12602c = i10 - 1;
                    return;
                }
                int[] iArr = this.f12600a;
                if (i7 == iArr[i8]) {
                    iArr[i8] = 999;
                    i9++;
                }
                if (i8 != i9) {
                    iArr[i8] = iArr[i9];
                }
                i9++;
                i8++;
            }
        }

        public int f() {
            return this.f12602c;
        }

        public androidx.constraintlayout.core.motion.b g(int i7) {
            return this.f12601b[this.f12600a[i7]];
        }
    }

    static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f12603d = 999;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f12604a = new int[101];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[][] f12605b = new float[101][];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12606c;

        public c() {
            b();
        }

        public void a(int i7, float[] fArr) {
            if (this.f12605b[i7] != null) {
                e(i7);
            }
            this.f12605b[i7] = fArr;
            int[] iArr = this.f12604a;
            int i8 = this.f12606c;
            this.f12606c = i8 + 1;
            iArr[i8] = i7;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f12604a, 999);
            Arrays.fill(this.f12605b, (Object) null);
            this.f12606c = 0;
        }

        public void c() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f12604a, this.f12606c)));
            printStream.print("K: [");
            int i7 = 0;
            while (i7 < this.f12606c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i7 == 0 ? "" : ", ");
                sb.append(Arrays.toString(g(i7)));
                printStream2.print(sb.toString());
                i7++;
            }
            System.out.println("]");
        }

        public int d(int i7) {
            return this.f12604a[i7];
        }

        public void e(int i7) {
            this.f12605b[i7] = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.f12606c;
                if (i8 >= i10) {
                    this.f12606c = i10 - 1;
                    return;
                }
                int[] iArr = this.f12604a;
                if (i7 == iArr[i8]) {
                    iArr[i8] = 999;
                    i9++;
                }
                if (i8 != i9) {
                    iArr[i8] = iArr[i9];
                }
                i9++;
                i8++;
            }
        }

        public int f() {
            return this.f12606c;
        }

        public float[] g(int i7) {
            return this.f12605b[this.f12604a[i7]];
        }
    }
}
