package androidx.emoji2.text.flatbuffer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import kotlin.K0;
import kotlin.text.S;
import kotlin.w0;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffers {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f21439A = 26;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f21440B = 36;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final p f21441C = new C1948a(new byte[]{0}, 1);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final /* synthetic */ boolean f21442D = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21443a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21444b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21445c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21446d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21447e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f21448f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21449g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f21450h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f21451i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f21452j = 9;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f21453k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f21454l = 11;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f21455m = 12;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f21456n = 13;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f21457o = 14;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f21458p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f21459q = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f21460r = 17;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f21461s = 18;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f21462t = 19;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f21463u = 20;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f21464v = 21;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f21465w = 22;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f21466x = 23;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f21467y = 24;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f21468z = 25;

    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String str) {
            super(str);
        }
    }

    public static class a extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final a f21469e = new a(FlexBuffers.f21441C, 1, 1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ boolean f21470f = false;

        a(p pVar, int i7, int i8) {
            super(pVar, i7, i8);
        }

        public static a d() {
            return f21469e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb) {
            sb.append(S.f144673b);
            sb.append(this.f21474a.f(this.f21475b, b()));
            sb.append(S.f144673b);
            return sb;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.g
        public /* bridge */ /* synthetic */ int b() {
            return super.b();
        }

        public ByteBuffer c() {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f21474a.e());
            byteBufferWrap.position(this.f21475b);
            byteBufferWrap.limit(this.f21475b + b());
            return byteBufferWrap.asReadOnlyBuffer().slice();
        }

        public byte e(int i7) {
            return this.f21474a.get(this.f21475b + i7);
        }

        public byte[] f() {
            int iB = b();
            byte[] bArr = new byte[iB];
            for (int i7 = 0; i7 < iB; i7++) {
                bArr[i7] = this.f21474a.get(this.f21475b + i7);
            }
            return bArr;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public String toString() {
            return this.f21474a.f(this.f21475b, b());
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final b f21471d = new b(FlexBuffers.f21441C, 0, 0);

        b(p pVar, int i7, int i8) {
            super(pVar, i7, i8);
        }

        public static b d() {
            return f21471d;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }

        int c(byte[] bArr) {
            byte b7;
            byte b8;
            int i7 = this.f21475b;
            int i8 = 0;
            do {
                b7 = this.f21474a.get(i7);
                b8 = bArr[i8];
                if (b7 == 0) {
                    return b7 - b8;
                }
                i7++;
                i8++;
                if (i8 == bArr.length) {
                    return b7 - b8;
                }
            } while (b7 == b8);
            return b7 - b8;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f21475b == this.f21475b && bVar.f21476c == this.f21476c;
        }

        public int hashCode() {
            return this.f21475b ^ this.f21476c;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public String toString() {
            int i7 = this.f21475b;
            while (this.f21474a.get(i7) != 0) {
                i7++;
            }
            int i8 = this.f21475b;
            return this.f21474a.f(i8, i7 - i8);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f21472a;

        c(h hVar) {
            this.f21472a = hVar;
        }

        public b a(int i7) {
            if (i7 >= b()) {
                return b.f21471d;
            }
            h hVar = this.f21472a;
            int i8 = hVar.f21475b + (i7 * hVar.f21476c);
            h hVar2 = this.f21472a;
            p pVar = hVar2.f21474a;
            return new b(pVar, FlexBuffers.i(pVar, i8, hVar2.f21476c), 1);
        }

        public int b() {
            return this.f21472a.b();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i7 = 0; i7 < this.f21472a.b(); i7++) {
                this.f21472a.d(i7).z(sb);
                if (i7 != this.f21472a.b() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static class d extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final d f21473f = new d(FlexBuffers.f21441C, 1, 1);

        d(p pVar, int i7, int i8) {
            super(pVar, i7, i8);
        }

        private int f(c cVar, byte[] bArr) {
            int iB = cVar.b() - 1;
            int i7 = 0;
            while (i7 <= iB) {
                int i8 = (i7 + iB) >>> 1;
                int iC = cVar.a(i8).c(bArr);
                if (iC < 0) {
                    i7 = i8 + 1;
                } else {
                    if (iC <= 0) {
                        return i8;
                    }
                    iB = i8 - 1;
                }
            }
            return -(i7 + 1);
        }

        public static d g() {
            return f21473f;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.j, androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb) {
            sb.append("{ ");
            c cVarJ = j();
            int iB = b();
            j jVarK = k();
            for (int i7 = 0; i7 < iB; i7++) {
                sb.append(S.f144673b);
                sb.append(cVarJ.a(i7).toString());
                sb.append("\" : ");
                sb.append(jVarK.d(i7).toString());
                if (i7 != iB - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        public f h(String str) {
            return i(str.getBytes(StandardCharsets.UTF_8));
        }

        public f i(byte[] bArr) {
            c cVarJ = j();
            int iB = cVarJ.b();
            int iF = f(cVarJ, bArr);
            return (iF < 0 || iF >= iB) ? f.f21477f : d(iF);
        }

        public c j() {
            int i7 = this.f21475b - (this.f21476c * 3);
            p pVar = this.f21474a;
            int i8 = FlexBuffers.i(pVar, i7, this.f21476c);
            p pVar2 = this.f21474a;
            int i9 = this.f21476c;
            return new c(new h(pVar, i8, FlexBuffers.n(pVar2, i7 + i9, i9), 4));
        }

        public j k() {
            return new j(this.f21474a, this.f21475b, this.f21476c);
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        p f21474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21476c;

        e(p pVar, int i7, int i8) {
            this.f21474a = pVar;
            this.f21475b = i7;
            this.f21476c = i8;
        }

        public abstract StringBuilder a(StringBuilder sb);

        public String toString() {
            return a(new StringBuilder(128)).toString();
        }
    }

    public static class f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final f f21477f = new f(FlexBuffers.f21441C, 0, 1, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f21478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21482e;

        f(p pVar, int i7, int i8, int i9) {
            this(pVar, i7, i8, 1 << (i9 & 3), i9 >> 2);
        }

        public a b() {
            if (!m() && !v()) {
                return a.d();
            }
            p pVar = this.f21478a;
            return new a(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
        }

        public boolean c() {
            return n() ? this.f21478a.get(this.f21479b) != 0 : j() != 0;
        }

        public double d() {
            int i7 = this.f21482e;
            if (i7 == 3) {
                return FlexBuffers.m(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 1) {
                return FlexBuffers.n(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 != 2) {
                if (i7 == 5) {
                    return Double.parseDouble(i());
                }
                if (i7 == 6) {
                    p pVar = this.f21478a;
                    return FlexBuffers.n(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
                }
                if (i7 == 7) {
                    p pVar2 = this.f21478a;
                    return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f21479b, this.f21480c), this.f21481d);
                }
                if (i7 == 8) {
                    p pVar3 = this.f21478a;
                    return FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f21479b, this.f21480c), this.f21481d);
                }
                if (i7 == 10) {
                    return k().b();
                }
                if (i7 != 26) {
                    return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
            }
            return FlexBuffers.p(this.f21478a, this.f21479b, this.f21480c);
        }

        public int e() {
            long jP;
            int i7 = this.f21482e;
            if (i7 == 1) {
                return FlexBuffers.n(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 2) {
                jP = FlexBuffers.p(this.f21478a, this.f21479b, this.f21480c);
            } else {
                if (i7 == 3) {
                    return (int) FlexBuffers.m(this.f21478a, this.f21479b, this.f21480c);
                }
                if (i7 == 5) {
                    return Integer.parseInt(i());
                }
                if (i7 == 6) {
                    p pVar = this.f21478a;
                    return FlexBuffers.n(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
                }
                if (i7 != 7) {
                    if (i7 == 8) {
                        p pVar2 = this.f21478a;
                        return (int) FlexBuffers.m(pVar2, FlexBuffers.i(pVar2, this.f21479b, this.f21480c), this.f21481d);
                    }
                    if (i7 == 10) {
                        return k().b();
                    }
                    if (i7 != 26) {
                        return 0;
                    }
                    return FlexBuffers.n(this.f21478a, this.f21479b, this.f21480c);
                }
                p pVar3 = this.f21478a;
                jP = FlexBuffers.p(pVar3, FlexBuffers.i(pVar3, this.f21479b, this.f21480c), this.f21480c);
            }
            return (int) jP;
        }

        public b f() {
            if (!r()) {
                return b.d();
            }
            p pVar = this.f21478a;
            return new b(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
        }

        public long g() {
            int i7 = this.f21482e;
            if (i7 == 1) {
                return FlexBuffers.o(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 2) {
                return FlexBuffers.p(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 3) {
                return (long) FlexBuffers.m(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 5) {
                try {
                    return Long.parseLong(i());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i7 == 6) {
                p pVar = this.f21478a;
                return FlexBuffers.o(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
            }
            if (i7 == 7) {
                p pVar2 = this.f21478a;
                return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f21479b, this.f21480c), this.f21480c);
            }
            if (i7 == 8) {
                p pVar3 = this.f21478a;
                return (long) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f21479b, this.f21480c), this.f21481d);
            }
            if (i7 == 10) {
                return k().b();
            }
            if (i7 != 26) {
                return 0L;
            }
            return FlexBuffers.n(this.f21478a, this.f21479b, this.f21480c);
        }

        public d h() {
            if (!s()) {
                return d.g();
            }
            p pVar = this.f21478a;
            return new d(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
        }

        public String i() {
            if (v()) {
                int i7 = FlexBuffers.i(this.f21478a, this.f21479b, this.f21480c);
                p pVar = this.f21478a;
                int i8 = this.f21481d;
                return this.f21478a.f(i7, (int) FlexBuffers.p(pVar, i7 - i8, i8));
            }
            if (!r()) {
                return "";
            }
            int i9 = FlexBuffers.i(this.f21478a, this.f21479b, this.f21481d);
            int i10 = i9;
            while (this.f21478a.get(i10) != 0) {
                i10++;
            }
            return this.f21478a.f(i9, i10 - i9);
        }

        public long j() {
            int i7 = this.f21482e;
            if (i7 == 2) {
                return FlexBuffers.p(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 1) {
                return FlexBuffers.o(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 3) {
                return (long) FlexBuffers.m(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 10) {
                return k().b();
            }
            if (i7 == 26) {
                return FlexBuffers.n(this.f21478a, this.f21479b, this.f21480c);
            }
            if (i7 == 5) {
                return Long.parseLong(i());
            }
            if (i7 == 6) {
                p pVar = this.f21478a;
                return FlexBuffers.o(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
            }
            if (i7 == 7) {
                p pVar2 = this.f21478a;
                return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f21479b, this.f21480c), this.f21481d);
            }
            if (i7 != 8) {
                return 0L;
            }
            p pVar3 = this.f21478a;
            return (long) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f21479b, this.f21480c), this.f21480c);
        }

        public j k() {
            if (y()) {
                p pVar = this.f21478a;
                return new j(pVar, FlexBuffers.i(pVar, this.f21479b, this.f21480c), this.f21481d);
            }
            int i7 = this.f21482e;
            if (i7 == 15) {
                p pVar2 = this.f21478a;
                return new h(pVar2, FlexBuffers.i(pVar2, this.f21479b, this.f21480c), this.f21481d, 4);
            }
            if (!FlexBuffers.k(i7)) {
                return j.c();
            }
            p pVar3 = this.f21478a;
            return new h(pVar3, FlexBuffers.i(pVar3, this.f21479b, this.f21480c), this.f21481d, FlexBuffers.r(this.f21482e));
        }

        public int l() {
            return this.f21482e;
        }

        public boolean m() {
            return this.f21482e == 25;
        }

        public boolean n() {
            return this.f21482e == 26;
        }

        public boolean o() {
            int i7 = this.f21482e;
            return i7 == 3 || i7 == 8;
        }

        public boolean p() {
            int i7 = this.f21482e;
            return i7 == 1 || i7 == 6;
        }

        public boolean q() {
            return p() || x();
        }

        public boolean r() {
            return this.f21482e == 4;
        }

        public boolean s() {
            return this.f21482e == 9;
        }

        public boolean t() {
            return this.f21482e == 0;
        }

        public String toString() {
            return z(new StringBuilder(128)).toString();
        }

        public boolean u() {
            return q() || o();
        }

        public boolean v() {
            return this.f21482e == 5;
        }

        public boolean w() {
            return FlexBuffers.k(this.f21482e);
        }

        public boolean x() {
            int i7 = this.f21482e;
            return i7 == 2 || i7 == 7;
        }

        public boolean y() {
            int i7 = this.f21482e;
            return i7 == 10 || i7 == 9;
        }

        StringBuilder z(StringBuilder sb) {
            int i7 = this.f21482e;
            if (i7 != 36) {
                switch (i7) {
                    case 0:
                        sb.append(OPBioAuthKeyManager.f123414o);
                        return sb;
                    case 1:
                    case 6:
                        sb.append(g());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(j());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(d());
                        return sb;
                    case 4:
                        b bVarF = f();
                        sb.append(S.f144673b);
                        StringBuilder sbA = bVarF.a(sb);
                        sbA.append(S.f144673b);
                        return sbA;
                    case 5:
                        sb.append(S.f144673b);
                        sb.append(i());
                        sb.append(S.f144673b);
                        return sb;
                    case 9:
                        return h().a(sb);
                    case 10:
                        return k().a(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException("not_implemented:" + this.f21482e);
                    case 25:
                        return b().a(sb);
                    case 26:
                        sb.append(c());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(k());
            return sb;
        }

        f(p pVar, int i7, int i8, int i9, int i10) {
            this.f21478a = pVar;
            this.f21479b = i7;
            this.f21480c = i8;
            this.f21481d = i9;
            this.f21482e = i10;
        }
    }

    private static abstract class g extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final int f21483d;

        g(p pVar, int i7, int i8) {
            super(pVar, i7, i8);
            this.f21483d = FlexBuffers.n(this.f21474a, i7 - i8, i8);
        }

        public int b() {
            return this.f21483d;
        }
    }

    public static class h extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final h f21484g = new h(FlexBuffers.f21441C, 1, 1, 1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f21485f;

        h(p pVar, int i7, int i8, int i9) {
            super(pVar, i7, i8);
            this.f21485f = i9;
        }

        public static h f() {
            return f21484g;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.j
        public f d(int i7) {
            if (i7 >= b()) {
                return f.f21477f;
            }
            return new f(this.f21474a, this.f21475b + (i7 * this.f21476c), this.f21476c, 1, this.f21485f);
        }

        public int g() {
            return this.f21485f;
        }

        public boolean h() {
            return this == f21484g;
        }
    }

    static class i {
        i() {
        }

        static int a(byte b7) {
            return b7 & w0.f144910d;
        }

        static long b(int i7) {
            return ((long) i7) & 4294967295L;
        }

        static int c(short s7) {
            return s7 & K0.f139875d;
        }
    }

    public static class j extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final j f21486e = new j(FlexBuffers.f21441C, 1, 1);

        j(p pVar, int i7, int i8) {
            super(pVar, i7, i8);
        }

        public static j c() {
            return f21486e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb) {
            sb.append("[ ");
            int iB = b();
            for (int i7 = 0; i7 < iB; i7++) {
                d(i7).z(sb);
                if (i7 != iB - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.g
        public /* bridge */ /* synthetic */ int b() {
            return super.b();
        }

        public f d(int i7) {
            long jB = b();
            long j7 = i7;
            if (j7 >= jB) {
                return f.f21477f;
            }
            return new f(this.f21474a, this.f21475b + (i7 * this.f21476c), this.f21476c, i.a(this.f21474a.get((int) (((long) this.f21475b) + (jB * ((long) this.f21476c)) + j7))));
        }

        public boolean e() {
            return this == f21486e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public static f g(p pVar) {
        int iA = pVar.a();
        byte b7 = pVar.get(iA - 1);
        int i7 = iA - 2;
        return new f(pVar, i7 - b7, b7, i.a(pVar.get(i7)));
    }

    @Deprecated
    public static f h(ByteBuffer byteBuffer) {
        return g(byteBuffer.hasArray() ? new C1948a(byteBuffer.array(), byteBuffer.limit()) : new androidx.emoji2.text.flatbuffer.d(byteBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(p pVar, int i7, int i8) {
        return (int) (((long) i7) - p(pVar, i7, i8));
    }

    static boolean j(int i7) {
        return i7 <= 3 || i7 == 26;
    }

    static boolean k(int i7) {
        return (i7 >= 11 && i7 <= 15) || i7 == 36;
    }

    static boolean l(int i7) {
        return (i7 >= 1 && i7 <= 4) || i7 == 26;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double m(p pVar, int i7, int i8) {
        if (i8 == 4) {
            return pVar.getFloat(i7);
        }
        if (i8 != 8) {
            return -1.0d;
        }
        return pVar.getDouble(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(p pVar, int i7, int i8) {
        return (int) o(pVar, i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long o(p pVar, int i7, int i8) {
        int i9;
        if (i8 == 1) {
            i9 = pVar.get(i7);
        } else if (i8 == 2) {
            i9 = pVar.getShort(i7);
        } else {
            if (i8 != 4) {
                if (i8 != 8) {
                    return -1L;
                }
                return pVar.getLong(i7);
            }
            i9 = pVar.getInt(i7);
        }
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long p(p pVar, int i7, int i8) {
        if (i8 == 1) {
            return i.a(pVar.get(i7));
        }
        if (i8 == 2) {
            return i.c(pVar.getShort(i7));
        }
        if (i8 == 4) {
            return i.b(pVar.getInt(i7));
        }
        if (i8 != 8) {
            return -1L;
        }
        return pVar.getLong(i7);
    }

    static int q(int i7, int i8) {
        if (i8 == 0) {
            return i7 + 10;
        }
        if (i8 == 2) {
            return i7 + 15;
        }
        if (i8 == 3) {
            return i7 + 18;
        }
        if (i8 != 4) {
            return 0;
        }
        return i7 + 21;
    }

    static int r(int i7) {
        return i7 - 10;
    }
}
