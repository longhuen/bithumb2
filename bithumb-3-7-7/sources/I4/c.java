package I4;

import com.xshield.dc;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements d<Date> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f5423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5424b;

    public c() {
        this.f5423a = new long[0];
    }

    private void i(int i7) {
        int i8 = this.f5424b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f5423a = new long[0];
                return;
            }
            long[] jArr = new long[i7];
            if (i8 > 0) {
                System.arraycopy(this.f5423a, 0, jArr, 0, i8);
            }
            this.f5423a = jArr;
        }
    }

    private void k(int i7) {
        long[] jArr = this.f5423a;
        if (jArr.length < i7) {
            int length = jArr.length == 0 ? 4 : jArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            i(i7);
        }
    }

    private static long[] u(Date[] dateArr) {
        long[] jArr = new long[dateArr.length];
        for (int i7 = 0; i7 < dateArr.length; i7++) {
            jArr[i7] = dateArr[i7].getTime();
        }
        return jArr;
    }

    public void a(int i7, Date date) {
        e(i7, date.getTime());
    }

    public void b(Date date) {
        f(date.getTime());
    }

    public void c(Date[] dateArr) {
        g(u(dateArr));
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f5424b = 0;
    }

    public void d(Date[] dateArr, int i7, int i8) {
        h(u(dateArr), i7, i8);
    }

    public void e(int i7, long j7) {
        int i8 = this.f5424b;
        if (i7 > i8) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        k(i8 + 1);
        int i9 = this.f5424b;
        if (i7 < i9) {
            long[] jArr = this.f5423a;
            System.arraycopy(jArr, i7, jArr, i7 + 1, i9 - i7);
        }
        this.f5423a[i7] = j7;
        this.f5424b++;
    }

    public void f(long j7) {
        k(this.f5424b + 1);
        long[] jArr = this.f5423a;
        int i7 = this.f5424b;
        this.f5424b = i7 + 1;
        jArr[i7] = j7;
    }

    public void g(long[] jArr) {
        h(jArr, 0, jArr.length);
    }

    @Override // I4.d
    public Class<Date> getValuesType() {
        return Date.class;
    }

    public void h(long[] jArr, int i7, int i8) {
        k(this.f5424b + i8);
        System.arraycopy(jArr, i7, this.f5423a, this.f5424b, i8);
        this.f5424b += i8;
    }

    public void j() {
        clear();
        this.f5423a = new long[0];
    }

    public Date l(int i7) {
        return new Date(o(i7));
    }

    public long[] n() {
        return this.f5423a;
    }

    public long o(int i7) {
        if (i7 < this.f5424b) {
            return this.f5423a[i7];
        }
        throw new ArrayIndexOutOfBoundsException(dc.m997(-719696283));
    }

    public void p(int i7) {
        int i8 = this.f5424b;
        if (i7 >= i8) {
            throw new ArrayIndexOutOfBoundsException(dc.m986(1246979744));
        }
        int i9 = i8 - 1;
        this.f5424b = i9;
        long[] jArr = this.f5423a;
        System.arraycopy(jArr, i7 + 1, jArr, i7, i9 - i7);
    }

    public void q(int i7, Date date) {
        t(i7, date.getTime());
    }

    public void r(int i7) {
        k(i7);
        this.f5424b = i7;
    }

    @Override // I4.d
    public int size() {
        return this.f5424b;
    }

    public void t(int i7, long j7) {
        if (i7 >= this.f5424b) {
            throw new ArrayIndexOutOfBoundsException("location");
        }
        this.f5423a[i7] = j7;
    }

    public c(int i7) {
        if (i7 >= 0) {
            this.f5423a = new long[i7];
            return;
        }
        throw new IllegalArgumentException(dc.m998(2052018983));
    }

    public c(long[] jArr) {
        this.f5423a = jArr;
        this.f5424b = jArr.length;
    }
}
