package q6;

/* JADX INFO: loaded from: classes6.dex */
public class g extends Number implements Comparable<g>, InterfaceC7836a<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155051b = 62986528375L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f155052a;

    public g() {
    }

    public void a(long j7) {
        this.f155052a += j7;
    }

    public void b(Number number) {
        this.f155052a += number.longValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        long j7 = gVar.f155052a;
        long j8 = this.f155052a;
        if (j8 < j7) {
            return -1;
        }
        return j8 == j7 ? 0 : 1;
    }

    public void d() {
        this.f155052a--;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f155052a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long getValue() {
        return new Long(this.f155052a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && this.f155052a == ((g) obj).longValue();
    }

    public void f() {
        this.f155052a++;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f155052a;
    }

    public void g(long j7) {
        this.f155052a = j7;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void setValue(Number number) {
        this.f155052a = number.longValue();
    }

    public int hashCode() {
        long j7 = this.f155052a;
        return (int) (j7 ^ (j7 >>> 32));
    }

    public void i(long j7) {
        this.f155052a -= j7;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f155052a;
    }

    public void k(Number number) {
        this.f155052a -= number.longValue();
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f155052a;
    }

    public Long m() {
        return Long.valueOf(longValue());
    }

    public String toString() {
        return String.valueOf(this.f155052a);
    }

    public g(long j7) {
        this.f155052a = j7;
    }

    public g(Number number) {
        this.f155052a = number.longValue();
    }

    public g(String str) throws NumberFormatException {
        this.f155052a = Long.parseLong(str);
    }
}
