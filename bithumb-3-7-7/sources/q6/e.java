package q6;

/* JADX INFO: loaded from: classes6.dex */
public class e extends Number implements Comparable<e>, InterfaceC7836a<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155047b = 5787169186L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f155048a;

    public e() {
    }

    public void a(float f7) {
        this.f155048a += f7;
    }

    public void b(Number number) {
        this.f155048a += number.floatValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        return Float.compare(this.f155048a, eVar.f155048a);
    }

    public void d() {
        this.f155048a -= 1.0f;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f155048a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Float getValue() {
        return new Float(this.f155048a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && Float.floatToIntBits(((e) obj).f155048a) == Float.floatToIntBits(this.f155048a);
    }

    public void f() {
        this.f155048a += 1.0f;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f155048a;
    }

    public boolean g() {
        return Float.isInfinite(this.f155048a);
    }

    public boolean h() {
        return Float.isNaN(this.f155048a);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f155048a);
    }

    public void i(float f7) {
        this.f155048a = f7;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f155048a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void setValue(Number number) {
        this.f155048a = number.floatValue();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.f155048a;
    }

    public void m(float f7) {
        this.f155048a -= f7;
    }

    public void n(Number number) {
        this.f155048a -= number.floatValue();
    }

    public Float s() {
        return Float.valueOf(floatValue());
    }

    public String toString() {
        return String.valueOf(this.f155048a);
    }

    public e(float f7) {
        this.f155048a = f7;
    }

    public e(Number number) {
        this.f155048a = number.floatValue();
    }

    public e(String str) throws NumberFormatException {
        this.f155048a = Float.parseFloat(str);
    }
}
