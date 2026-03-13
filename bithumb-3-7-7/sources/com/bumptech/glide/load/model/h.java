package com.bumptech.glide.load.model;

import com.bumptech.glide.load.model.j;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final h f92184a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f92185b = new j.a().c();

    class a implements h {
        a() {
        }

        @Override // com.bumptech.glide.load.model.h
        public Map<String, String> W() {
            return Collections.emptyMap();
        }
    }

    Map<String, String> W();
}
