package androidx.databinding;

import androidx.databinding.u;

/* JADX INFO: renamed from: androidx.databinding.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1870b extends C1852a {

    /* JADX INFO: renamed from: androidx.databinding.b$a */
    class a extends u.a {
        a() {
        }

        @Override // androidx.databinding.u.a
        public void f(u uVar, int i7) {
            AbstractC1870b.this.q();
        }
    }

    public AbstractC1870b() {
    }

    public AbstractC1870b(u... uVarArr) {
        if (uVarArr == null || uVarArr.length == 0) {
            return;
        }
        a aVar = new a();
        for (u uVar : uVarArr) {
            uVar.b(aVar);
        }
    }
}
