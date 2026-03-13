package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.d;
import com.xshield.dc;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class f extends d {

    class a implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f91845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f91846b;

        a(Context context, String str) {
            this.f91845a = context;
            this.f91846b = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            File externalCacheDir = this.f91845a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.f91846b != null ? new File(externalCacheDir, this.f91846b) : externalCacheDir;
        }
    }

    public f(Context context) {
        this(context, dc.m991(-622263922), a.InterfaceC0822a.f91823a);
    }

    public f(Context context, int i7) {
        this(context, dc.m991(-622263922), i7);
    }

    public f(Context context, String str, int i7) {
        super(new a(context, str), i7);
    }
}
