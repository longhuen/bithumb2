package com.btckorea.bithumb.common;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.btckorea.bithumb.R;

/* JADX INFO: loaded from: classes2.dex */
public class d extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f49733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f49734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f49735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f49736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f49737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Button f49738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f49739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f49740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f49741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f49742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f49743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnClickListener f49744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f49745m;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.f49745m.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.f49745m.dismiss();
        }
    }

    public d(Context context, String str, String str2, String str3, String str4, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        super(context, R.style.FullHeightDialog);
        this.f49745m = this;
        this.f49739g = str4;
        this.f49740h = str;
        this.f49741i = str2;
        this.f49742j = str3;
        this.f49743k = onClickListener;
        this.f49744l = onClickListener2;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 2;
        layoutParams.dimAmount = 0.7f;
        getWindow().setAttributes(layoutParams);
        setContentView(R.layout.bithumb_alarm_delete_popup);
        this.f49733a = (TextView) findViewById(R.id.dialog_title);
        this.f49734b = (TextView) findViewById(R.id.dialog_coin_name);
        this.f49735c = (TextView) findViewById(R.id.dialog_content_coin_value);
        this.f49736d = (TextView) findViewById(R.id.dialog_content_coin_time_value);
        this.f49737e = (Button) findViewById(R.id.btn_dialog_left);
        this.f49738f = (Button) findViewById(R.id.btn_dialog_right);
        TextView textView = this.f49733a;
        if (textView != null) {
            textView.setText(this.f49739g);
        }
        this.f49734b.setText(this.f49740h);
        this.f49735c.setText(this.f49741i);
        this.f49736d.setText(this.f49742j);
        View.OnClickListener onClickListener = this.f49743k;
        if (onClickListener != null) {
            this.f49737e.setOnClickListener(onClickListener);
        } else {
            this.f49737e.setOnClickListener(new a());
        }
        View.OnClickListener onClickListener2 = this.f49744l;
        if (onClickListener2 != null) {
            this.f49738f.setOnClickListener(onClickListener2);
        } else {
            this.f49738f.setOnClickListener(new b());
        }
    }
}
