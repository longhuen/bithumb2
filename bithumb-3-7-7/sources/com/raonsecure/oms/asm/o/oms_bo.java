package com.raonsecure.oms.asm.o;

import android.database.Cursor;
import com.raonsecure.oms.auth.o.oms_ub;
import com.raonsecure.oms.bioserver.context.oms_k;

/* JADX INFO: loaded from: classes5.dex */
public class oms_bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f122261a = "icon";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f122262b = "attestationtypes";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f122263c = "attachmenthint";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f122264e = "hassettings";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122265f = "authenticatorinfotbl";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f122266h = "userverification";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f122267i = "keyprotection";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f122268j = "isroamingauthenticator";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f122269k = "authenticatortype";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f122270l = "tcpngs";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f122271m = "authenticationalg";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f122272n = "assertionscheme";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f122273o = "description";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f122274q = "title";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f122275r = "tccontenttype";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f122276s = "asmversions";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f122277t = "tcdisplay";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f122278u = "supportedextensionids";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f122279v = "matcherprotection";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f122280w = "issecondfactoronly";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f122281x = "authenticatorindex";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f122282y = "isuserenrolled";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f122283z = "aaid";

    public static String B(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("title"));
    }

    /* JADX INFO: renamed from: C, reason: collision with other method in class */
    public static short m551C(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("authenticatorindex"));
    }

    public static String F(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("authenticatortype"));
    }

    public static String I(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122272n));
    }

    public static String K(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122278u));
    }

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'S');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '0');
        }
        return new String(cArr);
    }

    public static String M(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122276s));
    }

    public static String b(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122261a));
    }

    public static String e(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122262b));
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public static short m558j(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex(f122263c));
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static short m560m(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("authenticationalg"));
    }

    public static String C(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122275r));
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public static boolean m553F(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122282y)) == 1;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static String m554L(Cursor cursor) {
        cursor.getBlob(cursor.getColumnIndex("aaid"));
        return cursor.getString(cursor.getColumnIndex("aaid"));
    }

    /* JADX INFO: renamed from: M, reason: collision with other method in class */
    public static short m557M(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("tcdisplay"));
    }

    public static String j(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122273o));
    }

    public static String m() {
        return oms_ub.L("a=g.v*\u0002;c-n*\u0002\u000eW\u001bJ\nL\u001bK\fC\u001bM\u001dK\u0001D\u0000V\rNO\nOC\u000eK\u000b\u0002;g7vOl vOl:n#\u000eOC\u001aV\u0007G\u0001V\u0006A\u000eV\u0000P\u0006L\u000bG\u0017\u0002<j p;\u0002!m;\u0002!w#nC\u0002\u000eQ\u0002T\nP\u001cK\u0000L\u001c\u0002;g7vOl vOl:n#\u000eOK\u001cW\u001cG\u001dG\u0001P\u0000N\u0003G\u000b\u0002&l;g(g=\u0002!m;\u0002!w#nC\u0002\u0007C\u001cQ\nV\u001bK\u0001E\u001c\u0002&l;g(g=\u0002!m;\u0002!w#nC\u0002\u000eQ\u001cG\u001dV\u0006M\u0001Q\fJ\nO\n\u0002;g7vOl vOl:n#\u000eOC\u001aV\u0007G\u0001V\u0006A\u000eV\u0006M\u0001C\u0003EOq'm=vOl vOl:n#\u000eOC\u001bV\nQ\u001bC\u001bK\u0000L\u001b[\u001fG\u001c\u0002;g7vOl vOl:n#\u000eOW\u001cG\u001dT\nP\u0006D\u0006A\u000eV\u0006M\u0001\u0002&l;g(g=\u0002!m;\u0002!w#nC\u0002\u0004G\u0016R\u001dM\u001bG\fV\u0006M\u0001\u0002<j p;\u0002!m;\u0002!w#nC\u0002\u0002C\u001bA\u0007G\u001dR\u001dM\u001bG\fV\u0006M\u0001\u0002<j p;\u0002!m;\u0002!w#nC\u0002\u000eV\u001bC\fJ\u0002G\u0001V\u0007K\u0001VOq'm=vOl vOl:n#\u000eOK\u001cQ\nA\u0000L\u000bD\u000eA\u001bM\u001dM\u0001N\u0016\u0002&l;g(g=\u0002!m;\u0002!w#nC\u0002\u0006Q\u001dM\u000eO\u0006L\bC\u001aV\u0007G\u0001V\u0006A\u000eV\u0000POk!v*e*pOl vOl:n#\u000eOQ\u001aR\u001fM\u001dV\nF\nZ\u001bG\u0001Q\u0006M\u0001K\u000bQOv*z;\u000eOV\fF\u0006Q\u001fN\u000e[Oq'm=vOl vOl:n#\u000eOV\fA\u0000L\u001bG\u0001V\u001b[\u001fGOv*z;\u000eOV\fR\u0001E\u001c\u0002;g7vC\u0002\u001bK\u001bN\n\u0002;g7vC\u0002\u000bG\u001cA\u001dK\u001fV\u0006M\u0001\u0002;g7vC\u0002\u0006A\u0000LOv*z;\u000eOa l<v=c&l;\u0002\u001cS\u0003K\u001bG0C\u001aV\u0000K\u0001F\nZ0C\u001aV\u0007G\u0001V\u0006A\u000eV\u0000P\u001b@\u0003}^\u0002?p&o.p6\u0002$g6\u0002GC\u000eK\u000b\u000bF\u0019");
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public static short m552F(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("matcherprotection"));
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public static boolean m559j(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122268j)) == 1;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static boolean m561m(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122280w)) == 1;
    }

    public static String L() {
        return oms_k.L("h\u0000c\u0002\f\u0006m\u0010`\u0017\f\u001bjri\ne\u0001x\u0001\f3Y&D7B&E1M&C E<J=X0@");
    }

    public static String m(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122270l));
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static boolean m556L(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122264e)) == 1;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static short m555L(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("keyprotection"));
    }

    public static int L(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex("userverification"));
    }
}
