package com.bumptech.glide.request.transition;

import android.view.View;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public class j<R> implements f<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f92752a;

    public interface a {
        void a(View view);
    }

    public j(a aVar) {
        this.f92752a = aVar;
    }

    @Override // com.bumptech.glide.request.transition.f
    public boolean a(R r7, f.a aVar) {
        if (aVar.getView() == null) {
            return false;
        }
        this.f92752a.a(aVar.getView());
        return false;
    }
}
