package com.ahnlab.v3mobileplus.interfaces.parser.json;

import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f33565f = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33566a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected char f33567b = 'i';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i[] f33568c = new i[200];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33569d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Appendable f33570e;

    public q(Appendable appendable) {
        this.f33570e = appendable;
    }

    private q a(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null pointer");
        }
        char c7 = this.f33567b;
        if (c7 != 'o' && c7 != 'a') {
            throw new JSONException("Value out of sequence.");
        }
        try {
            if (this.f33566a && c7 == 'a') {
                this.f33570e.append(',');
            }
            this.f33570e.append(str);
            if (this.f33567b == 'o') {
                this.f33567b = 'k';
            }
            this.f33566a = true;
            return this;
        } catch (IOException e7) {
            throw new JSONException(e7);
        }
    }

    private q c(char c7, char c8) throws JSONException {
        if (this.f33567b != c7) {
            throw new JSONException(c7 == 'a' ? "Misplaced endArray." : "Misplaced endObject.");
        }
        h(c7);
        try {
            this.f33570e.append(c8);
            this.f33566a = true;
            return this;
        } catch (IOException e7) {
            throw new JSONException(e7);
        }
    }

    private void h(char c7) throws JSONException {
        int i7 = this.f33569d;
        if (i7 <= 0) {
            throw new JSONException("Nesting error.");
        }
        i[] iVarArr = this.f33568c;
        char c8 = 'k';
        if ((iVarArr[i7 + (-1)] == null ? 'a' : 'k') != c7) {
            throw new JSONException("Nesting error.");
        }
        int i8 = i7 - 1;
        this.f33569d = i8;
        if (i8 == 0) {
            c8 = 'd';
        } else if (iVarArr[i7 - 2] == null) {
            c8 = 'a';
        }
        this.f33567b = c8;
    }

    private void i(i iVar) throws JSONException {
        int i7 = this.f33569d;
        if (i7 >= 200) {
            throw new JSONException("Nesting too deep.");
        }
        this.f33568c[i7] = iVar;
        this.f33567b = iVar == null ? 'a' : 'k';
        this.f33569d = i7 + 1;
    }

    public static String n(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return OPBioAuthKeyManager.f123414o;
        }
        if (!(obj instanceof n)) {
            if (!(obj instanceof Number)) {
                return ((obj instanceof Boolean) || (obj instanceof i) || (obj instanceof f)) ? obj.toString() : obj instanceof Map ? new i((Map<?, ?>) obj).toString() : obj instanceof Collection ? new f((Collection<?>) obj).toString() : obj.getClass().isArray() ? new f(obj).toString() : obj instanceof Enum ? i.N0(((Enum) obj).name()) : i.N0(obj.toString());
            }
            String strL = i.L((Number) obj);
            return i.f33546d.matcher(strL).matches() ? strL : i.N0(strL);
        }
        try {
            String strA = ((n) obj).a();
            if (strA != null) {
                return strA;
            }
            throw new JSONException("Bad value from toJSONString: " + strA);
        } catch (Exception e7) {
            throw new JSONException(e7);
        }
    }

    public q b() throws JSONException {
        char c7 = this.f33567b;
        if (c7 != 'i' && c7 != 'o' && c7 != 'a') {
            throw new JSONException("Misplaced array.");
        }
        i(null);
        a("[");
        this.f33566a = false;
        return this;
    }

    public q d() throws JSONException {
        return c('a', ']');
    }

    public q e() throws JSONException {
        return c('k', '}');
    }

    public q f(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (this.f33567b != 'k') {
            throw new JSONException("Misplaced key.");
        }
        try {
            i iVar = this.f33568c[this.f33569d - 1];
            if (iVar.y(str)) {
                throw new JSONException("Duplicate key \"" + str + "\"");
            }
            iVar.H0(str, true);
            if (this.f33566a) {
                this.f33570e.append(',');
            }
            this.f33570e.append(i.N0(str));
            this.f33570e.append(':');
            this.f33566a = false;
            this.f33567b = 'o';
            return this;
        } catch (IOException e7) {
            throw new JSONException(e7);
        }
    }

    public q g() throws JSONException {
        if (this.f33567b == 'i') {
            this.f33567b = 'o';
        }
        char c7 = this.f33567b;
        if (c7 != 'o' && c7 != 'a') {
            throw new JSONException("Misplaced object.");
        }
        a("{");
        i(new i());
        this.f33566a = false;
        return this;
    }

    public q j(double d7) throws JSONException {
        return l(Double.valueOf(d7));
    }

    public q k(long j7) throws JSONException {
        return a(Long.toString(j7));
    }

    public q l(Object obj) throws JSONException {
        return a(n(obj));
    }

    public q m(boolean z7) throws JSONException {
        return a(z7 ? "true" : "false");
    }
}
