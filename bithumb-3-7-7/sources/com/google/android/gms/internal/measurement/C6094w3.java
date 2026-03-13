package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import y5.InterfaceC8296a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6094w3 implements Serializable, InterfaceC6085v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC6085v3 f96286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f96287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @InterfaceC8296a
    transient Object f96288c;

    C6094w3(InterfaceC6085v3 interfaceC6085v3) {
        interfaceC6085v3.getClass();
        this.f96286a = interfaceC6085v3;
    }

    public final String toString() {
        Object obj;
        if (this.f96287b) {
            obj = "<supplier that returned " + String.valueOf(this.f96288c) + ">";
        } else {
            obj = this.f96286a;
        }
        return "Suppliers.memoize(" + obj.toString() + ")";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6085v3
    public final Object zza() {
        if (!this.f96287b) {
            synchronized (this) {
                try {
                    if (!this.f96287b) {
                        Object objZza = this.f96286a.zza();
                        this.f96288c = objZza;
                        this.f96287b = true;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.f96288c;
    }
}
