package com.raonsecure.oms.auth.o;

import android.database.Cursor;
import com.raonsecure.oms.asm.context.LocalFailCountContext;
import com.raonsecure.oms.asm.oms_rk;

/* JADX INFO: loaded from: classes5.dex */
public class oms_pb {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122545f = "signcounter";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f122546s = "khaccesstoken";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f122547u = "keyinfotbl";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f122548v = "aaid";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f122549x = "keyid";

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'X');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '\\');
        }
        return new String(cArr);
    }

    public static byte[] j(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex("aaid"));
    }

    public static String m() {
        return LocalFailCountContext.L("+}-n<jH{)m$jHD\rV\u0001A\u000e@\u001cM\u0004\u000f@\u000f\tN\u0001KHm$`*\u0007Q\u0006Ha'{Ha=c$\u000f+`&|<})f&{HN\tF\fp\u000e@\u001aJ\u0001H\u0006D\rVH}-i-}-a+j;\u000f\tZ\u001cG\rA\u001cF\u000bN\u001c@\u001a[\nC@N\tF\f\u0006H`&\u000f,j$j<jHl)|+n,jDD\rV\u0001KHm$`*\u000f&`<\u000f&z$cD\u000f\u0003G\tL\u000bJ\u001b\\\u001c@\u0003J\u0006\u000f*c'mD\u000f\u001bF\u000fA\u000b@\u001dA\u001cJ\u001a\u000f!a<j/j:\u000f&`<\u000f&z$cD\u000f+`&|<})f&{H\\\u0019C\u0001[\rp\tZ\u001c@\u0001A\fJ\u0010p\u001bF\u000fA\u000b@\u001dA\u001cJ\u001a[\nC7\u001eH\u007f:f%n:vHd-vH\u0007\tN\u0001KD\u000f\u0003J\u0011F\f\u0006A\u0014");
    }

    public static String L() {
        return oms_rk.L("\u0019\u0011\u0012\u0013}\u0017\u001c\u0001\u0011\u0006}\n\u001bc\u0018\u001b\u0014\u0010\t\u0010}(8:4-;,)!1");
    }

    public static byte[] m(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex("keyid"));
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m718L(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(f122546s));
    }

    public static int L(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122545f));
    }
}
