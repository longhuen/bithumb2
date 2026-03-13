package com.xshield;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.view.MotionEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class dc {
    private static final int IiiIIiiiII = 3;
    private static String iIIIiIiIII;
    private static ClassLoader iIIiIiiIii;
    private static final CopyOnWriteArrayList<WeakReference<Context>> IIIiiIiIII = new CopyOnWriteArrayList<>();
    public static WeakReference<Context> IIIIIiiIII = new WeakReference<>(null);
    private static final long[] IIiIIiIIII = new long[3];
    private static int IIIiiiiIii = 0;
    private static int iiIiiiiiiI = 0;
    private static int IIIiIIiIIi = 0;
    public static WeakReference<Context> iIIiIiIIIi = new WeakReference<>(null);
    public static String iiIiiIiIII = null;

    public static void _s(ClassLoader classLoader) {
        iIIiIiiIii = classLoader;
    }

    /* JADX INFO: renamed from: ̒Ə̔Ǝ, reason: not valid java name and contains not printable characters */
    public static int m993(int i7) {
        return iiiIIIiiiI(i7, 2);
    }

    /* JADX INFO: renamed from: ̔Ɣʎȑ, reason: not valid java name and contains not printable characters */
    public static int m994(int i7) {
        return iiiIIIiiiI(i7, 0);
    }

    /* JADX INFO: renamed from: ̔ˍɍˍ, reason: not valid java name and contains not printable characters */
    public static int m995(int i7) {
        return iiiIIIiiiI(i7, 1);
    }

    /* JADX INFO: renamed from: ǎ͎ʏ̌, reason: contains not printable characters */
    public static String m985(int i7) {
        return m999iiiIIIiiiI(i7, 4);
    }

    /* JADX INFO: renamed from: ǏʌȔ̔, reason: contains not printable characters */
    public static String m986(int i7) {
        return m999iiiIIIiiiI(i7, 0);
    }

    /* JADX INFO: renamed from: ɎƑǒǒ, reason: contains not printable characters */
    public static String m990(int i7) {
        return m999iiiIIIiiiI(i7, 1);
    }

    /* JADX INFO: renamed from: ˌɓƍˍ, reason: contains not printable characters */
    public static String m991(int i7) {
        return m999iiiIIIiiiI(i7, 6);
    }

    /* JADX INFO: renamed from: ̌ȓʎɎ, reason: not valid java name and contains not printable characters */
    public static String m992(int i7) {
        return m999iiiIIIiiiI(i7, 3);
    }

    /* JADX INFO: renamed from: ͎ȑƒ̏, reason: not valid java name and contains not printable characters */
    public static String m996(int i7) {
        return m999iiiIIIiiiI(i7, 2);
    }

    /* JADX INFO: renamed from: ͏͍̑ǎ, reason: not valid java name and contains not printable characters */
    public static String m997(int i7) {
        return m999iiiIIIiiiI(i7, 5);
    }

    /* JADX INFO: renamed from: ͔ȑ͒Ə, reason: not valid java name and contains not printable characters */
    public static String m998(int i7) {
        return m999iiiIIIiiiI(i7, 7);
    }

    private static /* synthetic */ String iiiIIIiiiI() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String name = null;
        if (da.IIIiiiIiIi != null) {
            try {
                runningAppProcesses = da.IIIiiiIiIi.getRunningAppProcesses();
            } catch (Throwable unused) {
                runningAppProcesses = null;
            }
        } else {
            runningAppProcesses = null;
        }
        WeakReference<Context> weakReference = IIIIIiiIII;
        Context context = weakReference == null ? null : weakReference.get();
        if (runningAppProcesses != null && context != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                if (da.iIiIIiiiiI.equals(it.next().processName)) {
                    try {
                        name = Class.forName(((Activity) context).getClass().getName()).getName();
                    } catch (ClassNotFoundException unused2) {
                    }
                }
            }
        }
        return name;
    }

    private static /* synthetic */ void iIIIIIiIii() {
        try {
            Thread.sleep(18L);
        } catch (Throwable unused) {
        }
        try {
            new Thread(new Runnable() { // from class: com.xshield.dc$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    dc.m1000iiiIIIiiiI();
                }
            }).start();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    public static /* synthetic */ void m1000iiiIIIiiiI() {
        WeakReference<Context> weakReference = IIIIIiiIII;
        Context context = weakReference == null ? null : weakReference.get();
        String strIiiIIIiiiI = iiiIIIiiiI();
        iiIiiIiIII = strIiiIIIiiiI;
        int i7 = 0;
        if (strIiiIIIiiiI != null) {
            StringBuilder sbInsert = new StringBuilder().insert(0, iiIiiIiIII);
            sbInsert.append(b.iiiIIIiiiI("x"));
            iiIiiIiIII = sbInsert.toString();
            if (context == null || !context.toString().contains(iiIiiIiIII)) {
                return;
            }
        }
        if (da.IIiIIIiIii <= 0) {
            WeakReference<Context> weakReference2 = iIIiIiIIIi;
            Context context2 = weakReference2 != null ? weakReference2.get() : null;
            if (context2 != null) {
                int size = w.IIiIIiIIII.size();
                try {
                    if (size == 0) {
                        w.IIiIIiIIII.add(new WeakReference<>(context2));
                    } else {
                        int i8 = size - 1;
                        Context context3 = w.IIiIIiIIII.get(i8).get();
                        if (context3 != context2) {
                            if (context3 != null && context3.getClass().getName().equals(context2.getClass().getName())) {
                                w.IIiIIiIIII.set(i8, new WeakReference<>(context2));
                            } else {
                                Iterator<WeakReference<Context>> it = w.IIiIIiIIII.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Context context4 = it.next().get();
                                        if (context4 != null && context4.getClass().getName().equals(context2.getClass().getName())) {
                                            w.IIiIIiIIII.remove(i7);
                                            w.IIiIIiIIII.add(new WeakReference<>(context2));
                                            break;
                                        }
                                        i7++;
                                    } else {
                                        w.IIiIIiIIII.add(new WeakReference<>(context2));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        w.IIIiiiiIii = new WeakReference<>(context);
        iIIiIiIIIi = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: Ǒǎ͓̎, reason: contains not printable characters */
    public static void m988(Location location) {
        boolean zIsFromMockProvider;
        if (location == null || (da.iiIIiiIIIi & 131072) != 131072) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            zIsFromMockProvider = location.isMock();
        } else {
            zIsFromMockProvider = location.isFromMockProvider();
        }
        if (zIsFromMockProvider) {
            da.iiiIIIiiiI(17, "");
        }
    }

    /* JADX INFO: renamed from: Ǒǎ͓̎, reason: contains not printable characters */
    public static void m989(MotionEvent motionEvent) {
        if ((da.iiIIiiIIIi & 128) == 128 && motionEvent.getAction() == 0 && iiIiiiiiiI != 80) {
            iiIiiiiiiI = 0;
            int i7 = IIIiiiiIii;
            if (i7 < 3) {
                IIiIIiIIII[i7] = motionEvent.getDownTime();
                IIIiiiiIii++;
            } else {
                int i8 = 0;
                while (i8 < 2) {
                    long[] jArr = IIiIIiIIII;
                    int i9 = i8 + 1;
                    jArr[i8] = jArr[i9];
                    i8 = i9;
                }
                long[] jArr2 = IIiIIiIIII;
                long downTime = motionEvent.getDownTime();
                jArr2[2] = downTime;
                if (downTime - jArr2[0] < 1000) {
                    iiIiiiiiiI = 1;
                }
            }
            if (iiIiiiiiiI == 1) {
                int iIiiIIIiiiI = da.iiiIIIiiiI(80);
                iiIiiiiiiI = iIiiIIIiiiI;
                if (iIiiIIIiiiI == 80) {
                    Iterator<WeakReference<Context>> it = IIIiiIiIII.iterator();
                    while (it.hasNext()) {
                        Context context = it.next().get();
                        if (context != null) {
                            ((Activity) context).getWindow().clearFlags(8192);
                        }
                    }
                }
            }
        }
        if ((da.iiIIiiIIIi & 512) == 512) {
            if (motionEvent.getAction() == 0) {
                IIIiIIiIIi = 0;
                return;
            }
            if (motionEvent.getAction() == 1 && IIIiIIiIIi == 0) {
                da.iiiIIIiiiI(13, ((motionEvent.getPointerCount() <= 0 || motionEvent.getToolType(0) != 0) ? 1 : 0) + b.iiiIIIiiiI("\u0014") + motionEvent.getX() + b.iiiIIIiiiI("\u0014") + motionEvent.getY() + b.iiiIIIiiiI("\u0002") + motionEvent.getDownTime() + b.iiiIIIiiiI("\u0014") + motionEvent.getEventTime());
                return;
            }
            IIIiIIiIIi++;
        }
    }

    /* JADX INFO: renamed from: Ǒǎ͓̎, reason: contains not printable characters */
    public static void m987(Context context) {
        IIIIIiiIII = new WeakReference<>(context);
        if ((da.iiIIiiIIIi & 128) == 128 && iiIiiiiiiI != 80) {
            ((Activity) context).getWindow().addFlags(8192);
            CopyOnWriteArrayList<WeakReference<Context>> copyOnWriteArrayList = IIIiiIiIII;
            int size = copyOnWriteArrayList.size();
            try {
                if (size == 0) {
                    copyOnWriteArrayList.add(new WeakReference<>(context));
                } else {
                    int i7 = size - 1;
                    Context context2 = copyOnWriteArrayList.get(i7).get();
                    if (context2 != context) {
                        if (context2 != null && context2.getClass().getName().equals(context.getClass().getName())) {
                            copyOnWriteArrayList.set(i7, new WeakReference<>(context));
                        } else {
                            copyOnWriteArrayList.add(new WeakReference<>(context));
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        iIIIIIiIii();
        da.iiiIIIiiiI(18, "");
        WeakReference<Context> weakReference = iIIiIiIIIi;
        if (weakReference == null || weakReference.get() == null) {
            iIIiIiIIIi = new WeakReference<>(context);
        }
    }

    private static /* synthetic */ int iiiIIIiiiI(int i7, int i8) {
        try {
            if (iIIIiIiIII == null) {
                iIIIiIiIII = da.IIIiiiiIii;
            }
            Class<?> clsLoadClass = iIIiIiiIii.loadClass(iIIIiIiIII);
            String strIiiIIIiiiI = b.iiiIIIiiiI("kW");
            Class<?> cls = Integer.TYPE;
            Object objInvoke = clsLoadClass.getMethod(strIiiIIIiiiI, cls, cls).invoke(null, Integer.valueOf(i7), Integer.valueOf(i8));
            if (objInvoke instanceof Integer) {
                return ((Integer) objInvoke).intValue();
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    private static /* synthetic */ String m999iiiIIIiiiI(int i7, int i8) {
        try {
            if (iIIIiIiIII == null) {
                iIIIiIiIII = da.IIIiiiiIii;
            }
            Class<?> clsLoadClass = iIIiIiiIii.loadClass(iIIIiIiIII);
            String strIiiIIIiiiI = b.iiiIIIiiiI("kH");
            Class<?> cls = Integer.TYPE;
            return (String) clsLoadClass.getMethod(strIiiIIIiiiI, cls, cls).invoke(null, Integer.valueOf(i7), Integer.valueOf(i8));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static Context iiiIIIiiiI(int i7, String str) {
        if (i7 >= 0) {
            if (da.IIiIIIiIii > 0) {
                return da.iiIiiIiIII;
            }
            if (i7 >= w.IIiIIiIIII.size()) {
                return null;
            }
            return w.IIiIIiIIII.get((w.IIiIIiIIII.size() - i7) - 1).get();
        }
        int i8 = i7 * (-1);
        if (i8 == 1) {
            iiIiiiiiiI = 80;
            return null;
        }
        if (i8 == 2) {
            da.q(da.iiIiiIiIII, 32, str);
            return null;
        }
        if (i8 != 3) {
            return null;
        }
        da.iiIIiiIIIi = Long.parseLong(str, 16);
        da.q(da.iiIiiIiIII, 5, str);
        return null;
    }
}
