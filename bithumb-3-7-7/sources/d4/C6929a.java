package d4;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.journeyapps.barcodescanner.camera.d;
import com.xshield.dc;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.w;

/* JADX INFO: renamed from: d4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6929a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f128842a = "CameraConfiguration";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f128843b = Pattern.compile(";");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f128844c = 1.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f128845d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f128846e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f128847f = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f128848g = 400;

    private C6929a() {
    }

    @TargetApi(15)
    private static List<Camera.Area> a(int i7) {
        int i8 = -i7;
        return Collections.singletonList(new Camera.Area(new Rect(i8, i8, i7, i7), 1));
    }

    public static String b(Camera.Parameters parameters) {
        return c(parameters.flatten());
    }

    public static String c(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder(1000);
        sb.append(dc.m986(1247009048));
        sb.append(Build.BOARD);
        sb.append('\n');
        sb.append(dc.m990(1111827593));
        sb.append(Build.BRAND);
        sb.append('\n');
        sb.append(dc.m996(-61607110));
        sb.append(Build.CPU_ABI);
        sb.append('\n');
        sb.append(dc.m998(2052058311));
        sb.append(Build.DEVICE);
        sb.append('\n');
        sb.append(dc.m990(1111827809));
        sb.append(Build.DISPLAY);
        sb.append('\n');
        sb.append(dc.m985(-85789788));
        sb.append(Build.FINGERPRINT);
        sb.append('\n');
        sb.append(dc.m990(1111828001));
        sb.append(Build.HOST);
        sb.append('\n');
        sb.append(dc.m998(2052059015));
        sb.append(Build.ID);
        sb.append('\n');
        sb.append(dc.m998(2052058975));
        sb.append(Build.MANUFACTURER);
        sb.append('\n');
        sb.append(dc.m985(-85790484));
        sb.append(Build.MODEL);
        sb.append('\n');
        sb.append(dc.m996(-61607734));
        sb.append(Build.PRODUCT);
        sb.append('\n');
        sb.append(dc.m991(-621363578));
        sb.append(Build.TAGS);
        sb.append('\n');
        sb.append(dc.m985(-85790252));
        sb.append(Build.TIME);
        sb.append('\n');
        sb.append(dc.m998(2052058663));
        sb.append(Build.TYPE);
        sb.append('\n');
        sb.append(dc.m990(1111826481));
        sb.append(Build.USER);
        sb.append('\n');
        sb.append(dc.m998(2052057527));
        sb.append(Build.VERSION.CODENAME);
        sb.append('\n');
        sb.append(dc.m986(1247009872));
        sb.append(Build.VERSION.INCREMENTAL);
        sb.append('\n');
        sb.append(dc.m997(-719653779));
        sb.append(Build.VERSION.RELEASE);
        sb.append('\n');
        sb.append(dc.m986(1247010576));
        sb.append(Build.VERSION.SDK_INT);
        sb.append('\n');
        if (charSequence != null) {
            String[] strArrSplit = f128843b.split(charSequence);
            Arrays.sort(strArrSplit);
            for (String str : strArrSplit) {
                sb.append(str);
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    private static String d(String str, Collection<String> collection, String... strArr) {
        String str2 = dc.m992(-876538149) + str + dc.m986(1247010408) + Arrays.toString(strArr);
        String strM992 = dc.m992(-876537877);
        Log.i(strM992, str2);
        Log.i(strM992, dc.m996(-61604998) + str + dc.m986(1247007160) + collection);
        if (collection != null) {
            for (String str3 : strArr) {
                if (collection.contains(str3)) {
                    Log.i(strM992, "Can set " + str + " to: " + str3);
                    return str3;
                }
            }
        }
        Log.i(strM992, "No supported values match");
        return null;
    }

    private static Integer e(Camera.Parameters parameters, double d7) {
        List<Integer> zoomRatios = parameters.getZoomRatios();
        String str = dc.m992(-876537525) + zoomRatios;
        String strM992 = dc.m992(-876537877);
        Log.i(strM992, str);
        int maxZoom = parameters.getMaxZoom();
        if (zoomRatios == null || zoomRatios.isEmpty() || zoomRatios.size() != maxZoom + 1) {
            Log.w(strM992, "Invalid zoom ratios!");
            return null;
        }
        double d8 = d7 * 100.0d;
        double d9 = Double.POSITIVE_INFINITY;
        int i7 = 0;
        for (int i8 = 0; i8 < zoomRatios.size(); i8++) {
            double dAbs = Math.abs(((double) zoomRatios.get(i8).intValue()) - d8);
            if (dAbs < d9) {
                i7 = i8;
                d9 = dAbs;
            }
        }
        Log.i(strM992, "Chose zoom ratio of " + (((double) zoomRatios.get(i7).intValue()) / 100.0d));
        return Integer.valueOf(i7);
    }

    public static void f(Camera.Parameters parameters) {
        String sceneMode = parameters.getSceneMode();
        String strM991 = dc.m991(-621366090);
        if (strM991.equals(sceneMode)) {
            Log.i(f128842a, dc.m992(-876537333));
            return;
        }
        String strD = d(dc.m990(1111830273), parameters.getSupportedSceneModes(), strM991);
        if (strD != null) {
            parameters.setSceneMode(strD);
        }
    }

    public static void g(Camera.Parameters parameters, boolean z7) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            if (exposureCompensationStep > 0.0f) {
                int iRound = Math.round((z7 ? 0.0f : f128844c) / exposureCompensationStep);
                float f7 = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                int exposureCompensation = parameters.getExposureCompensation();
                String strM985 = dc.m985(-85488420);
                if (exposureCompensation == iMax) {
                    Log.i(f128842a, dc.m991(-621365650) + iMax + strM985 + f7);
                    return;
                }
                Log.i(f128842a, dc.m992(-876536685) + iMax + strM985 + f7);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        Log.i(f128842a, "Camera does not support exposure compensation");
    }

    public static void h(Camera.Parameters parameters) {
        i(parameters, 10, 20);
    }

    public static void i(Camera.Parameters parameters, int i7, int i8) {
        int[] next;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        String str = dc.m992(-876536389) + r(supportedPreviewFpsRange);
        String strM992 = dc.m992(-876537877);
        Log.i(strM992, str);
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Iterator<int[]> it = supportedPreviewFpsRange.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i9 = next[0];
            int i10 = next[1];
            if (i9 >= i7 * 1000 && i10 <= i8 * 1000) {
                break;
            }
        }
        if (next == null) {
            Log.i(strM992, "No suitable FPS range?");
            return;
        }
        int[] iArr = new int[2];
        parameters.getPreviewFpsRange(iArr);
        if (Arrays.equals(iArr, next)) {
            Log.i(strM992, "FPS range already set to " + Arrays.toString(next));
            return;
        }
        Log.i(strM992, "Setting FPS range to " + Arrays.toString(next));
        parameters.setPreviewFpsRange(next[0], next[1]);
    }

    public static void j(Camera.Parameters parameters, d.a aVar, boolean z7) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String strM991 = dc.m991(-621366402);
        String strM996 = dc.m996(-61604518);
        String strD = (z7 || aVar == d.a.AUTO) ? d("focus mode", supportedFocusModes, strM996) : aVar == d.a.CONTINUOUS ? d("focus mode", supportedFocusModes, "continuous-picture", dc.m985(-85787444), strM996) : aVar == d.a.INFINITY ? d("focus mode", supportedFocusModes, "infinity") : aVar == d.a.MACRO ? d("focus mode", supportedFocusModes, strM991) : null;
        if (!z7 && strD == null) {
            strD = d("focus mode", supportedFocusModes, strM991, "edof");
        }
        if (strD != null) {
            if (!strD.equals(parameters.getFocusMode())) {
                parameters.setFocusMode(strD);
                return;
            }
            Log.i(f128842a, "Focus mode already set to " + strD);
        }
    }

    @TargetApi(15)
    public static void k(Camera.Parameters parameters) {
        int maxNumFocusAreas = parameters.getMaxNumFocusAreas();
        String strM992 = dc.m992(-876537877);
        if (maxNumFocusAreas <= 0) {
            Log.i(strM992, "Device does not support focus areas");
            return;
        }
        Log.i(strM992, dc.m996(-61604710) + q(parameters.getFocusAreas()));
        List<Camera.Area> listA = a(400);
        Log.i(strM992, "Setting focus area to : " + q(listA));
        parameters.setFocusAreas(listA);
    }

    public static void l(Camera.Parameters parameters) {
        String colorEffect = parameters.getColorEffect();
        String strM997 = dc.m997(-719658531);
        if (strM997.equals(colorEffect)) {
            Log.i(f128842a, dc.m985(-85794236));
            return;
        }
        String strD = d(dc.m991(-621368266), parameters.getSupportedColorEffects(), strM997);
        if (strD != null) {
            parameters.setColorEffect(strD);
        }
    }

    @TargetApi(15)
    public static void m(Camera.Parameters parameters) {
        int maxNumMeteringAreas = parameters.getMaxNumMeteringAreas();
        String strM992 = dc.m992(-876537877);
        if (maxNumMeteringAreas <= 0) {
            Log.i(strM992, "Device does not support metering areas");
            return;
        }
        Log.i(strM992, dc.m991(-621368154) + parameters.getMeteringAreas());
        List<Camera.Area> listA = a(400);
        Log.i(strM992, "Setting metering area to : " + q(listA));
        parameters.setMeteringAreas(listA);
    }

    public static void n(Camera.Parameters parameters, boolean z7) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strM990 = dc.m990(1111832153);
        String strD = z7 ? d(strM990, supportedFlashModes, "torch", dc.m997(-720676587)) : d(strM990, supportedFlashModes, "off");
        if (strD != null) {
            boolean zEquals = strD.equals(parameters.getFlashMode());
            String strM992 = dc.m992(-876537877);
            if (zEquals) {
                Log.i(strM992, dc.m991(-621367370) + strD);
                return;
            }
            Log.i(strM992, dc.m990(1111832473) + strD);
            parameters.setFlashMode(strD);
        }
    }

    @TargetApi(15)
    public static void o(Camera.Parameters parameters) {
        boolean zIsVideoStabilizationSupported = parameters.isVideoStabilizationSupported();
        String strM992 = dc.m992(-876537877);
        if (!zIsVideoStabilizationSupported) {
            Log.i(strM992, "This device does not support video stabilization");
        } else if (parameters.getVideoStabilization()) {
            Log.i(strM992, "Video stabilization already enabled");
        } else {
            Log.i(strM992, dc.m996(-61610070));
            parameters.setVideoStabilization(true);
        }
    }

    public static void p(Camera.Parameters parameters, double d7) {
        boolean zIsZoomSupported = parameters.isZoomSupported();
        String strM992 = dc.m992(-876537877);
        if (!zIsZoomSupported) {
            Log.i(strM992, "Zoom is not supported");
            return;
        }
        Integer numE = e(parameters, d7);
        if (numE == null) {
            return;
        }
        if (parameters.getZoom() == numE.intValue()) {
            Log.i(strM992, "Zoom is already set to " + numE);
            return;
        }
        Log.i(strM992, dc.m996(-61610350) + numE);
        parameters.setZoom(numE.intValue());
    }

    @TargetApi(15)
    private static String q(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }

    private static String r(Collection<int[]> collection) {
        if (collection == null || collection.isEmpty()) {
            return w.f150573p;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(Arrays.toString(it.next()));
            if (it.hasNext()) {
                sb.append(dc.m991(-622136802));
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
