package androidx.profileinstaller;

import androidx.annotation.b0;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f26011a = {oms_ab.f122604t, oms_ab.f122601o, 53, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final byte[] f26012b = {oms_ab.f122604t, oms_ab.f122601o, oms_ab.f122604t, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final byte[] f26013c = {oms_ab.f122604t, oms_ab.f122604t, 57, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f26014d = {oms_ab.f122604t, oms_ab.f122604t, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final byte[] f26015e = {oms_ab.f122604t, oms_ab.f122604t, oms_ab.f122601o, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final byte[] f26016f = {oms_ab.f122604t, oms_ab.f122604t, oms_ab.f122601o, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final byte[] f26017g = {oms_ab.f122604t, oms_ab.f122604t, 50, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f26018h = 24;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f26019i = 33;

    private r() {
    }

    static String a(byte[] bArr) {
        return (Arrays.equals(bArr, f26015e) || Arrays.equals(bArr, f26014d)) ? ":" : "!";
    }
}
