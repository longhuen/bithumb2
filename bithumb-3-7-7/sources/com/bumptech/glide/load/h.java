package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.xshield.dc;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f92141e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f92142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f92143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f92144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f92145d;

    class a implements b<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.h.b
        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t7, @NonNull MessageDigest messageDigest);
    }

    private h(@NonNull String str, @P T t7, @NonNull b<T> bVar) {
        this.f92144c = com.bumptech.glide.util.k.b(str);
        this.f92142a = t7;
        this.f92143b = (b) com.bumptech.glide.util.k.d(bVar);
    }

    @NonNull
    public static <T> h<T> a(@NonNull String str, @NonNull b<T> bVar) {
        return new h<>(str, null, bVar);
    }

    @NonNull
    public static <T> h<T> b(@NonNull String str, @P T t7, @NonNull b<T> bVar) {
        return new h<>(str, t7, bVar);
    }

    @NonNull
    private static <T> b<T> c() {
        return (b<T>) f92141e;
    }

    @NonNull
    private byte[] e() {
        if (this.f92145d == null) {
            this.f92145d = this.f92144c.getBytes(f.f92139b);
        }
        return this.f92145d;
    }

    @NonNull
    public static <T> h<T> f(@NonNull String str) {
        return new h<>(str, null, c());
    }

    @NonNull
    public static <T> h<T> g(@NonNull String str, @NonNull T t7) {
        return new h<>(str, t7, c());
    }

    @P
    public T d() {
        return this.f92142a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f92144c.equals(((h) obj).f92144c);
        }
        return false;
    }

    public void h(@NonNull T t7, @NonNull MessageDigest messageDigest) {
        this.f92143b.a(e(), t7, messageDigest);
    }

    public int hashCode() {
        return this.f92144c.hashCode();
    }

    public String toString() {
        return dc.m985(-83965972) + this.f92144c + "'}";
    }
}
