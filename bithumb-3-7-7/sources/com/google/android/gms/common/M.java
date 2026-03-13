package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.C5853v;
import com.google.android.gms.common.internal.InterfaceC5832i0;
import com.google.android.gms.common.internal.R0;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
abstract class M extends R0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f94270l;

    protected M(byte[] bArr) {
        C5853v.a(bArr.length == 25);
        this.f94270l = Arrays.hashCode(bArr);
    }

    protected static byte[] Q(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    abstract byte[] T2();

    @Override // com.google.android.gms.common.internal.InterfaceC5832i0
    public final com.google.android.gms.dynamic.d b() {
        return com.google.android.gms.dynamic.f.T2(T2());
    }

    public final boolean equals(@androidx.annotation.P Object obj) {
        com.google.android.gms.dynamic.d dVarB;
        if (obj != null && (obj instanceof InterfaceC5832i0)) {
            try {
                InterfaceC5832i0 interfaceC5832i0 = (InterfaceC5832i0) obj;
                if (interfaceC5832i0.zzc() == this.f94270l && (dVarB = interfaceC5832i0.b()) != null) {
                    return Arrays.equals(T2(), (byte[]) com.google.android.gms.dynamic.f.Q(dVarB));
                }
                return false;
            } catch (RemoteException e7) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f94270l;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC5832i0
    public final int zzc() {
        return this.f94270l;
    }
}
