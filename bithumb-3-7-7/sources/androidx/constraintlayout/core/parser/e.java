package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class e extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f12918h;

    public e(char[] cArr) {
        super(cArr);
        this.f12918h = Float.NaN;
    }

    public static c J(char[] cArr) {
        return new e(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.c
    protected String H(int i7, int i8) {
        StringBuilder sb = new StringBuilder();
        b(sb, i7);
        float fO = o();
        int i9 = (int) fO;
        if (i9 == fO) {
            sb.append(i9);
        } else {
            sb.append(fO);
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    protected String I() {
        float fO = o();
        int i7 = (int) fO;
        if (i7 == fO) {
            return "" + i7;
        }
        return "" + fO;
    }

    public boolean K() {
        float fO = o();
        return ((float) ((int) fO)) == fO;
    }

    public void M(float f7) {
        this.f12918h = f7;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public float o() {
        if (Float.isNaN(this.f12918h)) {
            this.f12918h = Float.parseFloat(h());
        }
        return this.f12918h;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public int p() {
        if (Float.isNaN(this.f12918h)) {
            this.f12918h = Integer.parseInt(h());
        }
        return (int) this.f12918h;
    }

    public e(float f7) {
        super(null);
        this.f12918h = f7;
    }
}
