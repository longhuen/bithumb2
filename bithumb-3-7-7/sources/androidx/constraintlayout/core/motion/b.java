package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.w;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f12121g = "TransitionLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f12122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f12125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f12127f;

    public b(b bVar) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12126e = null;
        this.f12122a = bVar.f12122a;
        this.f12123b = bVar.f12123b;
        this.f12124c = bVar.f12124c;
        this.f12125d = bVar.f12125d;
        this.f12126e = bVar.f12126e;
        this.f12127f = bVar.f12127f;
    }

    private static int b(int i7) {
        int i8 = (i7 & (~(i7 >> 31))) - 255;
        return (i8 & (i8 >> 31)) + 255;
    }

    public static String c(int i7) {
        return "#" + ("00000000" + Integer.toHexString(i7)).substring(r2.length() - 8);
    }

    public static int p(float f7, float f8, float f9) {
        float f10 = f7 * 6.0f;
        int i7 = (int) f10;
        float f11 = f10 - i7;
        float f12 = f9 * 255.0f;
        int i8 = (int) (((1.0f - f8) * f12) + 0.5f);
        int i9 = (int) (((1.0f - (f11 * f8)) * f12) + 0.5f);
        int i10 = (int) (((1.0f - ((1.0f - f11) * f8)) * f12) + 0.5f);
        int i11 = (int) (f12 + 0.5f);
        if (i7 == 0) {
            return ((i11 << 16) + (i10 << 8) + i8) | (-16777216);
        }
        if (i7 == 1) {
            return ((i9 << 16) + (i11 << 8) + i8) | (-16777216);
        }
        if (i7 == 2) {
            return ((i8 << 16) + (i11 << 8) + i10) | (-16777216);
        }
        if (i7 == 3) {
            return ((i8 << 16) + (i9 << 8) + i11) | (-16777216);
        }
        if (i7 == 4) {
            return ((i10 << 16) + (i8 << 8) + i11) | (-16777216);
        }
        if (i7 != 5) {
            return 0;
        }
        return ((i11 << 16) + (i8 << 8) + i9) | (-16777216);
    }

    public static int s(float f7, float f8, float f9, float f10) {
        int iB = b((int) (f7 * 255.0f));
        int iB2 = b((int) (f8 * 255.0f));
        return (iB << 16) | (b((int) (f10 * 255.0f)) << 24) | (iB2 << 8) | b((int) (f9 * 255.0f));
    }

    public void a(f fVar) {
        int i7 = this.f12123b;
        switch (i7) {
            case w.b.f12784i /* 900 */:
            case w.b.f12786k /* 902 */:
            case w.b.f12790o /* 906 */:
                fVar.J(this.f12122a, i7, this.f12124c);
                break;
            case 901:
            case w.b.f12789n /* 905 */:
                fVar.I(this.f12122a, i7, this.f12125d);
                break;
            case w.b.f12787l /* 903 */:
                fVar.K(this.f12122a, i7, this.f12126e);
                break;
            case w.b.f12788m /* 904 */:
                fVar.L(this.f12122a, i7, this.f12127f);
                break;
        }
    }

    public b d() {
        return new b(this);
    }

    public boolean e(b bVar) {
        int i7;
        if (bVar == null || (i7 = this.f12123b) != bVar.f12123b) {
            return false;
        }
        switch (i7) {
            case w.b.f12784i /* 900 */:
            case w.b.f12790o /* 906 */:
                if (this.f12124c == bVar.f12124c) {
                }
                break;
            case 901:
                if (this.f12125d == bVar.f12125d) {
                }
                break;
            case w.b.f12786k /* 902 */:
                if (this.f12124c == bVar.f12124c) {
                }
                break;
            case w.b.f12787l /* 903 */:
                if (this.f12124c == bVar.f12124c) {
                }
                break;
            case w.b.f12788m /* 904 */:
                if (this.f12127f == bVar.f12127f) {
                }
                break;
            case w.b.f12789n /* 905 */:
                if (this.f12125d == bVar.f12125d) {
                }
                break;
        }
        return false;
    }

    public boolean f() {
        return this.f12127f;
    }

    public int g() {
        return this.f12124c;
    }

    public float h() {
        return this.f12125d;
    }

    public int i() {
        return this.f12124c;
    }

    public int j(float[] fArr) {
        return (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    public String k() {
        return this.f12122a;
    }

    public String l() {
        return this.f12126e;
    }

    public int m() {
        return this.f12123b;
    }

    public float n() {
        switch (this.f12123b) {
            case w.b.f12784i /* 900 */:
                return this.f12124c;
            case 901:
                return this.f12125d;
            case w.b.f12786k /* 902 */:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case w.b.f12787l /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case w.b.f12788m /* 904 */:
                return this.f12127f ? 1.0f : 0.0f;
            case w.b.f12789n /* 905 */:
                return this.f12125d;
            default:
                return Float.NaN;
        }
    }

    public void o(float[] fArr) {
        switch (this.f12123b) {
            case w.b.f12784i /* 900 */:
                fArr[0] = this.f12124c;
                return;
            case 901:
                fArr[0] = this.f12125d;
                return;
            case w.b.f12786k /* 902 */:
                int i7 = (this.f12124c >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i7 / 255.0f;
                return;
            case w.b.f12787l /* 903 */:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case w.b.f12788m /* 904 */:
                fArr[0] = this.f12127f ? 1.0f : 0.0f;
                return;
            case w.b.f12789n /* 905 */:
                fArr[0] = this.f12125d;
                return;
            default:
                return;
        }
    }

    public boolean q() {
        int i7 = this.f12123b;
        return (i7 == 903 || i7 == 904 || i7 == 906) ? false : true;
    }

    public int r() {
        return this.f12123b != 902 ? 1 : 4;
    }

    public void t(boolean z7) {
        this.f12127f = z7;
    }

    public String toString() {
        String str = this.f12122a + ':';
        switch (this.f12123b) {
            case w.b.f12784i /* 900 */:
                return str + this.f12124c;
            case 901:
                return str + this.f12125d;
            case w.b.f12786k /* 902 */:
                return str + c(this.f12124c);
            case w.b.f12787l /* 903 */:
                return str + this.f12126e;
            case w.b.f12788m /* 904 */:
                return str + Boolean.valueOf(this.f12127f);
            case w.b.f12789n /* 905 */:
                return str + this.f12125d;
            default:
                return str + "????";
        }
    }

    public void u(float f7) {
        this.f12125d = f7;
    }

    public void v(int i7) {
        this.f12124c = i7;
    }

    public void w(f fVar, float[] fArr) {
        int i7 = this.f12123b;
        switch (i7) {
            case w.b.f12784i /* 900 */:
                fVar.J(this.f12122a, i7, (int) fArr[0]);
                return;
            case 901:
            case w.b.f12789n /* 905 */:
                fVar.I(this.f12122a, i7, fArr[0]);
                return;
            case w.b.f12786k /* 902 */:
                fVar.J(this.f12122a, this.f12123b, (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case w.b.f12787l /* 903 */:
            case w.b.f12790o /* 906 */:
                throw new RuntimeException("unable to interpolate " + this.f12122a);
            case w.b.f12788m /* 904 */:
                fVar.L(this.f12122a, i7, fArr[0] > 0.5f);
                return;
            default:
                return;
        }
    }

    public void x(String str) {
        this.f12126e = str;
    }

    public void y(Object obj) {
        switch (this.f12123b) {
            case w.b.f12784i /* 900 */:
            case w.b.f12790o /* 906 */:
                this.f12124c = ((Integer) obj).intValue();
                break;
            case 901:
                this.f12125d = ((Float) obj).floatValue();
                break;
            case w.b.f12786k /* 902 */:
                this.f12124c = ((Integer) obj).intValue();
                break;
            case w.b.f12787l /* 903 */:
                this.f12126e = (String) obj;
                break;
            case w.b.f12788m /* 904 */:
                this.f12127f = ((Boolean) obj).booleanValue();
                break;
            case w.b.f12789n /* 905 */:
                this.f12125d = ((Float) obj).floatValue();
                break;
        }
    }

    public void z(float[] fArr) {
        switch (this.f12123b) {
            case w.b.f12784i /* 900 */:
            case w.b.f12790o /* 906 */:
                this.f12124c = (int) fArr[0];
                return;
            case 901:
            case w.b.f12789n /* 905 */:
                this.f12125d = fArr[0];
                return;
            case w.b.f12786k /* 902 */:
                int iP = p(fArr[0], fArr[1], fArr[2]);
                this.f12124c = iP;
                this.f12124c = (b((int) (fArr[3] * 255.0f)) << 24) | (iP & 16777215);
                return;
            case w.b.f12787l /* 903 */:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case w.b.f12788m /* 904 */:
                this.f12127f = ((double) fArr[0]) > 0.5d;
                return;
            default:
                return;
        }
    }

    public b(String str, int i7, String str2) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12122a = str;
        this.f12123b = i7;
        this.f12126e = str2;
    }

    public b(String str, int i7, int i8) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12126e = null;
        this.f12122a = str;
        this.f12123b = i7;
        if (i7 == 901) {
            this.f12125d = i8;
        } else {
            this.f12124c = i8;
        }
    }

    public b(String str, int i7, float f7) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12126e = null;
        this.f12122a = str;
        this.f12123b = i7;
        this.f12125d = f7;
    }

    public b(String str, int i7, boolean z7) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12126e = null;
        this.f12122a = str;
        this.f12123b = i7;
        this.f12127f = z7;
    }

    public b(String str, int i7) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12126e = null;
        this.f12122a = str;
        this.f12123b = i7;
    }

    public b(String str, int i7, Object obj) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12126e = null;
        this.f12122a = str;
        this.f12123b = i7;
        y(obj);
    }

    public b(b bVar, Object obj) {
        this.f12124c = Integer.MIN_VALUE;
        this.f12125d = Float.NaN;
        this.f12126e = null;
        this.f12122a = bVar.f12122a;
        this.f12123b = bVar.f12123b;
        y(obj);
    }
}
