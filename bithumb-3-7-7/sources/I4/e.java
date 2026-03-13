package I4;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements d<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f5425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5426b;

    public e() {
        this.f5425a = new long[0];
    }

    private void e(int i7) {
        int i8 = this.f5426b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f5425a = new long[0];
                return;
            }
            long[] jArr = new long[i7];
            if (i8 > 0) {
                System.arraycopy(this.f5425a, 0, jArr, 0, i8);
            }
            this.f5425a = jArr;
        }
    }

    private void g(int i7) {
        long[] jArr = this.f5425a;
        if (jArr.length < i7) {
            int length = jArr.length == 0 ? 4 : jArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            e(i7);
        }
    }

    public void a(int i7, long j7) {
        int i8 = this.f5426b;
        if (i7 > i8) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        g(i8 + 1);
        int i9 = this.f5426b;
        if (i7 < i9) {
            long[] jArr = this.f5425a;
            System.arraycopy(jArr, i7, jArr, i7 + 1, i9 - i7);
        }
        this.f5425a[i7] = j7;
        this.f5426b++;
    }

    public void b(long j7) {
        g(this.f5426b + 1);
        long[] jArr = this.f5425a;
        int i7 = this.f5426b;
        this.f5426b = i7 + 1;
        jArr[i7] = j7;
    }

    public void c(long[] jArr) {
        d(jArr, 0, jArr.length);
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f5426b = 0;
    }

    public void d(long[] jArr, int i7, int i8) {
        g(this.f5426b + i8);
        System.arraycopy(jArr, i7, this.f5425a, this.f5426b, i8);
        this.f5426b += i8;
    }

    public void f() {
        clear();
        this.f5425a = new long[0];
    }

    @Override // I4.d
    public Class<Long> getValuesType() {
        return Long.class;
    }

    public long h(int i7) {
        if (i7 < this.f5426b) {
            return this.f5425a[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public long[] i() {
        return this.f5425a;
    }

    public void j(int i7) {
        int i8 = this.f5426b;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.f5426b = i9;
        long[] jArr = this.f5425a;
        System.arraycopy(jArr, i7 + 1, jArr, i7, i9 - i7);
    }

    public void k(int i7, long j7) {
        if (i7 >= this.f5426b) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.f5425a[i7] = j7;
    }

    public void l(int i7) {
        g(i7);
        this.f5426b = i7;
    }

    @Override // I4.d
    public int size() {
        return this.f5426b;
    }

    public e(int i7) {
        if (i7 >= 0) {
            this.f5425a = new long[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public e(long[] jArr) {
        this.f5425a = jArr;
        this.f5426b = jArr.length;
    }
}
