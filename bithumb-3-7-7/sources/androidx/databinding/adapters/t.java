package androidx.databinding.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.b0;
import androidx.databinding.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
class t<T> extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<T> f20024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y.a f20025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f20026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final LayoutInflater f20030g;

    class a extends y.a {
        a() {
        }

        @Override // androidx.databinding.y.a
        public void a(androidx.databinding.y yVar) {
            t.this.notifyDataSetChanged();
        }

        @Override // androidx.databinding.y.a
        public void f(androidx.databinding.y yVar, int i7, int i8) {
            t.this.notifyDataSetChanged();
        }

        @Override // androidx.databinding.y.a
        public void g(androidx.databinding.y yVar, int i7, int i8) {
            t.this.notifyDataSetChanged();
        }

        @Override // androidx.databinding.y.a
        public void h(androidx.databinding.y yVar, int i7, int i8, int i9) {
            t.this.notifyDataSetChanged();
        }

        @Override // androidx.databinding.y.a
        public void i(androidx.databinding.y yVar, int i7, int i8) {
            t.this.notifyDataSetChanged();
        }
    }

    public t(Context context, List<T> list, int i7, int i8, int i9) {
        this.f20026c = context;
        this.f20028e = i7;
        this.f20027d = i8;
        this.f20029f = i9;
        this.f20030g = i7 == 0 ? null : (LayoutInflater) context.getSystemService("layout_inflater");
        b(list);
    }

    public View a(int i7, int i8, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = i7 == 0 ? new TextView(this.f20026c) : this.f20030g.inflate(i7, viewGroup, false);
        }
        int i9 = this.f20029f;
        TextView textView = (TextView) (i9 == 0 ? view : view.findViewById(i9));
        T t7 = this.f20024a.get(i8);
        textView.setText(t7 instanceof CharSequence ? (CharSequence) t7 : String.valueOf(t7));
        return view;
    }

    public void b(List<T> list) {
        List<T> list2 = this.f20024a;
        if (list2 == list) {
            return;
        }
        if (list2 instanceof androidx.databinding.y) {
            ((androidx.databinding.y) list2).I1(this.f20025b);
        }
        this.f20024a = list;
        if (list instanceof androidx.databinding.y) {
            if (this.f20025b == null) {
                this.f20025b = new a();
            }
            ((androidx.databinding.y) this.f20024a).Yb(this.f20025b);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f20024a.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i7, View view, ViewGroup viewGroup) {
        return a(this.f20027d, i7, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return this.f20024a.get(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        return a(this.f20028e, i7, view, viewGroup);
    }
}
