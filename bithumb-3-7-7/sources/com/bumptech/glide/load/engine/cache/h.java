package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.d;
import com.xshield.dc;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    class a implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f91849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f91850b;

        a(Context context, String str) {
            this.f91849a = context;
            this.f91850b = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            File cacheDir = this.f91849a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f91850b != null ? new File(cacheDir, this.f91850b) : cacheDir;
        }
    }

    public h(Context context) {
        this(context, dc.m991(-622263922), 262144000L);
    }

    public h(Context context, long j7) {
        this(context, dc.m991(-622263922), j7);
    }

    public h(Context context, String str, long j7) {
        super(new a(context, str), j7);
    }
}
