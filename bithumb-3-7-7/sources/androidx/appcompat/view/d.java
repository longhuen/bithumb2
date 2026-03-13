package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.annotation.g0;
import e.C6934a;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f8602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f8603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f8604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f8605e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f8605e == null) {
            Configuration configuration = this.f8604d;
            if (configuration == null) {
                this.f8605e = super.getResources();
            } else {
                this.f8605e = createConfigurationContext(configuration).getResources();
            }
        }
        return this.f8605e;
    }

    private void d() {
        boolean z7 = this.f8602b == null;
        if (z7) {
            this.f8602b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f8602b.setTo(theme);
            }
        }
        e(this.f8602b, this.f8601a, z7);
    }

    public void a(Configuration configuration) {
        if (this.f8605e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f8604d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f8604d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f8601a;
    }

    protected void e(Resources.Theme theme, int i7, boolean z7) {
        theme.applyStyle(i7, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f8603c == null) {
            this.f8603c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f8603c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f8602b;
        if (theme != null) {
            return theme;
        }
        if (this.f8601a == 0) {
            this.f8601a = C6934a.l.f129835c4;
        }
        d();
        return this.f8602b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i7) {
        if (this.f8601a != i7) {
            this.f8601a = i7;
            d();
        }
    }

    public d(Context context, @g0 int i7) {
        super(context);
        this.f8601a = i7;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f8602b = theme;
    }
}
