package q6;

/* JADX INFO: loaded from: classes6.dex */
public class f extends Number implements Comparable<f>, InterfaceC7836a<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155049b = 512176391864L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f155050a;

    public f() {
    }

    public void a(int i7) {
        this.f155050a += i7;
    }

    public void b(Number number) {
        this.f155050a += number.intValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int i7 = fVar.f155050a;
        int i8 = this.f155050a;
        if (i8 < i7) {
            return -1;
        }
        return i8 == i7 ? 0 : 1;
    }

    public void d() {
        this.f155050a--;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f155050a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        return new Integer(this.f155050a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && this.f155050a == ((f) obj).intValue();
    }

    public void f() {
        this.f155050a++;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f155050a;
    }

    public void g(int i7) {
        this.f155050a = i7;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void setValue(Number number) {
        this.f155050a = number.intValue();
    }

    public int hashCode() {
        return this.f155050a;
    }

    public void i(int i7) {
        this.f155050a -= i7;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f155050a;
    }

    public void k(Number number) {
        this.f155050a -= number.intValue();
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f155050a;
    }

    public Integer m() {
        return Integer.valueOf(intValue());
    }

    public String toString() {
        return String.valueOf(this.f155050a);
    }

    public f(int i7) {
        this.f155050a = i7;
    }

    public f(Number number) {
        this.f155050a = number.intValue();
    }

    public f(String str) throws NumberFormatException {
        this.f155050a = Integer.parseInt(str);
    }
}
