package I4;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public class a implements d<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean[] f5419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5420b;

    public a() {
        this.f5419a = new boolean[0];
    }

    private void e(int i7) {
        int i8 = this.f5420b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f5419a = new boolean[0];
                return;
            }
            boolean[] zArr = new boolean[i7];
            if (i8 > 0) {
                System.arraycopy(this.f5419a, 0, zArr, 0, i8);
            }
            this.f5419a = zArr;
        }
    }

    private void g(int i7) {
        boolean[] zArr = this.f5419a;
        if (zArr.length < i7) {
            int length = zArr.length == 0 ? 4 : zArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            e(i7);
        }
    }

    public void a(int i7, boolean z7) {
        int i8 = this.f5420b;
        if (i7 > i8) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        g(i8 + 1);
        int i9 = this.f5420b;
        if (i7 < i9) {
            boolean[] zArr = this.f5419a;
            System.arraycopy(zArr, i7, zArr, i7 + 1, i9 - i7);
        }
        this.f5419a[i7] = z7;
        this.f5420b++;
    }

    public void b(boolean z7) {
        g(this.f5420b + 1);
        boolean[] zArr = this.f5419a;
        int i7 = this.f5420b;
        this.f5420b = i7 + 1;
        zArr[i7] = z7;
    }

    public void c(boolean[] zArr) {
        d(zArr, 0, zArr.length);
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f5420b = 0;
    }

    public void d(boolean[] zArr, int i7, int i8) {
        g(this.f5420b + i8);
        System.arraycopy(zArr, i7, this.f5419a, this.f5420b, i8);
        this.f5420b += i8;
    }

    public void f() {
        clear();
        this.f5419a = new boolean[0];
    }

    @Override // I4.d
    public Class<Boolean> getValuesType() {
        return Boolean.class;
    }

    public boolean h(int i7) {
        if (i7 < this.f5420b) {
            return this.f5419a[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public boolean[] i() {
        return this.f5419a;
    }

    public void j(int i7) {
        int i8 = this.f5420b;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.f5420b = i9;
        boolean[] zArr = this.f5419a;
        System.arraycopy(zArr, i7 + 1, zArr, i7, i9 - i7);
    }

    public void k(int i7, boolean z7) {
        if (i7 >= this.f5420b) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.f5419a[i7] = z7;
    }

    public void l(int i7) {
        g(i7);
        this.f5420b = i7;
    }

    @Override // I4.d
    public int size() {
        return this.f5420b;
    }

    public a(int i7) {
        if (i7 >= 0) {
            this.f5419a = new boolean[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public a(boolean[] zArr) {
        this.f5419a = zArr;
        this.f5420b = zArr.length;
    }
}
