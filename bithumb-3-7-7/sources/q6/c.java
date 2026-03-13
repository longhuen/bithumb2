package q6;

/* JADX INFO: loaded from: classes6.dex */
public class c extends Number implements Comparable<c>, InterfaceC7836a<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155043b = -1585823265;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f155044a;

    public c() {
    }

    public void a(byte b7) {
        this.f155044a = (byte) (this.f155044a + b7);
    }

    public void b(Number number) {
        this.f155044a = (byte) (this.f155044a + number.byteValue());
    }

    @Override // java.lang.Number
    public byte byteValue() {
        return this.f155044a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        byte b7 = cVar.f155044a;
        byte b8 = this.f155044a;
        if (b8 < b7) {
            return -1;
        }
        return b8 == b7 ? 0 : 1;
    }

    public void d() {
        this.f155044a = (byte) (this.f155044a - 1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f155044a;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Byte getValue() {
        return Byte.valueOf(this.f155044a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f155044a == ((c) obj).byteValue();
    }

    public void f() {
        this.f155044a = (byte) (this.f155044a + 1);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f155044a;
    }

    public void g(byte b7) {
        this.f155044a = b7;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void setValue(Number number) {
        this.f155044a = number.byteValue();
    }

    public int hashCode() {
        return this.f155044a;
    }

    public void i(byte b7) {
        this.f155044a = (byte) (this.f155044a - b7);
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f155044a;
    }

    public void k(Number number) {
        this.f155044a = (byte) (this.f155044a - number.byteValue());
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f155044a;
    }

    public Byte m() {
        return Byte.valueOf(byteValue());
    }

    public String toString() {
        return String.valueOf((int) this.f155044a);
    }

    public c(byte b7) {
        this.f155044a = b7;
    }

    public c(Number number) {
        this.f155044a = number.byteValue();
    }

    public c(String str) throws NumberFormatException {
        this.f155044a = Byte.parseByte(str);
    }
}
