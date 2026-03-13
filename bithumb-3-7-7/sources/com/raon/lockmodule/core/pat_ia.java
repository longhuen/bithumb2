package com.raon.lockmodule.core;

import android.database.sqlite.SQLiteTransactionListener;

/* JADX INFO: loaded from: classes4.dex */
class pat_ia implements SQLiteTransactionListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ pat_sa f121854q;

    pat_ia(pat_sa pat_saVar) {
        this.f121854q = pat_saVar;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public void onBegin() {
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public void onCommit() {
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public void onRollback() {
    }
}
