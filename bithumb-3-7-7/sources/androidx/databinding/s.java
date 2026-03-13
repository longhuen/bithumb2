package androidx.databinding;

import androidx.annotation.NonNull;
import androidx.core.util.w;
import androidx.databinding.C1877i;
import androidx.databinding.y;

/* JADX INFO: loaded from: classes.dex */
public class s extends C1877i<y.a, y, b> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f20224h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f20225i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f20226j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f20227k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f20228l = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final w.c<b> f20223g = new w.c<>(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final C1877i.a<y.a, y, b> f20229m = new a();

    class a extends C1877i.a<y.a, y, b> {
        a() {
        }

        @Override // androidx.databinding.C1877i.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(y.a aVar, y yVar, int i7, b bVar) {
            if (i7 == 1) {
                aVar.f(yVar, bVar.f20230a, bVar.f20231b);
                return;
            }
            if (i7 == 2) {
                aVar.g(yVar, bVar.f20230a, bVar.f20231b);
                return;
            }
            if (i7 == 3) {
                aVar.h(yVar, bVar.f20230a, bVar.f20232c, bVar.f20231b);
            } else if (i7 != 4) {
                aVar.a(yVar);
            } else {
                aVar.i(yVar, bVar.f20230a, bVar.f20231b);
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20232c;

        b() {
        }
    }

    public s() {
        super(f20229m);
    }

    private static b p(int i7, int i8, int i9) {
        b bVarB = f20223g.b();
        if (bVarB == null) {
            bVarB = new b();
        }
        bVarB.f20230a = i7;
        bVarB.f20232c = i8;
        bVarB.f20231b = i9;
        return bVarB;
    }

    @Override // androidx.databinding.C1877i
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public synchronized void h(@NonNull y yVar, int i7, b bVar) {
        super.h(yVar, i7, bVar);
        if (bVar != null) {
            f20223g.a(bVar);
        }
    }

    public void r(@NonNull y yVar) {
        h(yVar, 0, null);
    }

    public void s(@NonNull y yVar, int i7, int i8) {
        h(yVar, 1, p(i7, 0, i8));
    }

    public void t(@NonNull y yVar, int i7, int i8) {
        h(yVar, 2, p(i7, 0, i8));
    }

    public void u(@NonNull y yVar, int i7, int i8, int i9) {
        h(yVar, 3, p(i7, i8, i9));
    }

    public void v(@NonNull y yVar, int i7, int i8) {
        h(yVar, 4, p(i7, 0, i8));
    }
}
