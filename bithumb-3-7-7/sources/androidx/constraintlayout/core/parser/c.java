package androidx.constraintlayout.core.parser;

import com.btckorea.bithumb.native_.presentation.wallet.fragment.WalletHistoryDepositDetailFragment;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static int f12910f = 80;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static int f12911g = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f12912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f12913b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f12914c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b f12915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12916e;

    public c(char[] cArr) {
        this.f12912a = cArr;
    }

    public boolean A() {
        return this.f12913b == -1;
    }

    public void B(b bVar) {
        this.f12915d = bVar;
    }

    public void C(long j7) {
        if (this.f12914c != Long.MAX_VALUE) {
            return;
        }
        this.f12914c = j7;
        if (g.f12922d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        b bVar = this.f12915d;
        if (bVar != null) {
            bVar.J(this);
        }
    }

    public void F(int i7) {
        this.f12916e = i7;
    }

    public void G(long j7) {
        this.f12913b = j7;
    }

    protected String H(int i7, int i8) {
        return "";
    }

    protected String I() {
        return "";
    }

    protected void b(StringBuilder sb, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            sb.append(' ');
        }
    }

    public String h() {
        String str = new String(this.f12912a);
        long j7 = this.f12914c;
        if (j7 != Long.MAX_VALUE) {
            long j8 = this.f12913b;
            if (j7 >= j8) {
                return str.substring((int) j8, ((int) j7) + 1);
            }
        }
        long j9 = this.f12913b;
        return str.substring((int) j9, ((int) j9) + 1);
    }

    public c i() {
        return this.f12915d;
    }

    protected String j() {
        if (!g.f12922d) {
            return "";
        }
        return t() + " -> ";
    }

    public long l() {
        return this.f12914c;
    }

    public float o() {
        if (this instanceof e) {
            return ((e) this).o();
        }
        return Float.NaN;
    }

    public int p() {
        if (this instanceof e) {
            return ((e) this).p();
        }
        return 0;
    }

    public int q() {
        return this.f12916e;
    }

    public long r() {
        return this.f12913b;
    }

    protected String t() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public String toString() {
        long j7 = this.f12913b;
        long j8 = this.f12914c;
        if (j7 > j8 || j8 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.f12913b + WalletHistoryDepositDetailFragment.f84427V4 + this.f12914c + ")";
        }
        return t() + " (" + this.f12913b + " : " + this.f12914c + ") <<" + new String(this.f12912a).substring((int) this.f12913b, ((int) this.f12914c) + 1) + ">>";
    }

    public boolean v() {
        return this.f12914c != Long.MAX_VALUE;
    }

    public boolean y() {
        return this.f12913b > -1;
    }
}
