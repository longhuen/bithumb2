package com.raonsecure.touchen.onepass.sdk.common;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.raonsecure.touchen.onepass.sdk.R;

/* JADX INFO: loaded from: classes5.dex */
public class op_ra extends AlertDialog.Builder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f123167d;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f123168q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f123169w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f123170x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f123171y;

    public op_ra(Context context) {
        super(context);
        View viewInflate = View.inflate(context, R.layout.op_custom_dialog_layout, null);
        this.f123170x = viewInflate;
        setView(viewInflate);
        this.f123169w = (TextView) this.f123170x.findViewById(R.id.alertTitle);
        this.f123167d = (TextView) this.f123170x.findViewById(R.id.message);
        this.f123168q = (ImageView) this.f123170x.findViewById(R.id.icon);
        this.f123171y = this.f123170x.findViewById(R.id.titleDivider);
    }

    public op_ra F(int i7) {
        this.f123169w.setTextColor(i7);
        return this;
    }

    public op_ra J(int i7) {
        this.f123171y.setBackgroundColor(i7);
        return this;
    }

    @Override // android.app.AlertDialog.Builder
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public op_ra setTitle(CharSequence charSequence) {
        this.f123169w.setText(charSequence);
        return this;
    }

    public op_ra c(String str) {
        this.f123171y.setBackgroundColor(Color.parseColor(str));
        return this;
    }

    @Override // android.app.AlertDialog.Builder
    public AlertDialog show() {
        if (this.f123169w.getText().equals("")) {
            this.f123170x.findViewById(R.id.topPanel).setVisibility(8);
        }
        return super.show();
    }

    public op_ra M(String str) {
        this.f123169w.setTextColor(Color.parseColor(str));
        return this;
    }

    @Override // android.app.AlertDialog.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public op_ra setMessage(int i7) {
        this.f123167d.setText(i7);
        return this;
    }

    @Override // android.app.AlertDialog.Builder
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public op_ra setIcon(int i7) {
        this.f123168q.setImageResource(i7);
        return this;
    }

    @Override // android.app.AlertDialog.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public op_ra setMessage(CharSequence charSequence) {
        this.f123167d.setText(charSequence);
        return this;
    }

    @Override // android.app.AlertDialog.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public op_ra setIcon(Drawable drawable) {
        this.f123168q.setImageDrawable(drawable);
        return this;
    }

    public op_ra c(int i7, Context context) {
        ((FrameLayout) this.f123170x.findViewById(R.id.customPanel)).addView(View.inflate(context, i7, null));
        return this;
    }
}
