package q6;

/* JADX INFO: loaded from: classes6.dex */
public class d extends Number implements Comparable<d>, InterfaceC7836a<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155045b = 1587163916;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f155046a;

    public d() {
    }

    public void a(double d7) {
        this.f155046a += d7;
    }

    public void b(Number number) {
        this.f155046a += number.doubleValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        return Double.compare(this.f155046a, dVar.f155046a);
    }

    public void d() {
        this.f155046a -= 1.0d;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f155046a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Double getValue() {
        return new Double(this.f155046a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && Double.doubleToLongBits(((d) obj).f155046a) == Double.doubleToLongBits(this.f155046a);
    }

    public void f() {
        this.f155046a += 1.0d;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) this.f155046a;
    }

    public boolean g() {
        return Double.isInfinite(this.f155046a);
    }

    public boolean h() {
        return Double.isNaN(this.f155046a);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f155046a);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public void i(double d7) {
        this.f155046a = d7;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f155046a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void setValue(Number number) {
        this.f155046a = number.doubleValue();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.f155046a;
    }

    public void m(double d7) {
        this.f155046a -= d7;
    }

    public void n(Number number) {
        this.f155046a -= number.doubleValue();
    }

    public Double s() {
        return Double.valueOf(doubleValue());
    }

    public String toString() {
        return String.valueOf(this.f155046a);
    }

    public d(double d7) {
        this.f155046a = d7;
    }

    public d(Number number) {
        this.f155046a = number.doubleValue();
    }

    public d(String str) throws NumberFormatException {
        this.f155046a = Double.parseDouble(str);
    }
}
