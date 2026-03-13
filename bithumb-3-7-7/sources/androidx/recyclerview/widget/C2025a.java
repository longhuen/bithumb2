package androidx.recyclerview.widget;

import androidx.core.util.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2025a implements y.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f26536i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f26537j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f26538k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f26539l = "AHT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w.a<b> f26540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f26541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f26542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0218a f26543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f26544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f26545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final y f26546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26547h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0218a {
        void a(int i7, int i8);

        void b(b bVar);

        void c(b bVar);

        void d(int i7, int i8);

        void e(int i7, int i8, Object obj);

        RecyclerView.F f(int i7);

        void g(int i7, int i8);

        void h(int i7, int i8);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f26548e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f26549f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f26550g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f26551h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f26552i = 30;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26556d;

        b(int i7, int i8, int i9, Object obj) {
            this.f26553a = i7;
            this.f26554b = i8;
            this.f26556d = i9;
            this.f26555c = obj;
        }

        String a() {
            int i7 = this.f26553a;
            return i7 != 1 ? i7 != 2 ? i7 != 4 ? i7 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i7 = this.f26553a;
            if (i7 != bVar.f26553a) {
                return false;
            }
            if (i7 == 8 && Math.abs(this.f26556d - this.f26554b) == 1 && this.f26556d == bVar.f26554b && this.f26554b == bVar.f26556d) {
                return true;
            }
            if (this.f26556d != bVar.f26556d || this.f26554b != bVar.f26554b) {
                return false;
            }
            Object obj2 = this.f26555c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f26555c)) {
                    return false;
                }
            } else if (bVar.f26555c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f26553a * 31) + this.f26554b) * 31) + this.f26556d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f26554b + "c:" + this.f26556d + ",p:" + this.f26555c + "]";
        }
    }

    C2025a(InterfaceC0218a interfaceC0218a) {
        this(interfaceC0218a, false);
    }

    private int A(int i7, int i8) {
        int i9;
        int i10;
        for (int size = this.f26542c.size() - 1; size >= 0; size--) {
            b bVar = this.f26542c.get(size);
            int i11 = bVar.f26553a;
            if (i11 == 8) {
                int i12 = bVar.f26554b;
                int i13 = bVar.f26556d;
                if (i12 < i13) {
                    i10 = i12;
                    i9 = i13;
                } else {
                    i9 = i12;
                    i10 = i13;
                }
                if (i7 < i10 || i7 > i9) {
                    if (i7 < i12) {
                        if (i8 == 1) {
                            bVar.f26554b = i12 + 1;
                            bVar.f26556d = i13 + 1;
                        } else if (i8 == 2) {
                            bVar.f26554b = i12 - 1;
                            bVar.f26556d = i13 - 1;
                        }
                    }
                } else if (i10 == i12) {
                    if (i8 == 1) {
                        bVar.f26556d = i13 + 1;
                    } else if (i8 == 2) {
                        bVar.f26556d = i13 - 1;
                    }
                    i7++;
                } else {
                    if (i8 == 1) {
                        bVar.f26554b = i12 + 1;
                    } else if (i8 == 2) {
                        bVar.f26554b = i12 - 1;
                    }
                    i7--;
                }
            } else {
                int i14 = bVar.f26554b;
                if (i14 <= i7) {
                    if (i11 == 1) {
                        i7 -= bVar.f26556d;
                    } else if (i11 == 2) {
                        i7 += bVar.f26556d;
                    }
                } else if (i8 == 1) {
                    bVar.f26554b = i14 + 1;
                } else if (i8 == 2) {
                    bVar.f26554b = i14 - 1;
                }
            }
        }
        for (int size2 = this.f26542c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f26542c.get(size2);
            if (bVar2.f26553a == 8) {
                int i15 = bVar2.f26556d;
                if (i15 == bVar2.f26554b || i15 < 0) {
                    this.f26542c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f26556d <= 0) {
                this.f26542c.remove(size2);
                b(bVar2);
            }
        }
        return i7;
    }

    private void d(b bVar) {
        w(bVar);
    }

    private void e(b bVar) {
        w(bVar);
    }

    private void g(b bVar) {
        boolean z7;
        byte b7;
        int i7 = bVar.f26554b;
        int i8 = bVar.f26556d + i7;
        byte b8 = -1;
        int i9 = i7;
        int i10 = 0;
        while (i9 < i8) {
            if (this.f26543d.f(i9) != null || i(i9)) {
                if (b8 == 0) {
                    l(a(2, i7, i10, null));
                    z7 = true;
                } else {
                    z7 = false;
                }
                b7 = 1;
            } else {
                if (b8 == 1) {
                    w(a(2, i7, i10, null));
                    z7 = true;
                } else {
                    z7 = false;
                }
                b7 = 0;
            }
            if (z7) {
                i9 -= i10;
                i8 -= i10;
                i10 = 1;
            } else {
                i10++;
            }
            i9++;
            b8 = b7;
        }
        if (i10 != bVar.f26556d) {
            b(bVar);
            bVar = a(2, i7, i10, null);
        }
        if (b8 == 0) {
            l(bVar);
        } else {
            w(bVar);
        }
    }

    private void h(b bVar) {
        int i7 = bVar.f26554b;
        int i8 = bVar.f26556d + i7;
        int i9 = i7;
        byte b7 = -1;
        int i10 = 0;
        while (i7 < i8) {
            if (this.f26543d.f(i7) != null || i(i7)) {
                if (b7 == 0) {
                    l(a(4, i9, i10, bVar.f26555c));
                    i9 = i7;
                    i10 = 0;
                }
                b7 = 1;
            } else {
                if (b7 == 1) {
                    w(a(4, i9, i10, bVar.f26555c));
                    i9 = i7;
                    i10 = 0;
                }
                b7 = 0;
            }
            i10++;
            i7++;
        }
        if (i10 != bVar.f26556d) {
            Object obj = bVar.f26555c;
            b(bVar);
            bVar = a(4, i9, i10, obj);
        }
        if (b7 == 0) {
            l(bVar);
        } else {
            w(bVar);
        }
    }

    private boolean i(int i7) {
        int size = this.f26542c.size();
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = this.f26542c.get(i8);
            int i9 = bVar.f26553a;
            if (i9 == 8) {
                if (o(bVar.f26556d, i8 + 1) == i7) {
                    return true;
                }
            } else if (i9 == 1) {
                int i10 = bVar.f26554b;
                int i11 = bVar.f26556d + i10;
                while (i10 < i11) {
                    if (o(i10, i8 + 1) == i7) {
                        return true;
                    }
                    i10++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void l(b bVar) {
        int i7;
        int i8 = bVar.f26553a;
        if (i8 == 1 || i8 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iA = A(bVar.f26554b, i8);
        int i9 = bVar.f26554b;
        int i10 = bVar.f26553a;
        if (i10 == 2) {
            i7 = 0;
        } else {
            if (i10 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i7 = 1;
        }
        int i11 = 1;
        for (int i12 = 1; i12 < bVar.f26556d; i12++) {
            int iA2 = A(bVar.f26554b + (i7 * i12), bVar.f26553a);
            int i13 = bVar.f26553a;
            if (i13 == 2 ? iA2 != iA : !(i13 == 4 && iA2 == iA + 1)) {
                b bVarA = a(i13, iA, i11, bVar.f26555c);
                m(bVarA, i9);
                b(bVarA);
                if (bVar.f26553a == 4) {
                    i9 += i11;
                }
                iA = iA2;
                i11 = 1;
            } else {
                i11++;
            }
        }
        Object obj = bVar.f26555c;
        b(bVar);
        if (i11 > 0) {
            b bVarA2 = a(bVar.f26553a, iA, i11, obj);
            m(bVarA2, i9);
            b(bVarA2);
        }
    }

    private void w(b bVar) {
        this.f26542c.add(bVar);
        int i7 = bVar.f26553a;
        if (i7 == 1) {
            this.f26543d.g(bVar.f26554b, bVar.f26556d);
            return;
        }
        if (i7 == 2) {
            this.f26543d.d(bVar.f26554b, bVar.f26556d);
            return;
        }
        if (i7 == 4) {
            this.f26543d.e(bVar.f26554b, bVar.f26556d, bVar.f26555c);
        } else {
            if (i7 == 8) {
                this.f26543d.a(bVar.f26554b, bVar.f26556d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    @Override // androidx.recyclerview.widget.y.a
    public b a(int i7, int i8, int i9, Object obj) {
        b bVarB = this.f26540a.b();
        if (bVarB == null) {
            return new b(i7, i8, i9, obj);
        }
        bVarB.f26553a = i7;
        bVarB.f26554b = i8;
        bVarB.f26556d = i9;
        bVarB.f26555c = obj;
        return bVarB;
    }

    @Override // androidx.recyclerview.widget.y.a
    public void b(b bVar) {
        if (this.f26545f) {
            return;
        }
        bVar.f26555c = null;
        this.f26540a.a(bVar);
    }

    C2025a c(b... bVarArr) {
        Collections.addAll(this.f26541b, bVarArr);
        return this;
    }

    public int f(int i7) {
        int size = this.f26541b.size();
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = this.f26541b.get(i8);
            int i9 = bVar.f26553a;
            if (i9 != 1) {
                if (i9 == 2) {
                    int i10 = bVar.f26554b;
                    if (i10 <= i7) {
                        int i11 = bVar.f26556d;
                        if (i10 + i11 > i7) {
                            return -1;
                        }
                        i7 -= i11;
                    } else {
                        continue;
                    }
                } else if (i9 == 8) {
                    int i12 = bVar.f26554b;
                    if (i12 == i7) {
                        i7 = bVar.f26556d;
                    } else {
                        if (i12 < i7) {
                            i7--;
                        }
                        if (bVar.f26556d <= i7) {
                            i7++;
                        }
                    }
                }
            } else if (bVar.f26554b <= i7) {
                i7 += bVar.f26556d;
            }
        }
        return i7;
    }

    void j() {
        int size = this.f26542c.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f26543d.c(this.f26542c.get(i7));
        }
        y(this.f26542c);
        this.f26547h = 0;
    }

    void k() {
        j();
        int size = this.f26541b.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = this.f26541b.get(i7);
            int i8 = bVar.f26553a;
            if (i8 == 1) {
                this.f26543d.c(bVar);
                this.f26543d.g(bVar.f26554b, bVar.f26556d);
            } else if (i8 == 2) {
                this.f26543d.c(bVar);
                this.f26543d.h(bVar.f26554b, bVar.f26556d);
            } else if (i8 == 4) {
                this.f26543d.c(bVar);
                this.f26543d.e(bVar.f26554b, bVar.f26556d, bVar.f26555c);
            } else if (i8 == 8) {
                this.f26543d.c(bVar);
                this.f26543d.a(bVar.f26554b, bVar.f26556d);
            }
            Runnable runnable = this.f26544e;
            if (runnable != null) {
                runnable.run();
            }
        }
        y(this.f26541b);
        this.f26547h = 0;
    }

    void m(b bVar, int i7) {
        this.f26543d.b(bVar);
        int i8 = bVar.f26553a;
        if (i8 == 2) {
            this.f26543d.h(i7, bVar.f26556d);
        } else {
            if (i8 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f26543d.e(i7, bVar.f26556d, bVar.f26555c);
        }
    }

    int n(int i7) {
        return o(i7, 0);
    }

    int o(int i7, int i8) {
        int size = this.f26542c.size();
        while (i8 < size) {
            b bVar = this.f26542c.get(i8);
            int i9 = bVar.f26553a;
            if (i9 == 8) {
                int i10 = bVar.f26554b;
                if (i10 == i7) {
                    i7 = bVar.f26556d;
                } else {
                    if (i10 < i7) {
                        i7--;
                    }
                    if (bVar.f26556d <= i7) {
                        i7++;
                    }
                }
            } else {
                int i11 = bVar.f26554b;
                if (i11 > i7) {
                    continue;
                } else if (i9 == 2) {
                    int i12 = bVar.f26556d;
                    if (i7 < i11 + i12) {
                        return -1;
                    }
                    i7 -= i12;
                } else if (i9 == 1) {
                    i7 += bVar.f26556d;
                }
            }
            i8++;
        }
        return i7;
    }

    boolean p(int i7) {
        return (i7 & this.f26547h) != 0;
    }

    boolean q() {
        return this.f26541b.size() > 0;
    }

    boolean r() {
        return (this.f26542c.isEmpty() || this.f26541b.isEmpty()) ? false : true;
    }

    boolean s(int i7, int i8, Object obj) {
        if (i8 < 1) {
            return false;
        }
        this.f26541b.add(a(4, i7, i8, obj));
        this.f26547h |= 4;
        return this.f26541b.size() == 1;
    }

    boolean t(int i7, int i8) {
        if (i8 < 1) {
            return false;
        }
        this.f26541b.add(a(1, i7, i8, null));
        this.f26547h |= 1;
        return this.f26541b.size() == 1;
    }

    boolean u(int i7, int i8, int i9) {
        if (i7 == i8) {
            return false;
        }
        if (i9 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f26541b.add(a(8, i7, i8, null));
        this.f26547h |= 8;
        return this.f26541b.size() == 1;
    }

    boolean v(int i7, int i8) {
        if (i8 < 1) {
            return false;
        }
        this.f26541b.add(a(2, i7, i8, null));
        this.f26547h |= 2;
        return this.f26541b.size() == 1;
    }

    void x() {
        this.f26546g.b(this.f26541b);
        int size = this.f26541b.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = this.f26541b.get(i7);
            int i8 = bVar.f26553a;
            if (i8 == 1) {
                d(bVar);
            } else if (i8 == 2) {
                g(bVar);
            } else if (i8 == 4) {
                h(bVar);
            } else if (i8 == 8) {
                e(bVar);
            }
            Runnable runnable = this.f26544e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f26541b.clear();
    }

    void y(List<b> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            b(list.get(i7));
        }
        list.clear();
    }

    void z() {
        y(this.f26541b);
        y(this.f26542c);
        this.f26547h = 0;
    }

    C2025a(InterfaceC0218a interfaceC0218a, boolean z7) {
        this.f26540a = new w.b(30);
        this.f26541b = new ArrayList<>();
        this.f26542c = new ArrayList<>();
        this.f26547h = 0;
        this.f26543d = interfaceC0218a;
        this.f26545f = z7;
        this.f26546g = new y(this);
    }
}
