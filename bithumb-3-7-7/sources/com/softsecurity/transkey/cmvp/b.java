package com.softsecurity.transkey.cmvp;

import android.content.Context;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public class b extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f126481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f126482i;

    public b(Context context, a aVar) {
        super(context);
        this.f126481h = Boolean.FALSE;
        this.f126482i = aVar;
    }

    @Override // com.softsecurity.transkey.cmvp.d
    public void c(boolean z7) {
        super.c(z7);
    }

    @Override // com.softsecurity.transkey.cmvp.d
    public void d(Message message) {
        int i7 = message.what;
    }

    @Override // com.softsecurity.transkey.cmvp.d
    public void e() {
        this.f126481h = Boolean.FALSE;
        this.f126482i.a();
        this.f126492e.sendEmptyMessage(0);
    }

    @Override // com.softsecurity.transkey.cmvp.d
    public void f() {
        this.f126482i.b();
    }

    public void g(a aVar) {
        this.f126482i = aVar;
    }

    public b(Context context) {
        super(context);
        this.f126482i = null;
        this.f126481h = Boolean.FALSE;
    }
}
