package com.google.android.play.core.assetpacks;

import android.app.Activity;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC6311c {
    void a(@NonNull InterfaceC6317e interfaceC6317e);

    @androidx.annotation.P
    AbstractC6305a b(@NonNull String str, @NonNull String str2);

    com.google.android.play.core.tasks.d<Integer> c(@NonNull Activity activity);

    com.google.android.play.core.tasks.d<AbstractC6320f> d(List<String> list);

    void e();

    @androidx.annotation.P
    AbstractC6308b f(@NonNull String str);

    void g(@NonNull InterfaceC6317e interfaceC6317e);

    com.google.android.play.core.tasks.d<Void> h(@NonNull String str);

    AbstractC6320f i(@NonNull List<String> list);

    com.google.android.play.core.tasks.d<AbstractC6320f> j(List<String> list);

    Map<String, AbstractC6308b> k();
}
