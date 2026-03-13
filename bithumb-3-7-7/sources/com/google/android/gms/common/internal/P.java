package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.InterfaceC5780m;

/* JADX INFO: loaded from: classes4.dex */
public abstract class P implements DialogInterface.OnClickListener {
    public static P b(Activity activity, @androidx.annotation.P Intent intent, int i7) {
        return new M(intent, activity, i7);
    }

    public static P c(@NonNull Fragment fragment, @androidx.annotation.P Intent intent, int i7) {
        return new N(intent, fragment, i7);
    }

    public static P d(@NonNull InterfaceC5780m interfaceC5780m, @androidx.annotation.P Intent intent, int i7) {
        return new O(intent, interfaceC5780m, 2);
    }

    protected abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        try {
            a();
        } catch (ActivityNotFoundException e7) {
            Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e7);
        } finally {
            dialogInterface.dismiss();
        }
    }
}
