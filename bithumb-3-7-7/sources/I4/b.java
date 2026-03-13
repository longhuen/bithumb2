package I4;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements d<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f5421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5422b;

    public b() {
        this.f5421a = new byte[0];
    }

    private void e(int i7) {
        int i8 = this.f5422b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f5421a = new byte[0];
                return;
            }
            byte[] bArr = new byte[i7];
            if (i8 > 0) {
                System.arraycopy(this.f5421a, 0, bArr, 0, i8);
            }
            this.f5421a = bArr;
        }
    }

    private void g(int i7) {
        byte[] bArr = this.f5421a;
        if (bArr.length < i7) {
            int length = bArr.length == 0 ? 4 : bArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            e(i7);
        }
    }

    public void a(byte b7) {
        g(this.f5422b + 1);
        byte[] bArr = this.f5421a;
        int i7 = this.f5422b;
        this.f5422b = i7 + 1;
        bArr[i7] = b7;
    }

    public void b(int i7, byte b7) {
        int i8 = this.f5422b;
        if (i7 > i8) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        g(i8 + 1);
        int i9 = this.f5422b;
        if (i7 < i9) {
            byte[] bArr = this.f5421a;
            System.arraycopy(bArr, i7, bArr, i7 + 1, i9 - i7);
        }
        this.f5421a[i7] = b7;
        this.f5422b++;
    }

    public void c(byte[] bArr) {
        d(bArr, 0, bArr.length);
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f5422b = 0;
    }

    public void d(byte[] bArr, int i7, int i8) {
        g(this.f5422b + i8);
        System.arraycopy(bArr, i7, this.f5421a, this.f5422b, i8);
        this.f5422b += i8;
    }

    public void f() {
        clear();
        this.f5421a = new byte[0];
    }

    @Override // I4.d
    public Class<Byte> getValuesType() {
        return Byte.class;
    }

    public byte h(int i7) {
        if (i7 < this.f5422b) {
            return this.f5421a[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public byte[] i() {
        return this.f5421a;
    }

    public void j(int i7) {
        int i8 = this.f5422b;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.f5422b = i9;
        byte[] bArr = this.f5421a;
        System.arraycopy(bArr, i7 + 1, bArr, i7, i9 - i7);
    }

    public void k(int i7, byte b7) {
        if (i7 >= this.f5422b) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.f5421a[i7] = b7;
    }

    public void l(int i7) {
        g(i7);
        this.f5422b = i7;
    }

    @Override // I4.d
    public int size() {
        return this.f5422b;
    }

    public b(int i7) {
        if (i7 >= 0) {
            this.f5421a = new byte[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public b(byte[] bArr) {
        this.f5421a = bArr;
        this.f5422b = bArr.length;
    }
}
