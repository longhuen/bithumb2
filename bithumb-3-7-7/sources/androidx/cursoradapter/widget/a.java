package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.annotation.b0;
import androidx.cursoradapter.widget.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final int f19822j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f19823k = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected boolean f19824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected boolean f19825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected Cursor f19826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected Context f19827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected int f19828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected C0147a f19829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected DataSetObserver f19830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected androidx.cursoradapter.widget.b f19831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @b0({b0.a.LIBRARY_GROUP})
    protected FilterQueryProvider f19832i;

    /* JADX INFO: renamed from: androidx.cursoradapter.widget.a$a, reason: collision with other inner class name */
    private class C0147a extends ContentObserver {
        C0147a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z7) {
            a.this.k();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f19824a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f19824a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public a(Context context, Cursor cursor) {
        g(context, cursor, 1);
    }

    public CharSequence a(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    public void b(Cursor cursor) {
        Cursor cursorM = m(cursor);
        if (cursorM != null) {
            cursorM.close();
        }
    }

    public Cursor c(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f19832i;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.f19826c;
    }

    @Override // androidx.cursoradapter.widget.b.a
    public Cursor d() {
        return this.f19826c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    public FilterQueryProvider f() {
        return this.f19832i;
    }

    void g(Context context, Cursor cursor, int i7) {
        if ((i7 & 1) == 1) {
            i7 |= 2;
            this.f19825b = true;
        } else {
            this.f19825b = false;
        }
        boolean z7 = cursor != null;
        this.f19826c = cursor;
        this.f19824a = z7;
        this.f19827d = context;
        this.f19828e = z7 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i7 & 2) == 2) {
            this.f19829f = new C0147a();
            this.f19830g = new b();
        } else {
            this.f19829f = null;
            this.f19830g = null;
        }
        if (z7) {
            C0147a c0147a = this.f19829f;
            if (c0147a != null) {
                cursor.registerContentObserver(c0147a);
            }
            DataSetObserver dataSetObserver = this.f19830g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f19824a || (cursor = this.f19826c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f19824a) {
            return null;
        }
        this.f19826c.moveToPosition(i7);
        if (view == null) {
            view = i(this.f19827d, this.f19826c, viewGroup);
        }
        e(view, this.f19827d, this.f19826c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f19831h == null) {
            this.f19831h = new androidx.cursoradapter.widget.b(this);
        }
        return this.f19831h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        Cursor cursor;
        if (!this.f19824a || (cursor = this.f19826c) == null) {
            return null;
        }
        cursor.moveToPosition(i7);
        return this.f19826c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        Cursor cursor;
        if (this.f19824a && (cursor = this.f19826c) != null && cursor.moveToPosition(i7)) {
            return this.f19826c.getLong(this.f19828e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f19824a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f19826c.moveToPosition(i7)) {
            if (view == null) {
                view = j(this.f19827d, this.f19826c, viewGroup);
            }
            e(view, this.f19827d, this.f19826c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i7);
    }

    @Deprecated
    protected void h(Context context, Cursor cursor, boolean z7) {
        g(context, cursor, z7 ? 1 : 2);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return j(context, cursor, viewGroup);
    }

    public abstract View j(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void k() {
        Cursor cursor;
        if (!this.f19825b || (cursor = this.f19826c) == null || cursor.isClosed()) {
            return;
        }
        this.f19824a = this.f19826c.requery();
    }

    public void l(FilterQueryProvider filterQueryProvider) {
        this.f19832i = filterQueryProvider;
    }

    public Cursor m(Cursor cursor) {
        Cursor cursor2 = this.f19826c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0147a c0147a = this.f19829f;
            if (c0147a != null) {
                cursor2.unregisterContentObserver(c0147a);
            }
            DataSetObserver dataSetObserver = this.f19830g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f19826c = cursor;
        if (cursor != null) {
            C0147a c0147a2 = this.f19829f;
            if (c0147a2 != null) {
                cursor.registerContentObserver(c0147a2);
            }
            DataSetObserver dataSetObserver2 = this.f19830g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f19828e = cursor.getColumnIndexOrThrow("_id");
            this.f19824a = true;
            notifyDataSetChanged();
        } else {
            this.f19828e = -1;
            this.f19824a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    public a(Context context, Cursor cursor, boolean z7) {
        g(context, cursor, z7 ? 1 : 2);
    }

    public a(Context context, Cursor cursor, int i7) {
        g(context, cursor, i7);
    }
}
