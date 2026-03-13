package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f14581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f14582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f14583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f14586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f14587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f14590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14591k;

    public c(Context context) {
        super(context);
        this.f14581a = new Paint();
        this.f14582b = new Paint();
        this.f14583c = new Paint();
        this.f14584d = true;
        this.f14585e = true;
        this.f14586f = null;
        this.f14587g = new Rect();
        this.f14588h = Color.argb(255, 0, 0, 0);
        this.f14589i = Color.argb(255, 200, 200, 200);
        this.f14590j = Color.argb(255, 50, 50, 50);
        this.f14591k = 4;
        a(context, null);
    }

    private void a(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, i.m.Zi);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == i.m.bj) {
                    this.f14586f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == i.m.ej) {
                    this.f14584d = typedArrayObtainStyledAttributes.getBoolean(index, this.f14584d);
                } else if (index == i.m.aj) {
                    this.f14588h = typedArrayObtainStyledAttributes.getColor(index, this.f14588h);
                } else if (index == i.m.cj) {
                    this.f14590j = typedArrayObtainStyledAttributes.getColor(index, this.f14590j);
                } else if (index == i.m.dj) {
                    this.f14589i = typedArrayObtainStyledAttributes.getColor(index, this.f14589i);
                } else if (index == i.m.fj) {
                    this.f14585e = typedArrayObtainStyledAttributes.getBoolean(index, this.f14585e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f14586f == null) {
            try {
                this.f14586f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f14581a.setColor(this.f14588h);
        this.f14581a.setAntiAlias(true);
        this.f14582b.setColor(this.f14589i);
        this.f14582b.setAntiAlias(true);
        this.f14583c.setColor(this.f14590j);
        this.f14591k = Math.round(this.f14591k * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f14584d) {
            width--;
            height--;
            float f7 = width;
            float f8 = height;
            canvas.drawLine(0.0f, 0.0f, f7, f8, this.f14581a);
            canvas.drawLine(0.0f, f8, f7, 0.0f, this.f14581a);
            canvas.drawLine(0.0f, 0.0f, f7, 0.0f, this.f14581a);
            canvas.drawLine(f7, 0.0f, f7, f8, this.f14581a);
            canvas.drawLine(f7, f8, 0.0f, f8, this.f14581a);
            canvas.drawLine(0.0f, f8, 0.0f, 0.0f, this.f14581a);
        }
        String str = this.f14586f;
        if (str == null || !this.f14585e) {
            return;
        }
        this.f14582b.getTextBounds(str, 0, str.length(), this.f14587g);
        float fWidth = (width - this.f14587g.width()) / 2.0f;
        float fHeight = ((height - this.f14587g.height()) / 2.0f) + this.f14587g.height();
        this.f14587g.offset((int) fWidth, (int) fHeight);
        Rect rect = this.f14587g;
        int i7 = rect.left;
        int i8 = this.f14591k;
        rect.set(i7 - i8, rect.top - i8, rect.right + i8, rect.bottom + i8);
        canvas.drawRect(this.f14587g, this.f14583c);
        canvas.drawText(this.f14586f, fWidth, fHeight, this.f14582b);
    }

    public c(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f14581a = new Paint();
        this.f14582b = new Paint();
        this.f14583c = new Paint();
        this.f14584d = true;
        this.f14585e = true;
        this.f14586f = null;
        this.f14587g = new Rect();
        this.f14588h = Color.argb(255, 0, 0, 0);
        this.f14589i = Color.argb(255, 200, 200, 200);
        this.f14590j = Color.argb(255, 50, 50, 50);
        this.f14591k = 4;
        a(context, attrs);
    }

    public c(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f14581a = new Paint();
        this.f14582b = new Paint();
        this.f14583c = new Paint();
        this.f14584d = true;
        this.f14585e = true;
        this.f14586f = null;
        this.f14587g = new Rect();
        this.f14588h = Color.argb(255, 0, 0, 0);
        this.f14589i = Color.argb(255, 200, 200, 200);
        this.f14590j = Color.argb(255, 50, 50, 50);
        this.f14591k = 4;
        a(context, attrs);
    }
}
