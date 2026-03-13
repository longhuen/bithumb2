package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.C1591c;
import androidx.constraintlayout.widget.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f14871i = "TransitionLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f14873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f14874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f14876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f14877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f14878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14879h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0101a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14880a;

        static {
            int[] iArr = new int[b.values().length];
            f14880a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14880a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14880a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14880a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14880a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14880a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14880a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14880a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public a(String name, b attributeType) {
        this.f14872a = false;
        this.f14873b = name;
        this.f14874c = attributeType;
    }

    private static int b(int c7) {
        int i7 = (c7 & (~(c7 >> 31))) - 255;
        return (i7 & (i7 >> 31)) + 255;
    }

    public static HashMap<String, a> d(HashMap<String, a> base, View view) {
        HashMap<String, a> map = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : base.keySet()) {
            a aVar = base.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e7) {
                e7.printStackTrace();
            } catch (NoSuchMethodException e8) {
                e8.printStackTrace();
            } catch (InvocationTargetException e9) {
                e9.printStackTrace();
            }
        }
        return map;
    }

    public static void j(Context context, XmlPullParser parser, HashMap<String, a> custom) {
        b bVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), i.m.ld);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        b bVar2 = null;
        boolean z7 = false;
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == i.m.md) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == i.m.wd) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z7 = true;
            } else if (index == i.m.nd) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                bVar2 = b.BOOLEAN_TYPE;
            } else {
                if (index == i.m.pd) {
                    bVar = b.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == i.m.od) {
                    bVar = b.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == i.m.td) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == i.m.qd) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == i.m.rd) {
                    bVar = b.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == i.m.sd) {
                    bVar = b.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == i.m.vd) {
                    bVar = b.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == i.m.ud) {
                    bVar = b.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                bVar2 = bVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            custom.put(string, new a(string, bVar2, objValueOf2, z7));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void k(View view, HashMap<String, a> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = map.get(str);
            String str2 = aVar.f14872a ? str : "set" + str;
            try {
                switch (C0101a.f14880a[aVar.f14874c.ordinal()]) {
                    case 1:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f14875d));
                        break;
                    case 2:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f14878g));
                        break;
                    case 3:
                        cls.getMethod(str2, CharSequence.class).invoke(view, aVar.f14877f);
                        break;
                    case 4:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f14879h));
                        break;
                    case 5:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f14879h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f14875d));
                        break;
                    case 7:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(aVar.f14876e));
                        break;
                    case 8:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(aVar.f14876e));
                        break;
                }
            } catch (IllegalAccessException e7) {
                Log.e(f14871i, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e7.printStackTrace();
            } catch (NoSuchMethodException e8) {
                Log.e(f14871i, e8.getMessage());
                Log.e(f14871i, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                Log.e(f14871i, sb.toString());
            } catch (InvocationTargetException e9) {
                Log.e(f14871i, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e9.printStackTrace();
            }
        }
    }

    public void a(View view) {
        String str;
        Class<?> cls = view.getClass();
        String str2 = this.f14873b;
        if (this.f14872a) {
            str = str2;
        } else {
            str = "set" + str2;
        }
        try {
            switch (C0101a.f14880a[this.f14874c.ordinal()]) {
                case 1:
                case 6:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf(this.f14875d));
                    break;
                case 2:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(this.f14878g));
                    break;
                case 3:
                    cls.getMethod(str, CharSequence.class).invoke(view, this.f14877f);
                    break;
                case 4:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf(this.f14879h));
                    break;
                case 5:
                    Method method = cls.getMethod(str, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.f14879h);
                    method.invoke(view, colorDrawable);
                    break;
                case 7:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(this.f14876e));
                    break;
                case 8:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(this.f14876e));
                    break;
            }
        } catch (IllegalAccessException e7) {
            Log.e(f14871i, " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e7.printStackTrace();
        } catch (NoSuchMethodException e8) {
            Log.e(f14871i, e8.getMessage());
            Log.e(f14871i, " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" must have a method ");
            sb.append(str);
            Log.e(f14871i, sb.toString());
        } catch (InvocationTargetException e9) {
            Log.e(f14871i, " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e9.printStackTrace();
        }
    }

    public boolean c(a constraintAttribute) {
        b bVar;
        if (constraintAttribute == null || (bVar = this.f14874c) != constraintAttribute.f14874c) {
            return false;
        }
        switch (C0101a.f14880a[bVar.ordinal()]) {
            case 1:
            case 6:
                if (this.f14875d == constraintAttribute.f14875d) {
                }
                break;
            case 2:
                if (this.f14878g == constraintAttribute.f14878g) {
                }
                break;
            case 3:
                if (this.f14875d == constraintAttribute.f14875d) {
                }
                break;
            case 4:
            case 5:
                if (this.f14879h == constraintAttribute.f14879h) {
                }
                break;
            case 7:
                if (this.f14876e == constraintAttribute.f14876e) {
                }
                break;
            case 8:
                if (this.f14876e == constraintAttribute.f14876e) {
                }
                break;
        }
        return false;
    }

    public b e() {
        return this.f14874c;
    }

    public float f() {
        switch (C0101a.f14880a[this.f14874c.ordinal()]) {
            case 2:
                return this.f14878g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f14875d;
            case 7:
                return this.f14876e;
            case 8:
                return this.f14876e;
            default:
                return Float.NaN;
        }
    }

    public void g(float[] ret) {
        switch (C0101a.f14880a[this.f14874c.ordinal()]) {
            case 2:
                ret[0] = this.f14878g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i7 = (this.f14879h >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                ret[0] = fPow;
                ret[1] = fPow2;
                ret[2] = fPow3;
                ret[3] = i7 / 255.0f;
                return;
            case 6:
                ret[0] = this.f14875d;
                return;
            case 7:
                ret[0] = this.f14876e;
                return;
            case 8:
                ret[0] = this.f14876e;
                return;
            default:
                return;
        }
    }

    public boolean h() {
        int i7 = C0101a.f14880a[this.f14874c.ordinal()];
        return (i7 == 1 || i7 == 2 || i7 == 3) ? false : true;
    }

    public int i() {
        int i7 = C0101a.f14880a[this.f14874c.ordinal()];
        return (i7 == 4 || i7 == 5) ? 4 : 1;
    }

    public void l(int value) {
        this.f14879h = value;
    }

    public void m(float value) {
        this.f14876e = value;
    }

    public void n(int value) {
        this.f14875d = value;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void o(View view, float[] fArr) {
        String str;
        String str2;
        Class<?> cls = view.getClass();
        String str3 = "set" + this.f14873b;
        try {
            ?? r9 = C0101a.f14880a[this.f14874c.ordinal()];
            try {
                try {
                    try {
                        switch (r9) {
                            case 2:
                                cls.getMethod(str3, Boolean.TYPE).invoke(view, Boolean.valueOf(fArr[0] > 0.5f));
                                return;
                            case 3:
                                StringBuilder sb = new StringBuilder();
                                sb.append("unable to interpolate strings ");
                                sb.append(this.f14873b);
                                throw new RuntimeException(sb.toString());
                            case 4:
                                cls.getMethod(str3, Integer.TYPE).invoke(view, Integer.valueOf((b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                                return;
                            case 5:
                                try {
                                    Method method = cls.getMethod(str3, Drawable.class);
                                    int iB = (b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                                    ColorDrawable colorDrawable = new ColorDrawable();
                                    colorDrawable.setColor(iB);
                                    method.invoke(view, colorDrawable);
                                    return;
                                } catch (IllegalAccessException e7) {
                                    e = e7;
                                    r9 = "\"";
                                    str2 = r9;
                                    Log.e(f14871i, "cannot access method " + str3 + " on View \"" + C1591c.k(view) + str2);
                                    e.printStackTrace();
                                } catch (NoSuchMethodException e8) {
                                    e = e8;
                                    r9 = "\"";
                                    str = r9;
                                    Log.e(f14871i, "no method " + str3 + " on View \"" + C1591c.k(view) + str);
                                    e.printStackTrace();
                                }
                            case 6:
                                cls.getMethod(str3, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                                return;
                            case 7:
                                cls.getMethod(str3, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                                return;
                            case 8:
                                cls.getMethod(str3, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                                return;
                            default:
                                return;
                        }
                    } catch (InvocationTargetException e9) {
                        e = e9;
                        e.printStackTrace();
                    }
                } catch (IllegalAccessException e10) {
                    e = e10;
                } catch (NoSuchMethodException e11) {
                    e = e11;
                }
            } catch (IllegalAccessException e12) {
                e = e12;
                str2 = r9;
                Log.e(f14871i, "cannot access method " + str3 + " on View \"" + C1591c.k(view) + str2);
                e.printStackTrace();
            } catch (NoSuchMethodException e13) {
                e = e13;
                str = r9;
                Log.e(f14871i, "no method " + str3 + " on View \"" + C1591c.k(view) + str);
                e.printStackTrace();
            } catch (InvocationTargetException e14) {
                e = e14;
                e.printStackTrace();
            }
        } catch (IllegalAccessException e15) {
            e = e15;
            str2 = "\"";
        } catch (NoSuchMethodException e16) {
            e = e16;
            str = "\"";
        } catch (InvocationTargetException e17) {
            e = e17;
        }
    }

    public void p(String value) {
        this.f14877f = value;
    }

    public void q(Object value) {
        switch (C0101a.f14880a[this.f14874c.ordinal()]) {
            case 1:
            case 6:
                this.f14875d = ((Integer) value).intValue();
                break;
            case 2:
                this.f14878g = ((Boolean) value).booleanValue();
                break;
            case 3:
                this.f14877f = (String) value;
                break;
            case 4:
            case 5:
                this.f14879h = ((Integer) value).intValue();
                break;
            case 7:
                this.f14876e = ((Float) value).floatValue();
                break;
            case 8:
                this.f14876e = ((Float) value).floatValue();
                break;
        }
    }

    public void r(float[] value) {
        switch (C0101a.f14880a[this.f14874c.ordinal()]) {
            case 1:
            case 6:
                this.f14875d = (int) value[0];
                return;
            case 2:
                this.f14878g = ((double) value[0]) > 0.5d;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int iHSVToColor = Color.HSVToColor(value);
                this.f14879h = iHSVToColor;
                this.f14879h = (b((int) (value[3] * 255.0f)) << 24) | (iHSVToColor & 16777215);
                return;
            case 7:
                this.f14876e = value[0];
                return;
            case 8:
                this.f14876e = value[0];
                return;
            default:
                return;
        }
    }

    public a(String name, b attributeType, Object value, boolean method) {
        this.f14873b = name;
        this.f14874c = attributeType;
        this.f14872a = method;
        q(value);
    }

    public a(a source, Object value) {
        this.f14872a = false;
        this.f14873b = source.f14873b;
        this.f14874c = source.f14874c;
        q(value);
    }
}
