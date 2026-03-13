package I4;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements d<Short> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f5427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5428b;

    public f() {
        this.f5427a = new short[0];
    }

    private void e(int i7) {
        int i8 = this.f5428b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f5427a = new short[0];
                return;
            }
            short[] sArr = new short[i7];
            if (i8 > 0) {
                System.arraycopy(this.f5427a, 0, sArr, 0, i8);
            }
            this.f5427a = sArr;
        }
    }

    private void g(int i7) {
        short[] sArr = this.f5427a;
        if (sArr.length < i7) {
            int length = sArr.length == 0 ? 4 : sArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            e(i7);
        }
    }

    public void a(int i7, short s7) {
        int i8 = this.f5428b;
        if (i7 > i8) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        g(i8 + 1);
        int i9 = this.f5428b;
        if (i7 < i9) {
            short[] sArr = this.f5427a;
            System.arraycopy(sArr, i7, sArr, i7 + 1, i9 - i7);
        }
        this.f5427a[i7] = s7;
        this.f5428b++;
    }

    public void b(short s7) {
        g(this.f5428b + 1);
        short[] sArr = this.f5427a;
        int i7 = this.f5428b;
        this.f5428b = i7 + 1;
        sArr[i7] = s7;
    }

    public void c(short[] sArr) {
        d(sArr, 0, sArr.length);
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f5428b = 0;
    }

    public void d(short[] sArr, int i7, int i8) {
        g(this.f5428b + i8);
        System.arraycopy(sArr, i7, this.f5427a, this.f5428b, i8);
        this.f5428b += i8;
    }

    public void f() {
        clear();
        this.f5427a = new short[0];
    }

    @Override // I4.d
    public Class<Short> getValuesType() {
        return Short.class;
    }

    public short h(int i7) {
        if (i7 < this.f5428b) {
            return this.f5427a[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public short[] i() {
        return this.f5427a;
    }

    public void j(int i7) {
        int i8 = this.f5428b;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.f5428b = i9;
        short[] sArr = this.f5427a;
        System.arraycopy(sArr, i7 + 1, sArr, i7, i9 - i7);
    }

    public void k(int i7, short s7) {
        if (i7 >= this.f5428b) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.f5427a[i7] = s7;
    }

    public void l(int i7) {
        g(i7);
        this.f5428b = i7;
    }

    @Override // I4.d
    public int size() {
        return this.f5428b;
    }

    public f(int i7) {
        if (i7 >= 0) {
            this.f5427a = new short[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public f(short[] sArr) {
        this.f5427a = sArr;
        this.f5428b = sArr.length;
    }
}
