package com.raonsecure.touchen.onepass.sdk;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes5.dex */
class op_pa implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final /* synthetic */ Activity f123290x;

    op_pa(Activity activity) {
        this.f123290x = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i7) {
        dialogInterface.dismiss();
        this.f123290x.onBackPressed();
    }
}
