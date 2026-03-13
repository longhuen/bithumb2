package androidx.core.text;

import java.nio.CharBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f18726a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f18727b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F f18728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f18729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F f18730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F f18731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f18732g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f18733h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f18734i = 2;

    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f18735b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f18736a;

        private a(boolean z7) {
            this.f18736a = z7;
        }

        @Override // androidx.core.text.G.c
        public int a(CharSequence charSequence, int i7, int i8) {
            int i9 = i8 + i7;
            boolean z7 = false;
            while (i7 < i9) {
                int iA = G.a(Character.getDirectionality(charSequence.charAt(i7)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                        i7++;
                    } else if (!this.f18736a) {
                        return 1;
                    }
                } else if (this.f18736a) {
                    return 0;
                }
                z7 = true;
                i7++;
            }
            if (z7) {
                return this.f18736a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f18737a = new b();

        private b() {
        }

        @Override // androidx.core.text.G.c
        public int a(CharSequence charSequence, int i7, int i8) {
            int i9 = i8 + i7;
            int iB = 2;
            while (i7 < i9 && iB == 2) {
                iB = G.b(Character.getDirectionality(charSequence.charAt(i7)));
                i7++;
            }
            return iB;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i7, int i8);
    }

    private static abstract class d implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18738a;

        d(c cVar) {
            this.f18738a = cVar;
        }

        private boolean d(CharSequence charSequence, int i7, int i8) {
            int iA = this.f18738a.a(charSequence, i7, i8);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return c();
            }
            return false;
        }

        @Override // androidx.core.text.F
        public boolean a(CharSequence charSequence, int i7, int i8) {
            if (charSequence == null || i7 < 0 || i8 < 0 || charSequence.length() - i8 < i7) {
                throw new IllegalArgumentException();
            }
            return this.f18738a == null ? c() : d(charSequence, i7, i8);
        }

        @Override // androidx.core.text.F
        public boolean b(char[] cArr, int i7, int i8) {
            return a(CharBuffer.wrap(cArr), i7, i8);
        }

        protected abstract boolean c();
    }

    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f18739b;

        e(c cVar, boolean z7) {
            super(cVar);
            this.f18739b = z7;
        }

        @Override // androidx.core.text.G.d
        protected boolean c() {
            return this.f18739b;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f18740b = new f();

        f() {
            super(null);
        }

        @Override // androidx.core.text.G.d
        protected boolean c() {
            return H.b(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f18737a;
        f18728c = new e(bVar, false);
        f18729d = new e(bVar, true);
        f18730e = new e(a.f18735b, false);
        f18731f = f.f18740b;
    }

    private G() {
    }

    static int a(int i7) {
        if (i7 != 0) {
            return (i7 == 1 || i7 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i7) {
        if (i7 != 0) {
            if (i7 == 1 || i7 == 2) {
                return 0;
            }
            switch (i7) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
