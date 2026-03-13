package com.akexorcist.roundcornerprogressbar;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class c extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f36530a;

    public interface a {
        void a(TextView textView);
    }

    public c(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        a aVar = this.f36530a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void setOnSizeChangedListener(a aVar) {
        this.f36530a = aVar;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public c(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }

    @TargetApi(21)
    public c(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
    }
}
