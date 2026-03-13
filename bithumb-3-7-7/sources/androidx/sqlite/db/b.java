package androidx.sqlite.db;

import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    private final Object[] f27344b;

    public b(String str, @P Object[] objArr) {
        this.f27343a = str;
        this.f27344b = objArr;
    }

    private static void d(e eVar, int i7, Object obj) {
        if (obj == null) {
            eVar.Jb(i7);
            return;
        }
        if (obj instanceof byte[]) {
            eVar.ma(i7, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            eVar.C2(i7, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            eVar.C2(i7, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            eVar.J9(i7, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            eVar.J9(i7, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            eVar.J9(i7, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            eVar.J9(i7, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            eVar.U7(i7, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            eVar.J9(i7, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i7 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void e(e eVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i7 = 0;
        while (i7 < length) {
            Object obj = objArr[i7];
            i7++;
            d(eVar, i7, obj);
        }
    }

    @Override // androidx.sqlite.db.f
    public int a() {
        Object[] objArr = this.f27344b;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    @Override // androidx.sqlite.db.f
    public String b() {
        return this.f27343a;
    }

    @Override // androidx.sqlite.db.f
    public void c(e eVar) {
        e(eVar, this.f27344b);
    }

    public b(String str) {
        this(str, null);
    }
}
