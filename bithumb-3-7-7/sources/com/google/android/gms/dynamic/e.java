package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public interface e {
    @InterfaceC7851a
    void a();

    @InterfaceC7851a
    void b();

    @InterfaceC7851a
    void c();

    @InterfaceC7851a
    void d();

    @InterfaceC7851a
    void e();

    @InterfaceC7851a
    void f(@P Bundle bundle);

    @InterfaceC7851a
    void g(@NonNull Activity activity, @NonNull Bundle bundle, @P Bundle bundle2);

    @NonNull
    @InterfaceC7851a
    View h(@NonNull LayoutInflater layoutInflater, @P ViewGroup viewGroup, @P Bundle bundle);

    @InterfaceC7851a
    void i(@NonNull Bundle bundle);

    @InterfaceC7851a
    void onDestroy();

    @InterfaceC7851a
    void onLowMemory();
}
