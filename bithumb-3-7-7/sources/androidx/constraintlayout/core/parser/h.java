package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class h extends c {
    public h(char[] cArr) {
        super(cArr);
    }

    public static c J(char[] cArr) {
        return new h(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.c
    protected String H(int i7, int i8) {
        StringBuilder sb = new StringBuilder();
        b(sb, i7);
        sb.append("'");
        sb.append(h());
        sb.append("'");
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    protected String I() {
        return "'" + h() + "'";
    }
}
