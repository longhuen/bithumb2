package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.cache.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d implements a.InterfaceC0822a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f91831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f91832d;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f91833a;

        a(String str) {
            this.f91833a = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            return new File(this.f91833a);
        }
    }

    class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f91834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f91835b;

        b(String str, String str2) {
            this.f91834a = str;
            this.f91835b = str2;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            return new File(this.f91834a, this.f91835b);
        }
    }

    public interface c {
        File a();
    }

    public d(String str, long j7) {
        this(new a(str), j7);
    }

    @Override // com.bumptech.glide.load.engine.cache.a.InterfaceC0822a
    public com.bumptech.glide.load.engine.cache.a build() {
        File fileA = this.f91832d.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.mkdirs() || (fileA.exists() && fileA.isDirectory())) {
            return e.d(fileA, this.f91831c);
        }
        return null;
    }

    public d(String str, String str2, long j7) {
        this(new b(str, str2), j7);
    }

    public d(c cVar, long j7) {
        this.f91831c = j7;
        this.f91832d = cVar;
    }
}
