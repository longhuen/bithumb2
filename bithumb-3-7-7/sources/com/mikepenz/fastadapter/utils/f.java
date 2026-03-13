package com.mikepenz.fastadapter.utils;

import com.mikepenz.fastadapter.n;
import com.xshield.dc;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class f<Identifiable extends com.mikepenz.fastadapter.n> extends e<Identifiable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f110037b = new AtomicLong(-2);

    @Override // com.mikepenz.fastadapter.m
    public long b(@NotNull Identifiable identifiable) {
        Intrinsics.o(identifiable, dc.m986(1246883368));
        return this.f110037b.decrementAndGet();
    }
}
