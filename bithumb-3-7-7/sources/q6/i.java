package q6;

/* JADX INFO: loaded from: classes6.dex */
public class i extends Number implements Comparable<i>, InterfaceC7836a<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155055b = -2135791679;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short f155056a;

    public i() {
    }

    public void a(Number number) {
        this.f155056a = (short) (this.f155056a + number.shortValue());
    }

    public void b(short s7) {
        this.f155056a = (short) (this.f155056a + s7);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        short s7 = iVar.f155056a;
        short s8 = this.f155056a;
        if (s8 < s7) {
            return -1;
        }
        return s8 == s7 ? 0 : 1;
    }

    public void d() {
        this.f155056a = (short) (this.f155056a - 1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f155056a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Short getValue() {
        return new Short(this.f155056a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof i) && this.f155056a == ((i) obj).shortValue();
    }

    public void f() {
        this.f155056a = (short) (this.f155056a + 1);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f155056a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void setValue(Number number) {
        this.f155056a = number.shortValue();
    }

    public void h(short s7) {
        this.f155056a = s7;
    }

    public int hashCode() {
        return this.f155056a;
    }

    public void i(Number number) {
        this.f155056a = (short) (this.f155056a - number.shortValue());
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f155056a;
    }

    public void k(short s7) {
        this.f155056a = (short) (this.f155056a - s7);
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f155056a;
    }

    public Short m() {
        return Short.valueOf(shortValue());
    }

    @Override // java.lang.Number
    public short shortValue() {
        return this.f155056a;
    }

    public String toString() {
        return String.valueOf((int) this.f155056a);
    }

    public i(short s7) {
        this.f155056a = s7;
    }

    public i(Number number) {
        this.f155056a = number.shortValue();
    }

    public i(String str) throws NumberFormatException {
        this.f155056a = Short.parseShort(str);
    }
}
