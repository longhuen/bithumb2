package com.mikepenz.fastadapter;

import com.mikepenz.fastadapter.n;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface m<Identifiable extends n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f109997a = a.f109999b;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ a f109999b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private static final m<? extends n> f109998a = new com.mikepenz.fastadapter.utils.f();

        private a() {
        }

        @NotNull
        public final m<? extends n> a() {
            return f109998a;
        }
    }

    @NotNull
    List<Identifiable> a(@NotNull List<? extends Identifiable> list);

    long b(@NotNull Identifiable identifiable);

    @NotNull
    Identifiable[] c(@NotNull Identifiable... identifiableArr);

    @NotNull
    Identifiable d(@NotNull Identifiable identifiable);
}
