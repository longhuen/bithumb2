package com.softsecurity.transkey.pattern.zhanghai;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'j' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f127062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ n[] f127063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f127064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f127065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f127066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f127067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f127068k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f127069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f127070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f127071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f127072d;

    static {
        String strH = com.softsecurity.transkey.util.a.h("Xa}d");
        String strA = com.softsecurity.transkey.sha.b.a("\u001c\u00029\u0007x\u00116P-\u001e4\u001f;\u001bx\u00009\u0004,\u0015*\u001e");
        c cVar = c.f127020f;
        d dVar = d.f127025d;
        n nVar = new n(strH, 0, strA, cVar, dVar, true);
        f127067j = nVar;
        String strH2 = com.softsecurity.transkey.util.a.h("Xa}dH|s@t|ng");
        String strA2 = com.softsecurity.transkey.sha.b.a("$7\u001fx#0\u001f*\u0004");
        c cVar2 = c.f127021g;
        boolean z7 = true;
        n nVar2 = new n(strH2, 1, strA2, cVar2, dVar, z7);
        f127068k = nVar2;
        n nVar3 = new n(com.softsecurity.transkey.util.a.h("WnrkE}\u007fuw"), 2, com.softsecurity.transkey.sha.b.a("\b\u0011,\u0004=\u00026P*\u0015;\u001f*\u0014=\u0014"), cVar2, d.f127026e, false);
        f127064g = nVar3;
        String strH3 = com.softsecurity.transkey.util.a.h("Ps}zzn~");
        String strA3 = com.softsecurity.transkey.sha.b.a("4*\u0011/P,\u0018=P(\u0011,\u0004=\u00026P9\u00179\u00196P,\u001fx\u00137\u001e>\u0019*\u001d");
        d dVar2 = d.f127028g;
        n nVar4 = new n(strH3, 3, strA3, cVar, dVar2, z7);
        f127062e = nVar4;
        n nVar5 = new n(com.softsecurity.transkey.util.a.h("_|ruuaqDn|rt"), 4, com.softsecurity.transkey.sha.b.a("'*\u001f6\u0017x\u00009\u0004,\u0015*\u001etP(\u001c=\u0011+\u0015x\u0002=\u0004*\t"), cVar, dVar2, z7);
        f127066i = nVar5;
        n nVar6 = new n(com.softsecurity.transkey.util.a.h("_|ruuaqPsanv\u007fg"), 5, com.softsecurity.transkey.sha.b.a(")7\u0005*P6\u0015/P-\u001e4\u001f;\u001bx\u00009\u0004,\u0015*\u001e"), cVar, d.f127024c, false);
        f127065h = nVar6;
        f127063f = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6};
    }

    private /* synthetic */ n(String str, int i7, String str2, c cVar, d dVar, boolean z7) {
        this.f127071c = str2;
        this.f127069a = cVar;
        this.f127070b = dVar;
        this.f127072d = z7;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f127063f.clone();
    }
}
