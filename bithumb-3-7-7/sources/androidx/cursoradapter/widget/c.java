package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LayoutInflater f19838n;

    @Deprecated
    public c(Context context, int i7, Cursor cursor) {
        super(context, cursor);
        this.f19837m = i7;
        this.f19836l = i7;
        this.f19838n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.a
    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f19838n.inflate(this.f19837m, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.a
    public View j(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f19838n.inflate(this.f19836l, viewGroup, false);
    }

    public void n(int i7) {
        this.f19837m = i7;
    }

    public void o(int i7) {
        this.f19836l = i7;
    }

    @Deprecated
    public c(Context context, int i7, Cursor cursor, boolean z7) {
        super(context, cursor, z7);
        this.f19837m = i7;
        this.f19836l = i7;
        this.f19838n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i7, Cursor cursor, int i8) {
        super(context, cursor, i8);
        this.f19837m = i7;
        this.f19836l = i7;
        this.f19838n = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
