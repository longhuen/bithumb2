package com.btckorea.bithumb.native_.presentation.custom.video.player.core.media;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.btckorea.bithumb.native_.presentation.custom.video.player.core.media.a$a, reason: collision with other inner class name */
    public interface InterfaceC0413a {
        void a();

        void b();

        void c(int i7, int i8, long j7);

        void d();

        void onError(@NotNull Throwable th);
    }

    void N();

    void e();

    @Nullable
    Integer getPosition();

    void pause();

    void seekTo(long j7);
}
