package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.C;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12102i = "TransitionLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f12104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f12105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f12109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12110h;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0090a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12111a;

        static {
            int[] iArr = new int[b.values().length];
            f12111a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12111a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12111a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12111a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12111a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12111a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12111a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12111a[b.DIMENSION_TYPE.ordinal()] = 8;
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

    public a(String str, b bVar) {
        this.f12103a = false;
        this.f12104b = str;
        this.f12105c = bVar;
    }

    private static int b(int i7) {
        int i8 = (i7 & (~(i7 >> 31))) - 255;
        return (i8 & (i8 >> 31)) + 255;
    }

    public static HashMap<String, a> d(HashMap<String, a> map, Object obj) {
        HashMap<String, a> map2 = new HashMap<>();
        Class<?> cls = obj.getClass();
        for (String str : map.keySet()) {
            try {
                map2.put(str, new a(map.get(str), cls.getMethod("getMap" + str, null).invoke(obj, null)));
            } catch (IllegalAccessException e7) {
                e7.printStackTrace();
            } catch (NoSuchMethodException e8) {
                e8.printStackTrace();
            } catch (InvocationTargetException e9) {
                e9.printStackTrace();
            }
        }
        return map2;
    }

    public static int h(float f7, float f8, float f9) {
        float f10 = f7 * 6.0f;
        int i7 = (int) f10;
        float f11 = f10 - i7;
        float f12 = f9 * 255.0f;
        int i8 = (int) (((1.0f - f8) * f12) + 0.5f);
        int i9 = (int) (((1.0f - (f11 * f8)) * f12) + 0.5f);
        int i10 = (int) (((1.0f - ((1.0f - f11) * f8)) * f12) + 0.5f);
        int i11 = (int) (f12 + 0.5f);
        if (i7 == 0) {
            return ((i11 << 16) + (i10 << 8) + i8) | (-16777216);
        }
        if (i7 == 1) {
            return ((i9 << 16) + (i11 << 8) + i8) | (-16777216);
        }
        if (i7 == 2) {
            return ((i8 << 16) + (i11 << 8) + i10) | (-16777216);
        }
        if (i7 == 3) {
            return ((i8 << 16) + (i9 << 8) + i11) | (-16777216);
        }
        if (i7 == 4) {
            return ((i10 << 16) + (i8 << 8) + i11) | (-16777216);
        }
        if (i7 != 5) {
            return 0;
        }
        return ((i11 << 16) + (i8 << 8) + i9) | (-16777216);
    }

    public static void k(Object obj, HashMap<String, a> map) {
        Class<?> cls = obj.getClass();
        for (String str : map.keySet()) {
            a aVar = map.get(str);
            String str2 = aVar.f12103a ? str : "set" + str;
            try {
                switch (C0090a.f12111a[aVar.f12105c.ordinal()]) {
                    case 1:
                        cls.getMethod(str2, Integer.TYPE).invoke(obj, Integer.valueOf(aVar.f12106d));
                        break;
                    case 2:
                        cls.getMethod(str2, Boolean.TYPE).invoke(obj, Boolean.valueOf(aVar.f12109g));
                        break;
                    case 3:
                        cls.getMethod(str2, CharSequence.class).invoke(obj, aVar.f12108f);
                        break;
                    case 4:
                        cls.getMethod(str2, Integer.TYPE).invoke(obj, Integer.valueOf(aVar.f12110h));
                        break;
                    case 6:
                        cls.getMethod(str2, Integer.TYPE).invoke(obj, Integer.valueOf(aVar.f12106d));
                        break;
                    case 7:
                        cls.getMethod(str2, Float.TYPE).invoke(obj, Float.valueOf(aVar.f12107e));
                        break;
                    case 8:
                        cls.getMethod(str2, Float.TYPE).invoke(obj, Float.valueOf(aVar.f12107e));
                        break;
                }
            } catch (IllegalAccessException e7) {
                C.f(f12102i, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e7.printStackTrace();
            } catch (NoSuchMethodException e8) {
                C.f(f12102i, e8.getMessage());
                C.f(f12102i, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                C.f(f12102i, sb.toString());
            } catch (InvocationTargetException e9) {
                C.f(f12102i, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e9.printStackTrace();
            }
        }
    }

    public void a(Object obj) {
        String str;
        Class<?> cls = obj.getClass();
        String str2 = this.f12104b;
        if (this.f12103a) {
            str = str2;
        } else {
            str = "set" + str2;
        }
        try {
            switch (C0090a.f12111a[this.f12105c.ordinal()]) {
                case 1:
                case 6:
                    cls.getMethod(str, Integer.TYPE).invoke(obj, Integer.valueOf(this.f12106d));
                    break;
                case 2:
                    cls.getMethod(str, Boolean.TYPE).invoke(obj, Boolean.valueOf(this.f12109g));
                    break;
                case 3:
                    cls.getMethod(str, CharSequence.class).invoke(obj, this.f12108f);
                    break;
                case 4:
                    cls.getMethod(str, Integer.TYPE).invoke(obj, Integer.valueOf(this.f12110h));
                    break;
                case 7:
                    cls.getMethod(str, Float.TYPE).invoke(obj, Float.valueOf(this.f12107e));
                    break;
                case 8:
                    cls.getMethod(str, Float.TYPE).invoke(obj, Float.valueOf(this.f12107e));
                    break;
            }
        } catch (IllegalAccessException e7) {
            C.f(f12102i, " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e7.printStackTrace();
        } catch (NoSuchMethodException e8) {
            C.f(f12102i, e8.getMessage());
            C.f(f12102i, " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" must have a method ");
            sb.append(str);
            C.f(f12102i, sb.toString());
        } catch (InvocationTargetException e9) {
            C.f(f12102i, " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e9.printStackTrace();
        }
    }

    public boolean c(a aVar) {
        b bVar;
        if (aVar == null || (bVar = this.f12105c) != aVar.f12105c) {
            return false;
        }
        switch (C0090a.f12111a[bVar.ordinal()]) {
            case 1:
            case 6:
                if (this.f12106d == aVar.f12106d) {
                }
                break;
            case 2:
                if (this.f12109g == aVar.f12109g) {
                }
                break;
            case 3:
                if (this.f12106d == aVar.f12106d) {
                }
                break;
            case 4:
            case 5:
                if (this.f12110h == aVar.f12110h) {
                }
                break;
            case 7:
                if (this.f12107e == aVar.f12107e) {
                }
                break;
            case 8:
                if (this.f12107e == aVar.f12107e) {
                }
                break;
        }
        return false;
    }

    public b e() {
        return this.f12105c;
    }

    public float f() {
        switch (C0090a.f12111a[this.f12105c.ordinal()]) {
            case 2:
                return this.f12109g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f12106d;
            case 7:
                return this.f12107e;
            case 8:
                return this.f12107e;
            default:
                return Float.NaN;
        }
    }

    public void g(float[] fArr) {
        switch (C0090a.f12111a[this.f12105c.ordinal()]) {
            case 2:
                fArr[0] = this.f12109g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i7 = (this.f12110h >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i7 / 255.0f;
                return;
            case 6:
                fArr[0] = this.f12106d;
                return;
            case 7:
                fArr[0] = this.f12107e;
                return;
            case 8:
                fArr[0] = this.f12107e;
                return;
            default:
                return;
        }
    }

    public boolean i() {
        int i7 = C0090a.f12111a[this.f12105c.ordinal()];
        return (i7 == 1 || i7 == 2 || i7 == 3) ? false : true;
    }

    public int j() {
        int i7 = C0090a.f12111a[this.f12105c.ordinal()];
        return (i7 == 4 || i7 == 5) ? 4 : 1;
    }

    public void l(int i7) {
        this.f12110h = i7;
    }

    public void m(float f7) {
        this.f12107e = f7;
    }

    public void n(int i7) {
        this.f12106d = i7;
    }

    public void o(Object obj, float[] fArr) {
        String str;
        String str2 = "\"";
        Class<?> cls = obj.getClass();
        String str3 = "set" + this.f12104b;
        try {
            try {
                try {
                    int i7 = C0090a.f12111a[this.f12105c.ordinal()];
                    try {
                        if (i7 == 2) {
                            cls.getMethod(str3, Boolean.TYPE).invoke(obj, Boolean.valueOf(fArr[0] > 0.5f));
                            return;
                        }
                        try {
                            try {
                                if (i7 == 3) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("unable to interpolate strings ");
                                    sb.append(this.f12104b);
                                    throw new RuntimeException(sb.toString());
                                }
                                if (i7 != 4) {
                                    if (i7 == 6) {
                                        cls.getMethod(str3, Integer.TYPE).invoke(obj, Integer.valueOf((int) fArr[0]));
                                    } else if (i7 == 7 || i7 == 8) {
                                        cls.getMethod(str3, Float.TYPE).invoke(obj, Float.valueOf(fArr[0]));
                                    }
                                    return;
                                }
                                try {
                                    try {
                                    } catch (NoSuchMethodException e7) {
                                        e = e7;
                                        str2 = "\"";
                                        C.f(f12102i, "no method " + str3 + " on View \"" + obj.getClass().getName() + str2);
                                        e.printStackTrace();
                                    }
                                    try {
                                        cls.getMethod(str3, Integer.TYPE).invoke(obj, Integer.valueOf(b((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)) | (b((int) (fArr[3] * 255.0f)) << 24) | (b((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (b((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8)));
                                    } catch (NoSuchMethodException e8) {
                                        e = e8;
                                        C.f(f12102i, "no method " + str3 + " on View \"" + obj.getClass().getName() + str2);
                                        e.printStackTrace();
                                    }
                                } catch (IllegalAccessException e9) {
                                    e = e9;
                                    str = "\"";
                                    C.f(f12102i, "cannot access method " + str3 + " on View \"" + obj.getClass().getName() + str);
                                    e.printStackTrace();
                                }
                            } catch (InvocationTargetException e10) {
                                e = e10;
                                e.printStackTrace();
                            }
                        } catch (IllegalAccessException e11) {
                            e = e11;
                        } catch (NoSuchMethodException e12) {
                            e = e12;
                        }
                    } catch (IllegalAccessException e13) {
                        e = e13;
                    } catch (NoSuchMethodException e14) {
                        e = e14;
                    } catch (InvocationTargetException e15) {
                        e = e15;
                    }
                } catch (NoSuchMethodException e16) {
                    e = e16;
                }
            } catch (NoSuchMethodException e17) {
                e = e17;
            }
        } catch (IllegalAccessException e18) {
            e = e18;
            str = "\"";
        } catch (InvocationTargetException e19) {
            e = e19;
        }
    }

    public void p(String str) {
        this.f12108f = str;
    }

    public void q(Object obj) {
        switch (C0090a.f12111a[this.f12105c.ordinal()]) {
            case 1:
            case 6:
                this.f12106d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f12109g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f12108f = (String) obj;
                break;
            case 4:
            case 5:
                this.f12110h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f12107e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f12107e = ((Float) obj).floatValue();
                break;
        }
    }

    public void r(float[] fArr) {
        switch (C0090a.f12111a[this.f12105c.ordinal()]) {
            case 1:
            case 6:
                this.f12106d = (int) fArr[0];
                return;
            case 2:
                this.f12109g = ((double) fArr[0]) > 0.5d;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int iH = h(fArr[0], fArr[1], fArr[2]);
                this.f12110h = iH;
                this.f12110h = (b((int) (fArr[3] * 255.0f)) << 24) | (iH & 16777215);
                return;
            case 7:
                this.f12107e = fArr[0];
                return;
            case 8:
                this.f12107e = fArr[0];
                return;
            default:
                return;
        }
    }

    public a(String str, b bVar, Object obj, boolean z7) {
        this.f12104b = str;
        this.f12105c = bVar;
        this.f12103a = z7;
        q(obj);
    }

    public a(a aVar, Object obj) {
        this.f12103a = false;
        this.f12104b = aVar.f12104b;
        this.f12105c = aVar.f12105c;
        q(obj);
    }
}
