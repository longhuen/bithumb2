package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.a;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final C1248b f142944A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C1248b f142945B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final C1248b f142946C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final C1248b f142947D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C1248b f142948E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C1248b f142949F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C1248b f142950G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C1248b f142951H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C1248b f142952I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C1248b f142953J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C1248b f142954K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C1248b f142955L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1248b f142956a = d.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1248b f142957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d<a.x> f142958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d<a.k> f142959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d<a.c.EnumC1212c> f142960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1248b f142961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1248b f142962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1248b f142963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1248b f142964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1248b f142965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C1248b f142966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C1248b f142967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d<a.j> f142968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C1248b f142969n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C1248b f142970o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C1248b f142971p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C1248b f142972q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C1248b f142973r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C1248b f142974s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C1248b f142975t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C1248b f142976u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C1248b f142977v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C1248b f142978w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C1248b f142979x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C1248b f142980y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C1248b f142981z;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.deserialization.b$b, reason: collision with other inner class name */
    public static class C1248b extends d<Boolean> {
        public C1248b(int i7) {
            super(i7, 1);
        }

        private static /* synthetic */ void f(int i7) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", "get"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.b.d
        @NotNull
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean d(int i7) {
            return Boolean.valueOf((i7 & (1 << this.f142983a)) != 0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.b.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f142983a;
            }
            return 0;
        }
    }

    private static class c<E extends i.a> extends d<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final E[] f142982c;

        public c(int i7, E[] eArr) {
            super(i7, g(eArr));
            this.f142982c = eArr;
        }

        private static /* synthetic */ void f(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        private static <E> int g(@NotNull E[] eArr) {
            if (eArr == null) {
                f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i7 = 31; i7 >= 0; i7--) {
                if (((1 << i7) & length) != 0) {
                    return i7 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.b.d
        @Nullable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public E d(int i7) {
            int i8 = (1 << this.f142984b) - 1;
            int i9 = this.f142983a;
            int i10 = (i7 & (i8 << i9)) >> i9;
            for (E e7 : this.f142982c) {
                if (e7.getNumber() == i10) {
                    return e7;
                }
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.b.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int e(E e7) {
            return e7.getNumber() << this.f142983a;
        }
    }

    public static abstract class d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f142983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f142984b;

        /* JADX WARN: Incorrect types in method signature: <E::Lkotlin/reflect/jvm/internal/impl/protobuf/i$a;>(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/b$d<*>;[TE;)Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/b$d<TE;>; */
        public static d a(d dVar, i.a[] aVarArr) {
            return new c(dVar.f142983a + dVar.f142984b, aVarArr);
        }

        public static C1248b b(d<?> dVar) {
            return new C1248b(dVar.f142983a + dVar.f142984b);
        }

        public static C1248b c() {
            return new C1248b(0);
        }

        public abstract E d(int i7);

        public abstract int e(E e7);

        private d(int i7, int i8) {
            this.f142983a = i7;
            this.f142984b = i8;
        }
    }

    static {
        C1248b c1248bC = d.c();
        f142957b = c1248bC;
        d<a.x> dVarA = d.a(c1248bC, a.x.values());
        f142958c = dVarA;
        d<a.k> dVarA2 = d.a(dVarA, a.k.values());
        f142959d = dVarA2;
        d<a.c.EnumC1212c> dVarA3 = d.a(dVarA2, a.c.EnumC1212c.values());
        f142960e = dVarA3;
        C1248b c1248bB = d.b(dVarA3);
        f142961f = c1248bB;
        C1248b c1248bB2 = d.b(c1248bB);
        f142962g = c1248bB2;
        C1248b c1248bB3 = d.b(c1248bB2);
        f142963h = c1248bB3;
        C1248b c1248bB4 = d.b(c1248bB3);
        f142964i = c1248bB4;
        C1248b c1248bB5 = d.b(c1248bB4);
        f142965j = c1248bB5;
        f142966k = d.b(c1248bB5);
        f142967l = d.b(dVarA);
        d<a.j> dVarA4 = d.a(dVarA2, a.j.values());
        f142968m = dVarA4;
        C1248b c1248bB6 = d.b(dVarA4);
        f142969n = c1248bB6;
        C1248b c1248bB7 = d.b(c1248bB6);
        f142970o = c1248bB7;
        C1248b c1248bB8 = d.b(c1248bB7);
        f142971p = c1248bB8;
        C1248b c1248bB9 = d.b(c1248bB8);
        f142972q = c1248bB9;
        C1248b c1248bB10 = d.b(c1248bB9);
        f142973r = c1248bB10;
        C1248b c1248bB11 = d.b(c1248bB10);
        f142974s = c1248bB11;
        f142975t = d.b(c1248bB11);
        C1248b c1248bB12 = d.b(dVarA4);
        f142976u = c1248bB12;
        C1248b c1248bB13 = d.b(c1248bB12);
        f142977v = c1248bB13;
        C1248b c1248bB14 = d.b(c1248bB13);
        f142978w = c1248bB14;
        C1248b c1248bB15 = d.b(c1248bB14);
        f142979x = c1248bB15;
        C1248b c1248bB16 = d.b(c1248bB15);
        f142980y = c1248bB16;
        C1248b c1248bB17 = d.b(c1248bB16);
        f142981z = c1248bB17;
        C1248b c1248bB18 = d.b(c1248bB17);
        f142944A = c1248bB18;
        C1248b c1248bB19 = d.b(c1248bB18);
        f142945B = c1248bB19;
        f142946C = d.b(c1248bB19);
        C1248b c1248bB20 = d.b(c1248bC);
        f142947D = c1248bB20;
        C1248b c1248bB21 = d.b(c1248bB20);
        f142948E = c1248bB21;
        f142949F = d.b(c1248bB21);
        C1248b c1248bB22 = d.b(dVarA2);
        f142950G = c1248bB22;
        C1248b c1248bB23 = d.b(c1248bB22);
        f142951H = c1248bB23;
        f142952I = d.b(c1248bB23);
        C1248b c1248bC2 = d.c();
        f142953J = c1248bC2;
        f142954K = d.b(c1248bC2);
        f142955L = d.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r5) {
        /*
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 1
            r2 = 0
            r3 = 2
            if (r5 == r1) goto L2b
            if (r5 == r3) goto L26
            r4 = 5
            if (r5 == r4) goto L2b
            r4 = 6
            if (r5 == r4) goto L21
            r4 = 8
            if (r5 == r4) goto L2b
            r4 = 9
            if (r5 == r4) goto L21
            r4 = 11
            if (r5 == r4) goto L2b
            java.lang.String r4 = "visibility"
            r0[r2] = r4
            goto L2f
        L21:
            java.lang.String r4 = "memberKind"
            r0[r2] = r4
            goto L2f
        L26:
            java.lang.String r4 = "kind"
            r0[r2] = r4
            goto L2f
        L2b:
            java.lang.String r4 = "modality"
            r0[r2] = r4
        L2f:
            java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags"
            r0[r1] = r2
            switch(r5) {
                case 3: goto L4a;
                case 4: goto L45;
                case 5: goto L45;
                case 6: goto L45;
                case 7: goto L40;
                case 8: goto L40;
                case 9: goto L40;
                case 10: goto L3b;
                case 11: goto L3b;
                default: goto L36;
            }
        L36:
            java.lang.String r5 = "getClassFlags"
            r0[r3] = r5
            goto L4e
        L3b:
            java.lang.String r5 = "getAccessorFlags"
            r0[r3] = r5
            goto L4e
        L40:
            java.lang.String r5 = "getPropertyFlags"
            r0[r3] = r5
            goto L4e
        L45:
            java.lang.String r5 = "getFunctionFlags"
            r0[r3] = r5
            goto L4e
        L4a:
            java.lang.String r5 = "getConstructorFlags"
            r0[r3] = r5
        L4e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.deserialization.b.a(int):void");
    }

    public static int b(boolean z7, @NotNull a.x xVar, @NotNull a.k kVar, boolean z8, boolean z9, boolean z10) {
        if (xVar == null) {
            a(10);
        }
        if (kVar == null) {
            a(11);
        }
        return f142957b.e(Boolean.valueOf(z7)) | f142959d.e(kVar) | f142958c.e(xVar) | f142950G.e(Boolean.valueOf(z8)) | f142951H.e(Boolean.valueOf(z9)) | f142952I.e(Boolean.valueOf(z10));
    }
}
