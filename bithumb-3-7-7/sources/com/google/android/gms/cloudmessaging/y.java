package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.P;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @P
    private final Messenger f94222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    private final zzd f94223b;

    y(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f94222a = new Messenger(iBinder);
            this.f94223b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, InterfaceC5733b.f94177h)) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f94223b = new zzd(iBinder);
            this.f94222a = null;
        }
    }

    final void a(Message message) throws RemoteException {
        Messenger messenger = this.f94222a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzd zzdVar = this.f94223b;
        if (zzdVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        zzdVar.b(message);
    }
}
